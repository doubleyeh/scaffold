package com.mok.scaffold.modules.design.netty2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageCodec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

/**
 * 消息编码器 @ClassName MessageCodec @Description TODO
 *
 * @author wuxiangyi
 * @date 2022年4月8日 下午12:58:20
 */
public class MessageCodec extends ByteToMessageCodec<DataFrame> {

  private static final Logger log = LoggerFactory.getLogger(MessageCodec.class);

  // 在每次有DataFrame数据包发送时会调用该编码函数，对
  @Override
  protected void encode(final ChannelHandlerContext ctx, final DataFrame msg, final ByteBuf out)
      throws Exception {
    // TODO Auto-generated method stub
    log.info("【编码器】数据包开始编码");
    final int type = msg.getType();
    final String content = msg.getContent();
    // 协议：FE-序列化对象长度-序列化对象-01
    // 包头以FE开头
    out.writeByte((byte) 254);
    // 序列化对象
    final ByteArrayOutputStream baos = new ByteArrayOutputStream();
    final ObjectOutputStream outputStream = new ObjectOutputStream(baos);
    outputStream.writeObject(msg);
    final byte[] contentBytes = baos.toByteArray();
    // 由于包尾还有一个字节数据，如果这里不对序列化对象字节数组长度加一
    // 在通过LengthFieldBasedFrameDecoder对粘包半包处理时拿不到包尾，我们在解析时就无法解析包尾格式是否正确
    out.writeInt(contentBytes.length + 1);
    out.writeBytes(contentBytes);
    // 包尾以01结尾
    out.writeByte((byte) 1);
    outputStream.close();
    baos.close();
  }

  @Override
  protected void decode(final ChannelHandlerContext ctx, final ByteBuf in, final List<Object> out)
      throws Exception {
    // TODO Auto-generated method stub
    log.info("【解码器】数据包开始解码");
    final byte header = in.readByte();
    if (header != (byte) 254) {
      in.clear();
      throw new Exception("包头不为FE，包丢弃");
    }
    final int len = in.readInt();
    final byte[] contentBytes = new byte[len - 1];
    in.readBytes(contentBytes);
    // 反序列化成对象
    final ObjectInputStream inputStream =
        new ObjectInputStream(new ByteArrayInputStream(contentBytes));
    final DataFrame frame = (DataFrame) inputStream.readObject();
    final byte tail = in.readByte();
    if (tail != (byte) 1) {
      in.clear();
      throw new Exception("包尾不为01，包丢弃");
    }
    // 将解析出来的对象写入out，我们在读取消息回调中才能拿到该对象
    out.add(frame);
  }
}
