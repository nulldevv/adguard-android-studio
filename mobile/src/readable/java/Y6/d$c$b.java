package Y6;

import Q6.b;
import Q6.c;
import b7.a;
import java.util.concurrent.atomic.AtomicInteger;

/** ExecutorScheduler.java */
public final class d$c$b extends AtomicInteger implements Runnable,
b {
    public final Runnable e;
    public final c i;
    public volatile Thread j;

    public d$c$b(Runnable runnable2, c c3) {
        this.e = runnable2;
        this.i = c3;
    }

    public void a() {
        c c3 = this.i;
        if (c3 != null) {
            c3.a((b)this);
        }
    }

    public void dispose() {
        int n2;
        while ((n2 = this.get()) < 2) {
            if (n2 == 0) {
                if (!this.compareAndSet(0, 4)) continue;
                this.a();
                break;
            }
            if (!this.compareAndSet(1, 3)) continue;
            Thread thread = this.j;
            if (thread != null) {
                thread.interrupt();
                this.j = null;
            }
            this.set(4);
            this.a();
            break;
        }
    }

    public void run() {
        block9: {
            block10: {
                block8: {
                    if (this.get() != 0) break block9;
                    this.j = Thread.currentThread();
                    if (!this.compareAndSet(0, 1)) break block10;
                    try {
                        this.e.run();
                        this.j = null;
                        if (!this.compareAndSet(1, 2)) break block8;
                        this.a();
                    }
                    catch (Throwable throwable) {
                        try {
                            a.k(throwable);
                            throw throwable;
                        }
                        catch (Throwable throwable2) {
                            this.j = null;
                            if (!this.compareAndSet(1, 2)) {
                                while (this.get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            } else {
                                this.a();
                            }
                            throw throwable2;
                        }
                    }
                }
                while (this.get() == 3) {
                    Thread.yield();
                }
                Thread.interrupted();
                break block9;
            }
            this.j = null;
        }
    }
}
