package lowered.X7;

/** EventLoop.common.kt (X7.Y$a) */
public final class EventLoop$a {
    /** Ljava/lang/Object; */
    public volatile Object _heap;
    public long nanoTime;
    public int index;

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.X7.EventLoop$a.class);
        iA1 = ((api.X7.EventLoop$a) self).j(arg1);
        return iA1;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X7.EventLoop$a) self)._heap;
                        o1 = api.X7.EventLoop$b0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        i1 = (o0 instanceof api.X7.EventLoop$b ? 1 : 0);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$b.class);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        ((api.c8.ThreadSafeHeap$N) o0).g(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = api.X7.EventLoop$b0.b();
                        ((api.X7.EventLoop$a) self)._heap = o0;
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    return;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lc8/N;)V */
    public static void setHeap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.EventLoop$a) self)._heap;
                    o1 = api.X7.EventLoop$b0.b();
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    ((api.X7.EventLoop$a) self)._heap = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X7.EventLoop$a) self).index;
        return i0;
    }

    /** g()Lc8/N; */
    public static Object getHeap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.EventLoop$a) self)._heap;
                    i1 = (o0 instanceof api.c8.ThreadSafeHeap$N ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.c8.ThreadSafeHeap$N.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** i(I)V */
    public static void setIndex(Object self, int arg1) throws Throwable {
        ((api.X7.EventLoop$a) self).index = arg1;
        return;
    }

    /** j(LX7/Y$a;)I */
    public static int j(Object self, Object other) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.X7.EventLoop$a) self).nanoTime;
                    l2 = ((api.X7.EventLoop$a) other).nanoTime;
                    l0 = l0 - l2;
                    l2 = 0L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 5; continue;
                case 2:
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** k(JLX7/Y$b;LX7/Y;)I */
    public static int k(Object self, long now, Object delayed, Object eventLoop) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA1 = 0, iA4 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.X7.EventLoop$a) self)._heap;
                        o1 = api.X7.EventLoop$b0.b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 2;
                    return iA1;
                case 4:
                    try {
                        bridge.Runtime.lock(delayed);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.c8.ThreadSafeHeap$N) delayed).b();
                        o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$a.class);
                        iA4 = api.X7.EventLoop$Y.W0(eventLoop);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    if (iA4 == 0) { block = 10; continue; }
                case 7:
                    try {
                        bridge.Runtime.unlock(delayed);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    iA1 = 1;
                    return iA1;
                case 9:
                    oA1 = caughtError;
                    block = 24; continue;
                case 10:
                    l1 = 0L;
                    if (o0 != null) { block = 13; continue; }
                case 11:
                    try {
                        ((api.X7.EventLoop$b) delayed).c = now;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        oA1 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        l3 = ((api.X7.EventLoop$a) o0).nanoTime;
                        l5 = l3 - now;
                        iA4 = Long.compare(l5, l1);
                        if (iA4 < 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        now = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        l3 = ((api.X7.EventLoop$b) delayed).c;
                        l3 = now - l3;
                        iA4 = Long.compare(l3, l1);
                        if (iA4 <= 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        ((api.X7.EventLoop$b) delayed).c = now;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        now = ((api.X7.EventLoop$a) self).nanoTime;
                        l3 = ((api.X7.EventLoop$b) delayed).c;
                        now = now - l3;
                        iA1 = Long.compare(now, l1);
                        if (iA1 >= 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        ((api.X7.EventLoop$a) self).nanoTime = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        ((api.c8.ThreadSafeHeap$N) delayed).a(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        bridge.Runtime.unlock(delayed);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
                case 23:
                    try {
                        bridge.Runtime.unlock(delayed);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** l(J)Z */
    public static int l(Object self, long now) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.X7.EventLoop$a) self).nanoTime;
                    now = now - l0;
                    l0 = 0L;
                    iA1 = Long.compare(now, l0);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Delayed[nanos=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.X7.EventLoop$a) self).nanoTime;
        ((api.java.lang.StringBuilder) o0).append(l1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
