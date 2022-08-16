package com.mok.scaffold.modules.design.netty2;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KpClientHandler extends SimpleChannelInboundHandler<DataFrame> {

  private static final Logger log = LoggerFactory.getLogger(KpClientHandler.class);

  @Override
  protected void channelRead0(final ChannelHandlerContext ctx, final DataFrame msg) throws Exception {
    // TODO Auto-generated method stub
    log.info("【客户端】接受数据包：{}", msg);
    if (msg.getType() == DataFrame.HEART_PACKAGE
        && msg.getContent().equals(DataFrame.HEART_BEAT_RESPONSE)) {
      log.info("【客户端】认定该数据包为服务端心跳响应");
    }
  }

  /**
   * 当出现空闲时间的触发器
   *
   * @title: userEventTriggered @Description TODO
   * @date 2022年4月7日 下午7:22:04
   * @param ctx
   * @param evt
   * @throws Exception
   * @see
   *     io.netty.channel.ChannelInboundHandlerAdapter#userEventTriggered(io.netty.channel.ChannelHandlerContext,
   *     java.lang.Object)
   */
  @Override
  public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt) throws Exception {
    if (evt instanceof IdleStateEvent) {
      // 将evt向下转型为IdleStateEvent
      final IdleStateEvent event = (IdleStateEvent) evt;
      // 服务端在指定的空闲时间内没有收到客户端心跳，向客户端发送心跳
      if (event.state() == IdleState.WRITER_IDLE) {
        log.warn("【客户端】客户端发送心跳");
        ctx.writeAndFlush(new DataFrame(DataFrame.HEART_PACKAGE, DataFrame.HEART_BEAT_REQUEST))
            .addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
      }
    }
    super.userEventTriggered(ctx, evt);
  }

  @Override
  public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) throws Exception {
    super.exceptionCaught(ctx, cause);
    log.info("【客户端】发现异常");
    ctx.close();
  }

  @Override
  public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
    log.error("【客户端】连接断开");
    super.channelInactive(ctx);
  }
}
