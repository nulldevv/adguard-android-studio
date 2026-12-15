package lowered.E4;

/** ShellResult.kt (E4.f) */
public final class ShellResult {
    /** Ljava/lang/Object; */
    public Object output;
    /** LE4/f$c; */
    public Object listener;
    public volatile boolean j;
    public volatile boolean k;

    /** <init>(Ljava/lang/Object;LE4/f$c;)V */
    public static void initialize(Object self, Object output, Object listener) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.E4.ShellResult) self).output = output;
        ((api.E4.ShellResult) self).listener = listener;
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.E4.ShellResult) self).listener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.E4.ShellResult$c) o0).a(arg1);
                case 2:
                    return;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object getOutput(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E4.ShellResult) self).output;
        return o0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 1;
                case 1:
                    try {
                        ((api.E4.ShellResult) self).done = i0;
                        ((api.java.lang.Object) self).$notifyAll();
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** cancel(Z)Z */
    public static int cancel(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.E4.ShellResult) self).canceled = arg1;
                        ((api.java.lang.Object) self).$notifyAll();
                        oA1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    arg1 = 1;
                    return arg1;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.E4.ShellResult) self).isDone();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.E4.ShellResult) self).isCancelled();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    try {
                        ((api.java.lang.Object) self).$wait();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 0; continue;
                    }
                case 3:
                    block = 0; continue;
                case 4:
                    return;
            }
        }
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.E4.ShellResult) self).d();
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    o0 = ((api.E4.ShellResult) self).output;
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; */
    public static Object get2(Object self, long arg1, Object timeUnit) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        oA1 = "timeUnit";
        api.kotlin.jvm.internal.Intrinsics.f(timeUnit, oA1);
        iA1 = 0;
        oA1 = null;
        return oA1;
    }

    /** isCancelled()Z */
    public static int isCancelled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.ShellResult) self).canceled;
        return i0;
    }

    /** isDone()Z */
    public static int isDone(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.ShellResult) self).done;
        return i0;
    }
}
