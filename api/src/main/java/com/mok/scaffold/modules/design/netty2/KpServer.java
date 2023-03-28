package com.mok.scaffold.modules.design.netty2;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class KpServer implements CommandLineRunner {

  public static void main(final String[] args) {
    final NioEventLoopGroup boss = new NioEventLoopGroup();
    final NioEventLoopGroup worker = new NioEventLoopGroup(2);
    final ChannelFuture future;
    try {
      future =
          new ServerBootstrap()
              .group(boss, worker)
              .childOption(ChannelOption.SO_KEEPALIVE, true)
              .channel(NioServerSocketChannel.class)
              .childHandler(new ServerChannelInitializer())
              .bind(8001)
              .sync();
      future.channel().closeFuture().sync();
    } catch (final InterruptedException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }

  /**
   * 服务端发布到远程服务器上运行如下代码，本地测试直接运行上面启动类即可
   *
   * @title: run @Description TODO
   * @date 2022年4月8日 下午1:01:34
   * @param args
   * @throws Exception
   * @see org.springframework.boot.CommandLineRunner#run(java.lang.String[])
   */
  @Override
  public void run(final String... args) throws Exception {
    // TODO Auto-generated method stub
    final NioEventLoopGroup boss = new NioEventLoopGroup();
    final NioEventLoopGroup worker = new NioEventLoopGroup(2);
    final ChannelFuture future;
    try {
      future =
          new ServerBootstrap()
              .group(boss, worker)
              .childOption(ChannelOption.SO_KEEPALIVE, true)
              .channel(NioServerSocketChannel.class)
              .childHandler(new ServerChannelInitializer())
              .bind(8001)
              .sync();
      future.channel().closeFuture().sync();
    } catch (final InterruptedException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }
}
