package com.learn.netty.server;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public class EchoServerHandler extends ChannelInboundHandlerAdapter {

      @Override
      public void channelRead(ChannelHandlerContext ctx, Object msg) {
          ctx.write("Echo:" + msg); // write received
          ctx.flush(); // flush the write queue to the socket
      }

//      @Override
//      public void channelReadComplete(ChannelHandlerContext ctx) {
//          ctx.flush();
//      }

      @Override
      public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
          // Close the connection when an exception is raised.
          cause.printStackTrace();
          ctx.close();
      }

}
