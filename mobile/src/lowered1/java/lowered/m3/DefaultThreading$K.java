package lowered.m3;

/** DefaultThreading.android.kt (m3.K) */
public final class DefaultThreading$K {
    /** Lm3/K$a; */
    public static Object e;
    /** Ljava/lang/ThreadLocal; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m3.DefaultThreading$a$K$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.DefaultThreading$a$K$a) o0).$init(o1);
        api.m3.DefaultThreading$K.e = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.m3.DefaultThreading$K.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;JLkotlin/jvm/functions/Function2;Lt7/a;)V */
    public static void initialize(Object self, Object name, long keepAliveMillis, Object onUncaughtError, Object timer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i3 = 0;
        long l4 = 0L;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.Intrinsics.g(onUncaughtError, o0);
        o0 = "timer";
        api.kotlin.jvm.internal.Intrinsics.g(timer, o0);
        i3 = 1;
        o1 = self;
        o2 = name;
        l4 = keepAliveMillis;
        o6 = onUncaughtError;
        o7 = timer;
        ((api.m3.DefaultThreading$D) o1).$init(o2, i3, l4, o6, o7);
        return;
    }

    /** k(Lm3/K;Lm3/s;Lt7/a;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.m3.DefaultThreading$K.o(arg1, arg2, arg3);
        return;
    }

    /** l(Lm3/K;Lt7/a;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        api.m3.DefaultThreading$K.n(arg1, arg2);
        return;
    }

    /** m()Ljava/lang/ThreadLocal; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.m3.DefaultThreading$K.f;
        return o0;
    }

    /** n(Lm3/K;Lt7/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.m3.DefaultThreading$K.e;
                    o1 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.m3.DefaultThreading$K.class);
                    o2 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    ((api.java.lang.ThreadLocal) o2).set(arg1);
                case 1:
                    try {
                        ((api.m3.DefaultThreading$D) arg1).i(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    ((api.java.lang.ThreadLocal) arg1).set(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.m3.DefaultThreading$K.e;
                    arg2 = ((api.m3.DefaultThreading$a$K$a) arg2).a();
                    ((api.java.lang.ThreadLocal) arg2).set(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Lm3/K;Lm3/s;Lt7/a;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$future";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.m3.DefaultThreading$K.e;
                    o1 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.m3.DefaultThreading$K.class);
                    o2 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    ((api.java.lang.ThreadLocal) o2).set(arg1);
                case 1:
                    try {
                        ((api.m3.Future) arg2).a(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.m3.DefaultThreading$a$K$a) o0).a();
                    ((api.java.lang.ThreadLocal) arg1).set(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.m3.DefaultThreading$K.e;
                    arg2 = ((api.m3.DefaultThreading$a$K$a) arg2).a();
                    ((api.java.lang.ThreadLocal) arg2).set(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lt7/a;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.m3.DefaultThreading$K) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    return arg1;
                case 2:
                    o0 = api.m3.Future.$allocate();
                    ((api.m3.Future) o0).$init();
                    o1 = api.m3.I.$allocate();
                    ((api.m3.I) o1).$init(self, o0, arg1);
                    ((api.m3.DefaultThreading$D) self).f(o1);
                    arg1 = ((api.m3.Future) o0).c();
                    return arg1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m3.DefaultThreading$K.f;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.m3.J.$allocate();
        ((api.m3.J) o0).$init(self, arg1);
        ((api.m3.DefaultThreading$D) self).f(o0);
        return;
    }
}
