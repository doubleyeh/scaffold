package com.mok.scaffold.modules.design.observer;

import java.util.ArrayList;
import java.util.List;

public class EventBusClient {
  public static void main(final String[] args) {
    final UserController userController = new UserController();
    final List<Object> observerList = new ArrayList<>();
    observerList.add(new MailObserver());
    observerList.add(new SMSObserver());
    userController.setObserverList(observerList);
    userController.register("张三", "123");
  }
}
