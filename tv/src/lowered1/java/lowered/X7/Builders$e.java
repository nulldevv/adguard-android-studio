package lowered.X7;

/** Builders.kt (X7.e) */
public final class Builders$e {
    /** Ljava/lang/Thread; */
    public Object blockedThread;
    /** LX7/X; */
    public Object eventLoop;

    /** <init>(Lr6/g;Ljava/lang/Thread;LX7/X;)V */
    public static void initialize(Object self, Object parentContext, Object blockedThread, Object eventLoop) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.X7.AbstractCoroutine) self).$init(parentContext, i0, i0);
        ((api.X7.Builders$e) self).blockedThread = blockedThread;
        ((api.X7.Builders$e) self).eventLoop = eventLoop;
        return;
    }

    /** J0()Ljava/lang/Object; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.X7.AbstractTimeSource$b) o0).c();
                case 2:
                    try {
                        o0 = ((api.X7.Builders$e) self).eventLoop;
                        i1 = 1;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        api.X7.EventLoop$X.N0(o0, i2, i1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 31; continue;
                case 6:
                    try {
                        i0 = api.java.lang.Thread.interrupted();
                        if (i0 != 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.X7.Builders$e) self).eventLoop;
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        l4 = ((api.X7.EventLoop$X) o0).Q0();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        l4 = 9223372036854775807L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        i0 = ((api.X7.JobSupport$u0) self).isCompleted();
                        if (i0 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o0 = api.X7.AbstractTimeSource$c.a();
                        if (o0 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        ((api.X7.AbstractTimeSource$b) o0).b(self, l4);
                        o0 = api.m6.Unit.a;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o0 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        api.java.util.concurrent.locks.LockSupport.parkNanos(self, l4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    block = 6; continue;
                case 18:
                    try {
                        o0 = ((api.X7.Builders$e) self).eventLoop;
                        if (o0 == null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        api.X7.EventLoop$X.A0(o0, i2, i1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    o0 = api.X7.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    ((api.X7.AbstractTimeSource$b) o0).g();
                case 22:
                    o0 = ((api.X7.JobSupport$u0) self).getState();
                    o0 = api.X7.JobSupport$v0.h(o0);
                    i1 = (o0 instanceof api.X7.CompletionState$w ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.X7.CompletionState$w.class);
                case 24:
                    if (o3 != null) { block = 26; continue; }
                case 25:
                    return o0;
                case 26:
                    o0 = ((api.X7.CompletionState$w) o3).a;
                    throw (Throwable) o0;
                case 27:
                    try {
                        o0 = api.java.lang.InterruptedException.$allocate();
                        ((api.java.lang.InterruptedException) o0).$init();
                        ((api.X7.JobSupport$u0) self).w(o0);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        o4 = ((api.X7.Builders$e) self).eventLoop;
                        if (o4 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 29:
                    try {
                        api.X7.EventLoop$X.A0(o4, i2, i1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 30:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 31:
                    o1 = api.X7.AbstractTimeSource$c.a();
                    if (o1 == null) { block = 33; continue; }
                case 32:
                    ((api.X7.AbstractTimeSource$b) o1).g();
                case 33:
                    throw (Throwable) o0;
            }
        }
    }

    /** a0()Z */
    public static int isScopedCoroutine(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** v(Ljava/lang/Object;)V */
    public static void v(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    state = api.java.lang.Thread.currentThread();
                    o0 = ((api.X7.Builders$e) self).blockedThread;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(state, o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 1:
                    state = ((api.X7.Builders$e) self).blockedThread;
                    o0 = api.X7.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.X7.AbstractTimeSource$b) o0).f(state);
                    o0 = api.m6.Unit.a;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    api.java.util.concurrent.locks.LockSupport.unpark(state);
                case 6:
                    return;
            }
        }
    }
}
