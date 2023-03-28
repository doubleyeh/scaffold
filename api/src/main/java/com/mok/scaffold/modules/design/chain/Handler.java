package com.mok.scaffold.modules.design.chain;

public abstract class Handler<T> {

  protected Handler<T> next;

  private void next(final Handler<T> next) {
    this.next = next;
  }

  public abstract void doHandler(Member member);

  public static class Builder<T> {
    private Handler<T> head;
    private Handler<T> tail;

    public Builder<T> addHandler(final Handler<T> handler) {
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
