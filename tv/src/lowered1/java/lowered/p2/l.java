package lowered.p2;

/** p2.l */
public final class l {
    /** Lp2/l$a; */
    public static Object h;
    /** Lkotlin/jvm/functions/Function2; */
    public Object a;
    public long b;
    /** Lm6/g; */
    public Object c;
    /** Lm6/g; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;
    /** Lm6/g; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p2.l$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.l$a) o0).$init(o1);
        api.p2.l.h = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        l0 = 30000L;
        ((api.p2.l) self).$init(arg1, l0);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;J)V */
    public static void initialize$2(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.l) self).a = arg1;
        ((api.p2.l) self).b = arg2;
        arg1 = api.p2.l$f.e;
        arg1 = api.m6.h.a(arg1);
        ((api.p2.l) self).c = arg1;
        arg1 = api.p2.l$b.$allocate();
        ((api.p2.l$b) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.p2.l) self).d = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.p2.l) self).e = arg1;
        arg1 = api.p2.l$d.$allocate();
        ((api.p2.l$d) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.p2.l) self).g = arg1;
        return;
    }

    /** d(Lp2/l;)J */
    public static long d(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.p2.l) arg1).b;
        return l0;
    }

    /** e(Lp2/l;)Lkotlin/jvm/functions/Function2; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.p2.l) arg1).a;
        return arg1;
    }

    /** f(Lp2/l;)Lm6/g; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.p2.l) arg1).c;
        return arg1;
    }

    /** a()Lp2/K; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.l) self).g;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.K.class);
        return o0;
    }

    /** b(Ljava/lang/String;)Lp2/K; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        long l3 = 0L;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.p2.J.$allocate();
        l3 = ((api.p2.l) self).b;
        o5 = ((api.p2.l) self).a;
        o6 = api.p2.l$e.$allocate();
        o1 = ((api.p2.l) self).c;
        ((api.p2.l$e) o6).$init(o1);
        o1 = o0;
        o2 = arg1;
        ((api.p2.J) o1).$init(o2, l3, o5, o6);
        arg1 = ((api.p2.l) self).g(o0);
        arg1 = bridge.Runtime.cast(arg1, api.p2.K.class);
        return arg1;
    }

    /** c(Ljava/lang/String;I)Lp2/O; */
    public static Object c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.p2.C.$allocate();
                    l4 = ((api.p2.l) self).b;
                    o6 = ((api.p2.l) self).a;
                    o7 = api.p2.l$c.$allocate();
                    o1 = ((api.p2.l) self).c;
                    ((api.p2.l$c) o7).$init(o1);
                    o1 = o0;
                    o2 = arg1;
                    i3 = arg2;
                    ((api.p2.C) o1).$init(o2, i3, l4, o6, o7);
                    arg1 = ((api.p2.l) self).g(o0);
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

    /** g(Lp2/C;)Lp2/C; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.l) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.p2.l) self).f;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.C) arg1).j();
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
                        o1 = ((api.p2.l) self).e;
                        o2 = api.p2.l$g.e;
                        api.n6.q.I(o1, o2);
                        o1 = ((api.p2.l) self).e;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        o3 = ((api.p2.C) arg1).h();
                        ((api.java.lang.ref.WeakReference) o2).$init(o3);
                        ((api.java.util.Collection) o1).add(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.E.a;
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

    /** getBackground()Lp2/O; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.l) self).d;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.O.class);
        return o0;
    }
}
