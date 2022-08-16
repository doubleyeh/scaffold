package com.mok.scaffold.modules.design.netty;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChatClientHandler extends SimpleChannelInboundHandler<String> {

  @Override
  protected void channelRead0(final ChannelHandlerContext ctx, final String msg) throws Exception {
    if ("heartbeat".equals(msg)) {
      log.info("【客户端】接受服务端心跳");
      return;
    } else {
      log.info(msg);
    }
  }

  @Override
  public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt)
      throws Exception {
    if (evt instanceof IdleStateEvent) {
      // 将evt向下转型为IdleStateEvent
      final IdleStateEvent event = (IdleStateEvent) evt;
      // 服务端在指定的空闲时间内没有收到客户端心跳，向客户端发送心跳
      // 注意因为客户端在乎的是有没有向服务端写入数据，所以这里关注的是写空闲
      if (event.state() == IdleState.WRITER_IDLE) {
        log.warn("【客户端】客户端发送心跳");
        ctx.writeAndFlush("heartbeat").addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
      }
    }
    super.userEventTriggered(ctx, evt);
  }
}
