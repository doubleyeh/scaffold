package com.mok.scaffold.modules.design.netty;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.concurrent.GlobalEventExecutor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChatServerHandler extends SimpleChannelInboundHandler<String> {

  // 全局频道变量，存储所有客户端
  private static final ChannelGroup channels =
      new DefaultChannelGroup(GlobalEventExecutor.INSTANCE);

  @Override
  public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
    for (final Channel channel : channels) {
      channel.writeAndFlush(ctx.channel().remoteAddress() + "，进来啦\n");
    }
    channels.add(ctx.channel());
  }

  @Override
  public void handlerRemoved(final ChannelHandlerContext ctx) throws Exception {
    channels.remove(ctx.channel());
    for (final Channel channel : channels) {
      channel.writeAndFlush(ctx.channel().remoteAddress() + "，离开啦\n");
    }
  }

  @Override
  public void channelActive(final ChannelHandlerContext ctx) throws Exception {
    System.out.println(ctx.channel().remoteAddress() + "，上线了\n");
  }

  @Override
  public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
    System.out.println(ctx.channel().remoteAddress() + "，离线了\n");
  }

  @Override
  public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause)
      throws Exception {
    cause.printStackTrace();
  }

  @Override
  public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt)
      throws Exception {
    if (evt instanceof IdleStateEvent) {
      // 将evt向下转型为IdleStateEvent
      final IdleStateEvent event = (IdleStateEvent) evt;
      // 服务端在乎的是客户端有没有发过来心跳，所以这里关注读空闲
      if (event.state() == IdleState.READER_IDLE) {
        log.warn("【服务端】服务端5秒内没有收到客户端心跳");
        ctx.channel().close();
      }
    }
    super.userEventTriggered(ctx, evt);
  }

  @Override
  protected void channelRead0(final ChannelHandlerContext ctx, final String msg) throws Exception {
    // 判定为心跳
    log.info(ctx.channel().remoteAddress() + ":" + msg);
    if ("heartbeat".equals(msg)) {
      // 写回心跳给客户端
      ctx.writeAndFlush("heartbeat").addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
      return;
    }

    final Channel ch = ctx.channel();
    for (final Channel channel : channels) {
      if (ch == channel) {
        channel.writeAndFlush("我说：" + msg + "\n");
      } else {
        channel.writeAndFlush(channel.remoteAddress() + " 说：" + msg + "\n");
      }
    }
  }
}
