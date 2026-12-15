package io.sentry.transport;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/** ReusableCountLatch.java */
public final class A$a extends AbstractQueuedSynchronizer {
    public A$a(int number) {
        this.setState(number);
    }

    public static int a(A$a value) {
        return value.e();
    }

    public static void b(A$a value) {
        value.d();
    }

    public static void c(A$a value) {
        value.f();
    }

    public final void d() {
        this.releaseShared(1);
    }

    public final int e() {
        return this.getState();
    }

    public final void f() {
        int state;
        do {
            state = this.getState();
        } while (!this.compareAndSetState(state, state + 1));
    }

    public int tryAcquireShared(int number) {
        byte octet;
        if (this.getState() == 0) {
            octet = 1;
        } else {
            octet = -1;
        }

        return octet;
    }

    public boolean tryReleaseShared(int state) {
        int number;
        boolean flag;
        do {
            state = this.getState();
            flag = false;
            if (state == 0) {
                return false;
            }

            number = state - 1;
        } while (!this.compareAndSetState(state, number));

        if (number == 0) {
            flag = true;
        }

        return flag;
    }
}
