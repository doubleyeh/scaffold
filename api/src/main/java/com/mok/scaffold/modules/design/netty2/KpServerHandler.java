package com.mok.scaffold.modules.design.netty2;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.concurrent.GlobalEventExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 心跳包处理器 @ClassName KpServerHandler @Description TODO
 *
 * @date 2022年4月7日 下午7:18:42
 */
public class KpServerHandler extends SimpleChannelInboundHandler<DataFrame> {

  private static final Logger log = LoggerFactory.getLogger(KpServerHandler.class);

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
  protected void channelRead0(final ChannelHandlerContext ctx, final DataFrame msg)
      throws Exception {
    // TODO Auto-generated method stub
    log.info("【服务端】接受数据包：{}", msg);
    // 判定为心跳
    if (msg.getType() == DataFrame.HEART_PACKAGE
        && msg.getContent().equals(DataFrame.HEART_BEAT_REQUEST)) {
      log.info("【服务端】认定数据包为心跳包");
      // 写回心跳给客户端
      ctx.writeAndFlush(new DataFrame(DataFrame.HEART_PACKAGE, DataFrame.HEART_BEAT_RESPONSE))
          .addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
    } else {
      log.info("【客户端" + ctx.channel().remoteAddress() + "发出】" + msg.getContent());

      final DataFrame df =
          new DataFrame(DataFrame.DATA_PACKAGE, ctx.channel().remoteAddress() + "，离开啦\n");
      final Channel me = ctx.channel();
      for (final Channel channel : channels) {
        if (me != channel) {
          channel.writeAndFlush(df);
        }
      }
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
  public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt)
      throws Exception {
    if (evt instanceof IdleStateEvent) {
      // 将evt向下转型为IdleStateEvent
      final IdleStateEvent event = (IdleStateEvent) evt;
      // 服务端在指定的空闲时间内没有收到客户端心跳，连接断开
      if (event.state() == IdleState.READER_IDLE) {
        log.warn("【服务端】服务端5秒内没有收到客户端心跳");
        channels.remove(ctx.channel());
        ctx.channel().close();
      }
    }
    super.userEventTriggered(ctx, evt);
  }

  @Override
  public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause)
      throws Exception {
    super.exceptionCaught(ctx, cause);
    log.info("【服务端】发现异常");
    ctx.close();
  }

  @Override
  public void channelInactive(final ChannelHandlerContext ctx) throws Exception {
    log.error("【服务端】连接断开");
    super.channelInactive(ctx);
  }
}
