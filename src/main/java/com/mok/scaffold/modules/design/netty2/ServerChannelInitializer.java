package com.mok.scaffold.modules.design.netty2;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.timeout.IdleStateHandler;

import java.util.concurrent.TimeUnit;

public class ServerChannelInitializer extends ChannelInitializer<NioSocketChannel> {

  @Override
  protected void initChannel(final NioSocketChannel ch) throws Exception {
    // TODO Auto-generated method stub
    final ChannelPipeline pipeline = ch.pipeline();
    pipeline.addLast(new IdleStateHandler(60, 0, 0, TimeUnit.SECONDS));
    // 1024 最大接收内容大小
    // 1 		内容长度起始索引
    // 4		内容长度所占字节数
    // 0		长度字段为基准，还有几个字节是内容
    // 0 		从头开始跳过几个字节不读取
    pipeline.addLast(new LengthFieldBasedFrameDecoder(1024, 1, 4, 0, 0));
    pipeline.addLast(new LoggingHandler());
    pipeline.addLast(new MessageCodec());
    pipeline.addLast(new KpServerHandler());
  }
}
