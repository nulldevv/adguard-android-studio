package lowered.p2;

/** DefaultThreading.android.kt (p2.l) */
public final class DefaultThreading$l {
    /** Lp2/l$a; */
    public static Object h;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onUncaughtError;
    public long keepAliveMillis;
    /** Lm6/g; */
    public Object timer;
    /** Lm6/g; */
    public Object backgroundPool;
    /** Ljava/util/List; */
    public Object ownedPools;
    public boolean closed;
    /** Lm6/g; */
    public Object main;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p2.DefaultThreading$a$l$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.DefaultThreading$a$l$a) o0).$init(o1);
        api.p2.DefaultThreading$l.h = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object onUncaughtError) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.Intrinsics.f(onUncaughtError, o0);
        l0 = 30000L;
        ((api.p2.DefaultThreading$l) self).$init(onUncaughtError, l0);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;J)V */
    public static void initialize$2(Object self, Object onUncaughtError, long keepAliveMillis) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.Intrinsics.f(onUncaughtError, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.DefaultThreading$l) self).onUncaughtError = onUncaughtError;
        ((api.p2.DefaultThreading$l) self).keepAliveMillis = keepAliveMillis;
        onUncaughtError = api.p2.DefaultThreading$f.e;
        onUncaughtError = api.m6.h.a(onUncaughtError);
        ((api.p2.DefaultThreading$l) self).timer = onUncaughtError;
        onUncaughtError = api.p2.DefaultThreading$b$l$b.$allocate();
        ((api.p2.DefaultThreading$b$l$b) onUncaughtError).$init(self);
        onUncaughtError = api.m6.h.a(onUncaughtError);
        ((api.p2.DefaultThreading$l) self).backgroundPool = onUncaughtError;
        onUncaughtError = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) onUncaughtError).$init();
        ((api.p2.DefaultThreading$l) self).ownedPools = onUncaughtError;
        onUncaughtError = api.p2.DefaultThreading$d.$allocate();
        ((api.p2.DefaultThreading$d) onUncaughtError).$init(self);
        onUncaughtError = api.m6.h.a(onUncaughtError);
        ((api.p2.DefaultThreading$l) self).main = onUncaughtError;
        return;
    }

    /** d(Lp2/l;)J */
    public static long d(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p2.DefaultThreading$l) arg1).keepAliveMillis;
        return l0;
    }

    /** e(Lp2/l;)Lkotlin/jvm/functions/Function2; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.p2.DefaultThreading$l) arg1).onUncaughtError;
        return arg1;
    }

    /** f(Lp2/l;)Lm6/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.p2.DefaultThreading$l) arg1).timer;
        return arg1;
    }

    /** a()Lp2/K; */
    public static Object getMain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.DefaultThreading$l) self).main;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.SerialWorkExecutor$K.class);
        return o0;
    }

    /** b(Ljava/lang/String;)Lp2/K; */
    public static Object b(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        long l3 = 0L;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = api.p2.DefaultThreading$J.$allocate();
        l3 = ((api.p2.DefaultThreading$l) self).keepAliveMillis;
        o5 = ((api.p2.DefaultThreading$l) self).onUncaughtError;
        o6 = api.p2.DefaultThreading$e.$allocate();
        o1 = ((api.p2.DefaultThreading$l) self).timer;
        ((api.p2.DefaultThreading$e) o6).$init(o1);
        o1 = o0;
        o2 = name;
        ((api.p2.DefaultThreading$J) o1).$init(o2, l3, o5, o6);
        name = ((api.p2.DefaultThreading$l) self).g(o0);
        name = bridge.Runtime.cast(name, api.p2.SerialWorkExecutor$K.class);
        return name;
    }

    /** c(Ljava/lang/String;I)Lp2/O; */
    public static Object c(Object self, Object name, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    i0 = 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.p2.DefaultThreading$C.$allocate();
                    l4 = ((api.p2.DefaultThreading$l) self).keepAliveMillis;
                    o6 = ((api.p2.DefaultThreading$l) self).onUncaughtError;
                    o7 = api.p2.DefaultThreading$c.$allocate();
                    o1 = ((api.p2.DefaultThreading$l) self).timer;
                    ((api.p2.DefaultThreading$c) o7).$init(o1);
                    o1 = o0;
                    o2 = name;
                    i3 = arg2;
                    ((api.p2.DefaultThreading$C) o1).$init(o2, i3, l4, o6, o7);
                    name = ((api.p2.DefaultThreading$l) self).g(o0);
                    return name;
                case 2:
                    name = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) name).$init();
                    o0 = "threads must be at least one: ";
                    ((api.java.lang.StringBuilder) name).append(o0);
                    ((api.java.lang.StringBuilder) name).append(arg2);
                    name = ((api.java.lang.StringBuilder) name).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    name = ((api.java.lang.Object) name).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(name);
                    throw (Throwable) oA2;
            }
        }
    }

    /** g(Lp2/C;)Lp2/C; */
    public static Object g(Object self, Object executor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.DefaultThreading$l) self).ownedPools;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.p2.DefaultThreading$l) self).closed;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.DefaultThreading$C) executor).j();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        executor = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.p2.DefaultThreading$l) self).ownedPools;
                        o2 = api.p2.DefaultThreading$g.e;
                        api.n6.q.I(o1, o2);
                        o1 = ((api.p2.DefaultThreading$l) self).ownedPools;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        o3 = ((api.p2.DefaultThreading$C) executor).getPool();
                        ((api.java.lang.ref.WeakReference) o2).$init(o3);
                        ((api.java.util.Collection) o1).add(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return executor;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) executor;
            }
        }
    }

    /** getBackground()Lp2/O; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.DefaultThreading$l) self).backgroundPool;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.WorkExecutor$O.class);
        return o0;
    }
}
