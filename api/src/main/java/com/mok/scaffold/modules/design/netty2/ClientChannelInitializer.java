package com.mok.scaffold.modules.design.netty2;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.timeout.IdleStateHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

public class ClientChannelInitializer extends ChannelInitializer<NioSocketChannel> {

  private static final Logger log = LoggerFactory.getLogger(ClientChannelInitializer.class);

  @Override
  protected void initChannel(final NioSocketChannel ch) throws Exception {
    // TODO Auto-generated method stub
    final ChannelPipeline pipeline = ch.pipeline();
    pipeline.addLast(new IdleStateHandler(1000, 45, 1000, TimeUnit.SECONDS));
    pipeline.addLast(new LengthFieldBasedFrameDecoder(1024, 1, 4, 0, 0));
    pipeline.addLast(new LoggingHandler());
    pipeline.addLast(new MessageCodec());
    pipeline.addLast(new KpClientHandler());
  }
}
