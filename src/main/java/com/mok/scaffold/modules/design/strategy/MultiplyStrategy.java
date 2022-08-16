package com.mok.scaffold.modules.design.strategy;

public class MultiplyStrategy implements Strategy {
  @Override
  public int operation(final int num1, final int num2) {
    return num1 * num2;
  }
}
