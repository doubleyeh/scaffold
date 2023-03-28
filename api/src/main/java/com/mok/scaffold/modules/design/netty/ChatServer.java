package com.mok.scaffold.modules.design.netty;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.Delimiters;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.CharsetUtil;

import java.util.concurrent.TimeUnit;

public class ChatServer {

  private final int port = 10240;

  public static void main(final String[] args) throws Exception {
    new ChatServer().start();
  }

  private void start() throws Exception {
    final EventLoopGroup bossGroup = new NioEventLoopGroup();
    final EventLoopGroup workGroup = new NioEventLoopGroup();

    try {
      final ServerBootstrap bootstrap = new ServerBootstrap();
      bootstrap
          .group(bossGroup, workGroup) //
          .channel(NioServerSocketChannel.class) //
          .childHandler(
              new ChannelInitializer<SocketChannel>() {
                @Override
                protected void initChannel(final SocketChannel ch) throws Exception {
                  ch.pipeline() //
                      .addLast(
                          "framer",
                          new DelimiterBasedFrameDecoder(2048, Delimiters.lineDelimiter())) //
                      .addLast("decoder", new StringDecoder(CharsetUtil.UTF_8)) //
                      .addLast("encoder", new StringEncoder(CharsetUtil.UTF_8)) //
                      .addLast(new IdleStateHandler(20, 0, 0, TimeUnit.SECONDS))
                      .addLast("handler", new ChatServerHandler());
                  ;
                }
              }) //
          .option(ChannelOption.SO_BACKLOG, 1024) //
          .childOption(ChannelOption.SO_KEEPALIVE, true);

      final ChannelFuture future = bootstrap.bind(port).sync();
      System.out.println("=======================服务端启动了========================");
      future.channel().closeFuture().sync();
    } finally {
      bossGroup.shutdownGracefully();
      workGroup.shutdownGracefully();
    }
  }
}
