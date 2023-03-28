package com.mok.scaffold.modules.design.strategy;

public class StrategyTest {

  public static void main(final String[] args) {
    MathContext context = new MathContext(new AddStrategy());
    System.out.println("5 + 6 = " + context.executeCalc(5, 6));

    context = new MathContext(new SubStrategy());
    System.out.println("9 - 6 = " + context.executeCalc(9, 6));

    context = new MathContext(new MultiplyStrategy());
    System.out.println("3 * 4 = " + context.executeCalc(3, 4));

    context = new MathContext(new DivideStrategy());
    System.out.println("25 / 5 = " + context.executeCalc(25, 5));

    context = new MathContext(new DivideStrategy());
    System.out.println("8 / 0 = " + context.executeCalc(8, 0));
  }
}
