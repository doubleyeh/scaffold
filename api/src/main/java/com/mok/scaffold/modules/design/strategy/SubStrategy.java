package com.mok.scaffold.modules.design.strategy;

public class SubStrategy implements Strategy {
  @Override
  public int operation(final int num1, final int num2) {
    return num1 - num2;
  }
}
