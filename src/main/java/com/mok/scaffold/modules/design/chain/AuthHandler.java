package com.mok.scaffold.modules.design.chain;

public class AuthHandler extends Handler<Member> {
  @Override
  public void doHandler(final Member member) {
    if (!"管理员".equals(member.getRoleName())) {
      System.out.println("您不是管理员，没有操作权限");
      return;
    }
    if (null != next) {
      next.doHandler(member);
    }
    System.out.println("您有权限操作系统....");
  }
}
