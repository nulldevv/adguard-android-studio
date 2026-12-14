package lowered.t4;

/** t4.n */
public final class n {
    /** Lt4/n$b; */
    public static Object j;
    /** Lt4/n$c; */
    public Object a;
    public int b;
    /** Lp2/O; */
    public Object c;
    /** Lp2/O; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object f;
    /** Ln6/h; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** Ljava/lang/Object; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t4.n$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t4.n$b) o0).$init(o1);
        api.t4.n.j = o0;
        return;
    }

    /** <init>(Lt4/n$c;ILp2/M;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "mem-cache-loader";
        i1 = 2;
        o5 = ((api.p2.M) arg3).c(o0, i1);
        o0 = "mem-cache-provider";
        o6 = ((api.p2.M) arg3).c(o0, i1);
        o7 = api.t4.n$a.$allocate();
        ((api.t4.n$a) o7).$init(arg3);
        o2 = self;
        o3 = arg1;
        i4 = arg2;
        ((api.t4.n) o2).$init(o3, i4, o5, o6, o7);
        return;
    }

    /** <init>(Lt4/n$c;ILp2/O;Lp2/O;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.t4.n) self).a = arg1;
        ((api.t4.n) self).b = arg2;
        ((api.t4.n) self).c = arg3;
        ((api.t4.n) self).d = arg4;
        ((api.t4.n) self).e = arg5;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init(arg2);
        ((api.t4.n) self).f = arg1;
        arg1 = api.n6.h.$allocate();
        ((api.n6.h) arg1).$init(arg2);
        ((api.t4.n) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.t4.n) self).h = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.t4.n) self).i = arg1;
        return;
    }

    /** <init>(Lt4/n$c;Lp2/M;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 300;
        ((api.t4.n) self).$init(arg1, i0, arg2);
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.n) self).f;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.t4.n) self).f;
                    i1 = ((api.java.util.Map) o1).containsKey(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    ((api.t4.n) self).e(arg1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.t4.n) self).c(arg1, o0);
        return arg1;
    }

    /** c(Ljava/lang/Object;Lt4/n$c;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.t4.n) self).a;
                case 2:
                    o0 = ((api.t4.n) self).i;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.t4.n) self).a(arg1);
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.t4.n$c) arg2).a(arg1);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.t4.n) self).d(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    block = 10; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.n) self).f;
                    i0 = ((api.java.util.HashMap) o0).size();
                    i1 = ((api.t4.n) self).b;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.t4.n) self).f;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.t4.n) self).g;
                    o0 = ((api.n6.h) o0).s();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.t4.n) self).f;
                    ((api.java.util.HashMap) o1).remove(o0);
                case 4:
                    o0 = ((api.t4.n) self).f;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    ((api.t4.n) self).e(arg1);
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.n) self).f;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.t4.n) self).g;
                    ((api.n6.h) o0).remove(arg1);
                    o0 = ((api.t4.n) self).g;
                    ((api.n6.h) o0).addLast(arg1);
                case 2:
                    return;
            }
        }
    }
}
