package lowered.m3;

/** m3.m */
public final class m {
    /** Lm3/m$a; */
    public static Object h;
    /** Lkotlin/jvm/functions/Function2; */
    public Object a;
    public long b;
    /** Le7/g; */
    public Object c;
    /** Le7/g; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;
    /** Le7/g; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m3.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.m$a) o0).$init(o1);
        api.m3.m.h = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        l0 = 30000L;
        ((api.m3.m) self).$init(arg1, l0);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;J)V */
    public static void initialize$2(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m3.m) self).a = arg1;
        ((api.m3.m) self).b = arg2;
        arg1 = api.m3.m$f.e;
        arg1 = api.e7.h.b(arg1);
        ((api.m3.m) self).c = arg1;
        arg1 = api.m3.m$b.$allocate();
        ((api.m3.m$b) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.m3.m) self).d = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.m3.m) self).e = arg1;
        arg1 = api.m3.m$d.$allocate();
        ((api.m3.m$d) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.m3.m) self).g = arg1;
        return;
    }

    /** d(Lm3/m;)J */
    public static long d(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.m3.m) arg1).b;
        return l0;
    }

    /** e(Lm3/m;)Lkotlin/jvm/functions/Function2; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.m3.m) arg1).a;
        return arg1;
    }

    /** f(Lm3/m;)Le7/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.m3.m) arg1).c;
        return arg1;
    }

    /** a()Lm3/L; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.m) self).g;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.L.class);
        return o0;
    }

    /** b(Ljava/lang/String;)Lm3/L; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        long l3 = 0L;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.m3.K.$allocate();
        l3 = ((api.m3.m) self).b;
        o5 = ((api.m3.m) self).a;
        o6 = api.m3.m$e.$allocate();
        o1 = ((api.m3.m) self).c;
        ((api.m3.m$e) o6).$init(o1);
        o1 = o0;
        o2 = arg1;
        ((api.m3.K) o1).$init(o2, l3, o5, o6);
        arg1 = ((api.m3.m) self).g(o0);
        arg1 = bridge.Runtime.cast(arg1, api.m3.L.class);
        return arg1;
    }

    /** c(Ljava/lang/String;I)Lm3/P; */
    public static Object c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.m3.D.$allocate();
                    l4 = ((api.m3.m) self).b;
                    o6 = ((api.m3.m) self).a;
                    o7 = api.m3.m$c.$allocate();
                    o1 = ((api.m3.m) self).c;
                    ((api.m3.m$c) o7).$init(o1);
                    o1 = o0;
                    o2 = arg1;
                    i3 = arg2;
                    ((api.m3.D) o1).$init(o2, i3, l4, o6, o7);
                    arg1 = ((api.m3.m) self).g(o0);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "threads must be at least one: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** g(Lm3/D;)Lm3/D; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.m) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.m3.m) self).f;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.m3.D) arg1).j();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.m3.m) self).e;
                        o2 = api.m3.m$g.e;
                        api.f7.q.I(o1, o2);
                        o1 = ((api.m3.m) self).e;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        o3 = ((api.m3.D) arg1).h();
                        ((api.java.lang.ref.WeakReference) o2).$init(o3);
                        ((api.java.util.Collection) o1).add(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getBackground()Lm3/P; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.m) self).d;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.P.class);
        return o0;
    }
}
