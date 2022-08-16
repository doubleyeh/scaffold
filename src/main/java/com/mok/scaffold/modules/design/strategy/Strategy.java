package com.mok.scaffold.modules.design.strategy;

/**
 * 策略模式
 *
 * <p>1、定义好接口，不同实现类实现该接口(不同策略)
 *
 * <p>2、调用时，传递不同实现类，调用不同策略
 */
public interface Strategy {
  int operation(int num1, int num2);
}
