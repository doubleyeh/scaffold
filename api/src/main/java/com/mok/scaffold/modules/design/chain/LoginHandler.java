package com.mok.scaffold.modules.design.chain;

public class LoginHandler extends Handler<Member> {
  @Override
  public void doHandler(final Member member) {
    if (!"jack".equals(member.getUsername()) || !"666".equals(member.getPassword())) {
      System.out.println("用户名密码不正确");
      return;
    }
    System.out.println("登录成功!!!");
    if (null != next) {
      next.doHandler(member);
    }
  }
}
