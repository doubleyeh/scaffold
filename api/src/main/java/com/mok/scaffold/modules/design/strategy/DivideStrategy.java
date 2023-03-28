package com.mok.scaffold.modules.design.strategy;

public class DivideStrategy implements Strategy {
  @Override
  public int operation(final int num1, final int num2) {
    if (num2 == 0) {
      throw new RuntimeException(num1 + " / " + num2 + " 除0异常");
    }
    return num1 / num2;
  }
}
