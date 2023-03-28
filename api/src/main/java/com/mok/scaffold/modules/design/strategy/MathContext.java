package com.mok.scaffold.modules.design.strategy;

public class MathContext {

  private final Strategy strategy;

  public MathContext(final Strategy strategy) {
    this.strategy = strategy;
  }

  public int executeCalc(final int num1, final int num2) {
    return strategy.operation(num1, num2);
  }
}
