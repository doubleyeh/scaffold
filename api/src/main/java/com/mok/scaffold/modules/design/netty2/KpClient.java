package com.mok.scaffold.modules.design.netty2;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;

public class KpClient {

  public static void main(final String[] args) {
    try {
      final ChannelFuture future =
          new Bootstrap()
              .group(new NioEventLoopGroup())
              .channel(NioSocketChannel.class)
              .handler(new ClientChannelInitializer())
              .connect(new InetSocketAddress("localhost", 8001))
              .sync();

      final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
      while (true) {
        future
            .channel()
            .writeAndFlush(new DataFrame(DataFrame.DATA_PACKAGE, reader.readLine() + "\n"));
      }

      // future.channel().closeFuture().sync();
    } catch (final InterruptedException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    } catch (final IOException e) {
      throw new RuntimeException(e);
    }
  }
}
