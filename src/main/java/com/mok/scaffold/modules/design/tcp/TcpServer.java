package com.mok.scaffold.modules.design.tcp;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Created by Felix on 2019/3/26. */
public class TcpServer {

  /** 客户端集合 */
  private static final List<Socket> clients = new ArrayList<>();

  /** 客户端最近的一次心跳时间集合 */
  private static final Map<Socket, LocalDateTime> heartbeatMap = new HashMap<>();

  /** 心跳超时时间，超过了就认为client下线了 */
  private static final long TIMEOUT = 45 * 1000;

  private void start() {
    try {
      // 开启服务，设置指定端口
      final ServerSocket server = new ServerSocket(10240);
      System.out.println("服务开启，等待客户端连接中...");
      // 循环监听
      while (true) {
        // 等待客户端进行连接
        final Socket client = server.accept();
        // 将客户端添加到集合
        clients.add(client);
        // 连接上来，立即添加一次心跳时间，否则会导致MessageListener开启不了
        heartbeatMap.put(client, LocalDateTime.now());

        System.out.println(
            "客户端[" + client.getRemoteSocketAddress() + "]连接成功，当前在线客户端" + clients.size() + "个");

        // 每一个客户端开启一个线程处理消息
        new MessageListener(client).start();
        // 每一个客户端开启一个线程监测心跳
        new HeartbeatListener(client).start();
      }
    } catch (final IOException e) {
      // log
    }
  }

  /**
   * 发送消息
   *
   * @param type 消息类型（0、系统消息；1、客户端消息）
   * @param msg 消息内容
   * @param client 客户端
   * @throws IOException
   */
  private void sendMsg(final int type, final String msg, final Socket client) throws IOException {
    if (type != 0) {
      System.out.println("处理消息：" + msg);
    }
    OutputStream os;
    PrintWriter pw;
    for (final Socket socket : clients) {
      // 1、如果是系统消息，那就群发；
      // 2、如果是客户端消息，转发时就需要跳过客户端自己；
      if (type != 0 && socket == client) {
        continue;
      }
      os = socket.getOutputStream();
      pw = new PrintWriter(os);
      pw.println(msg); // 这里需要特别注意，对方用readLine获取消息，就必须用print而不能用write，否则会导致消息获取不了
      pw.flush();
    }
  }

  /**
   * 接收消息
   *
   * @param client 客户端
   * @return 消息内容
   * @throws IOException
   */
  private String receiveMsg(final Socket client) throws IOException {
    final InputStream is = client.getInputStream();
    final InputStreamReader isr = new InputStreamReader(is);
    final BufferedReader br = new BufferedReader(isr);
    return br.readLine();
  }

  /** 消息处理线程，负责转发消息到聊天室里的人 */
  class MessageListener extends Thread {

    // 将每个连接上的客户端传递进来，收消息和发消息
    private final Socket client;

    public MessageListener(final Socket socket) {
      client = socket;
    }

    @Override
    public void run() {
      try {
        // 每个客户端连接上了，就发送一条系统消息（类似于广播）
        sendMsg(
            0,
            "[系统消息]：欢迎" + client.getRemoteSocketAddress() + "来到聊天室，当前共有" + clients.size() + "人在聊天",
            client);
        String msg;
        // 不再使用while(true)了，避免在客户端下线了之后，线程还依旧在无限循环
        while (heartbeatMap.get(client) != null) {
          msg = receiveMsg(client);

          // 如果客户端已经断开连接，但是心跳间隔时间又还没到的这一段时间（本案例中是2秒），会导致接收消息的readLine()一直为null
          if (msg == null) {
            continue;
          }

          if ("heartbeat".equals(msg)) {
            // 记录客户端的心跳时间
            heartbeatMap.put(client, LocalDateTime.now());
            // 发送回执消息（主要用来给客户端做监测使用，可以知道服务器是否健康）
            final OutputStream os = client.getOutputStream();
            final PrintWriter pw = new PrintWriter(os);
            pw.println("heartbeat_receipt");
            pw.flush();
          } else if ("exit".equals(msg)) {
            // 客户端主动下线，需要移除相应的记录
            heartbeatMap.remove(client);
            clients.remove(client);
            // 发送回执消息（客户端需要确保服务器知道我要下线了，才会退出）
            final OutputStream os = client.getOutputStream();
            final PrintWriter pw = new PrintWriter(os);
            pw.println("exit_receipt");
            pw.flush();

            System.out.println(
                "[" + client.getRemoteSocketAddress() + "]已下线，当前在线客户端" + clients.size() + "个");

            // 发送广播
            sendMsg(
                0,
                "[系统消息]：" + client.getRemoteSocketAddress() + "已下线，当前共有" + clients.size() + "人在聊天",
                client);
          } else {
            sendMsg(1, "[" + client.getRemoteSocketAddress() + "]：" + msg, client);
          }
        }
      } catch (final IOException e) {
        // log
      }
    }
  }

  /** 心跳监测线程，负责客户端的下线提醒 */
  class HeartbeatListener extends Thread {

    // 将每个连接上的客户端传递进来，收消息和发消息
    private final Socket client;

    public HeartbeatListener(final Socket socket) {
      client = socket;
    }

    @Override
    public void run() {
      try {
        // 比对时间来监测客户端是否已经下线了
        LocalDateTime time, now;
        // 不再使用while(true)了，避免在客户端下线了之后，线程还依旧在无限循环
        while ((time = heartbeatMap.get(client)) != null) {
          now = LocalDateTime.now();
          // 如果超过指定时间还没有心跳，那就视作已下线
          // System.out.println("当前:" + now);
          // System.out.println("上一次:" + time);
          if (now.toInstant(ZoneOffset.of("+8")).toEpochMilli()
                  - time.toInstant(ZoneOffset.of("+8")).toEpochMilli()
              > TIMEOUT) {
            // 移除记录
            heartbeatMap.remove(client);
            clients.remove(client);

            System.out.println(
                "[" + client.getRemoteSocketAddress() + "]已下线，当前在线客户端" + clients.size() + "个");

            sendMsg(
                0,
                "[系统消息]：" + client.getRemoteSocketAddress() + "已下线，当前共有" + clients.size() + "人在聊天",
                client);
          }
        }
      } catch (final IOException e) {
        // log
      }
    }
  }

  public static void main(final String[] args) {
    new TcpServer().start();
  }
}
