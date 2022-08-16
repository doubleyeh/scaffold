package com.mok.scaffold.modules.design.tcp;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Scanner;

/** Created by Felix on 2019/3/26. */
public class Client {

  private Socket server = null;

  /** 服务器是否可用 */
  private boolean SERVER_ALIAVE;

  /** 服务器给与的最后一次心跳回执时间 */
  private LocalDateTime SERVER_HEART_RECEIVE_TIME;

  /** 心跳间隔（你的脉搏多久跳动一次） */
  private static final long HEARTBEAT_SLEEP = 2 * 1000;

  /** 服务器宕机的宽限时间，超过了，就视作挂了 */
  private static final long TIMEOUT = 45 * 1000;

  private void start() {
    try {
      // 连接服务器
      server = new Socket("127.0.0.1", 10240);
      SERVER_ALIAVE = true;
      System.out.println("连接服务器成功，身份证：" + server.getLocalSocketAddress());
      // 启动接受消息的线程
      new ReceiveMessageListener().start();
      // 启动发送消息的线程
      new SendMessageListener().start();
      // 启动发送心跳的线程
      new HeartbeatListener().start();
    } catch (final IOException e) {
      // log
    }
  }

  /** 发送消息的线程 */
  class SendMessageListener extends Thread {
    @Override
    public void run() {
      try {
        // 监听idea、eclipse的console输入
        final Scanner scanner = new Scanner(System.in);
        // 不再使用while(true)了，避免在服务器宕机了之后，线程还依旧在无限循环
        while (SERVER_ALIAVE) {
          sendMsg(scanner.next());
        }
      } catch (final IOException e) {
        // log
      }
    }
  }

  /** 接受消息的线程 */
  class ReceiveMessageListener extends Thread {
    @Override
    public void run() {
      try {
        // 不再使用while(true)了，避免在服务器宕机了之后，线程还依旧在无限循环
        String msg;
        while (SERVER_ALIAVE) {
          msg = receiveMsg();

          // 如果服务器已经断开连接，但是心跳回执的间隔时间又还没到的这一段时间（本案例中是2秒），会导致接收消息的readLine()一直为null
          if (msg == null) {
            continue;
          }

          if ("heartbeat_receipt".equals(msg)) {
            SERVER_HEART_RECEIVE_TIME = LocalDateTime.now(); // 记录每一次的心跳回执时间

          } else if ("exit_receipt".equals(msg)) {
            System.exit(0); // 必须在收到回执消息之后再退出，否则会导致消息丢失

          } else {
            System.out.println(msg);
          }
        }
      } catch (final IOException e) {
        // log
      }
    }
  }

  /** 发送心跳的线程 */
  class HeartbeatListener extends Thread {
    @Override
    public void run() {
      try {
        // 不再使用while(true)了，避免在服务器宕机了之后，线程还依旧在无限循环
        LocalDateTime now;
        while (SERVER_ALIAVE) {
          // 每次发送心跳之前，都需要检测一下服务器是否健康，不做无用功
          now = LocalDateTime.now();
          // 连接到服务器之后，不会立即发送心跳（虽然本案例中服务器端是做了处理，第一次连接默认记录当前时间），所以需要判断是否为null
          if (SERVER_HEART_RECEIVE_TIME != null
              && now.toInstant(ZoneOffset.of("+8")).toEpochMilli()
                      - SERVER_HEART_RECEIVE_TIME.toInstant(ZoneOffset.of("+8")).toEpochMilli()
                  > TIMEOUT) {
            SERVER_ALIAVE = false;
            System.out.println("服务器[" + server.getRemoteSocketAddress() + "]都宕机了，还玩个锤子，走喽~");
            // 服务器宕机了，客户端也自动退出
            System.exit(0);
          }
          // 发送心跳
          sendMsg("heartbeat");
          // 限定发送频率
          try {
            Thread.sleep(HEARTBEAT_SLEEP);
          } catch (final InterruptedException e) {
            e.printStackTrace();
          }
        }
      } catch (final IOException e) {
        // log
      }
    }
  }

  /**
   * 发送消息
   *
   * @param msg 消息内容
   * @throws IOException
   */
  private void sendMsg(final String msg) throws IOException {
    final OutputStream os = server.getOutputStream();
    final PrintWriter pw = new PrintWriter(os);
    pw.println(msg); // 这里需要特别注意，对方用readLine获取消息，就必须用print而不能用write，否则会导致消息获取不了
    pw.flush();
  }

  /**
   * 接受消息
   *
   * @return 消息内容
   * @throws IOException
   */
  private String receiveMsg() throws IOException {
    final InputStream is = server.getInputStream();
    final InputStreamReader isr = new InputStreamReader(is);
    final BufferedReader br = new BufferedReader(isr);
    return br.readLine();
  }

  public static void main(final String[] args) {
    new Client().start();
  }
}
