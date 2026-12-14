package lowered.Y6;

/** Y6.d$c$b */
public final class d$c$b {
    /** Ljava/lang/Runnable; */
    public Object e;
    /** LQ6/c; */
    public Object i;
    /** Ljava/lang/Thread; */
    public volatile Object j;

    /** <init>(Ljava/lang/Runnable;LQ6/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.util.concurrent.atomic.AtomicInteger) self).$init();
        ((api.Y6.d$c$b) self).e = arg1;
        ((api.Y6.d$c$b) self).i = arg2;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y6.d$c$b) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Q6.c) o0).a(self);
                case 2:
                    return;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).get();
                    i1 = 2;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i1 = 4;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).compareAndSet(i0, i1);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    ((api.Y6.d$c$b) self).a();
                    block = 9; continue;
                case 5:
                    i0 = 1;
                    i2 = 3;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).compareAndSet(i0, i2);
                    if (i0 == 0) { block = 0; continue; }
                case 6:
                    o0 = ((api.Y6.d$c$b) self).j;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.java.lang.Thread) o0).interrupt();
                    i0 = 0;
                    o0 = null;
                    ((api.Y6.d$c$b) self).j = o0;
                case 8:
                    ((api.java.util.concurrent.atomic.AtomicInteger) self).set(i1);
                    ((api.Y6.d$c$b) self).a();
                case 9:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).get();
                    if (i0 != 0) { block = 18; continue; }
                case 1:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.Y6.d$c$b) self).j = o0;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).compareAndSet(i0, i1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 17; continue; }
                case 2:
                    i0 = 3;
                    i3 = 2;
                case 3:
                    try {
                        o4 = ((api.Y6.d$c$b) self).e;
                        ((api.java.lang.Runnable) o4).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    ((api.Y6.d$c$b) self).j = o2;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) self).compareAndSet(i1, i3);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.Y6.d$c$b) self).a();
                    block = 18; continue;
                case 6:
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) self).get();
                    if (i1 != i0) { block = 8; continue; }
                case 7:
                    api.java.lang.Thread.$yield();
                    block = 6; continue;
                case 8:
                    api.java.lang.Thread.interrupted();
                    block = 18; continue;
                case 9:
                    o4 = caughtError;
                case 10:
                    try {
                        api.b7.a.k(o4);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o4 = caughtError;
                    ((api.Y6.d$c$b) self).j = o2;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) self).compareAndSet(i1, i3);
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) self).get();
                    if (i1 != i0) { block = 14; continue; }
                case 13:
                    api.java.lang.Thread.$yield();
                    block = 12; continue;
                case 14:
                    api.java.lang.Thread.interrupted();
                    block = 16; continue;
                case 15:
                    ((api.Y6.d$c$b) self).a();
                case 16:
                    throw (Throwable) o4;
                case 17:
                    ((api.Y6.d$c$b) self).j = o2;
                case 18:
                    return;
            }
        }
    }
}
