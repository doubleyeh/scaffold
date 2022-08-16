package com.mok.scaffold.modules.design.chain;

public abstract class Handler<T> {

  protected Handler next;

  private void next(final Handler next) {
    this.next = next;
  }

  public abstract void doHandler(Member member);

  public static class Builder<T> {
    private Handler<T> head;
    private Handler<T> tail;

    public Builder<T> addHandler(final Handler handler) {
      if (head == null) {
        head = tail = handler;
        return this;
      }
      tail.next(handler);
      tail = handler;
      return this;
    }

    public Handler<T> build() {
      return head;
    }
  }
}
