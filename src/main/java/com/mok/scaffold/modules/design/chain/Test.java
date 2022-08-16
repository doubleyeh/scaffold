package com.mok.scaffold.modules.design.chain;

public class Test {

  public static void main(final String[] args) {
    final Handler.Builder<Member> builder = new Handler.Builder<>();
    builder
        .addHandler(new ValidateHandler())
        .addHandler(new LoginHandler())
        .addHandler(new AuthHandler());

    final Member member = new Member();
    member.setUsername("jack");
    member.setPassword("666");
    member.setRoleName("管理员");
    builder.build().doHandler(member);
  }
}
