package androidx.core.provider;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/** SelfDestructiveThread.java */
class SelfDestructiveThread$3 implements Runnable {
    final SelfDestructiveThread this$0;
    final Callable val$callable;
    final Condition val$cond;
    final AtomicReference val$holder;
    final ReentrantLock val$lock;
    final AtomicBoolean val$running;

    public SelfDestructiveThread$3(SelfDestructiveThread this$0, AtomicReference val$holder, Callable val$callable, ReentrantLock val$lock, AtomicBoolean val$running, Condition val$cond) {
        this.this$0 = this$0;
        this.val$holder = val$holder;
        this.val$callable = val$callable;
        this.val$lock = val$lock;
        this.val$running = val$running;
        this.val$cond = val$cond;
    }

    public void run() {
        try {
            this.val$holder.set(this.val$callable.call());
        } catch (Exception error) {
        }

        this.val$lock.lock();

        try {
            this.val$running.set(false);
            this.val$cond.signal();
        } finally {
            this.val$lock.unlock();
        }
    }
}
