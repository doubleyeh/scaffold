package com.mok.scaffold.modules.design.netty;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.Delimiters;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.CharsetUtil;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

public class ChatClient {

  private final int port = 10240;
  private final String host = "127.0.0.1";

  public static void main(final String[] args) throws Exception {
    new ChatClient().start();
  }

  private void start() throws Exception {
    final EventLoopGroup group = new NioEventLoopGroup();

    try {
      final Bootstrap bootstrap = new Bootstrap();
      bootstrap
          .group(group) //
          .channel(NioSocketChannel.class) //
          .handler(
              new ChannelInitializer<SocketChannel>() {
                @Override
                protected void initChannel(final SocketChannel ch) throws Exception {
                  ch.pipeline() //
                      .addLast(
                          "framer",
                          new DelimiterBasedFrameDecoder(2048, Delimiters.lineDelimiter())) //
                      .addLast("decoder", new StringDecoder(CharsetUtil.UTF_8)) //
                      .addLast("encoder", new StringEncoder(CharsetUtil.UTF_8)) //
                      .addLast(new IdleStateHandler(0, 3, 0, TimeUnit.SECONDS))
                      .addLast("handler", new ChatClientHandler());
                }
              });
      final ChannelFuture future = bootstrap.connect(host, port).sync();
      final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
      while (true) {
        future.channel().writeAndFlush(reader.readLine() + "\n");
      }
    } finally {
      group.shutdownGracefully();
    }
  }
}
