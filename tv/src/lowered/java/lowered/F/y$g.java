package lowered.F;

/** F.y$g */
public final class y$g {
    /** Ljava/util/HashSet; */
    public Object a;
    /** LF/y; */
    public Object b;

    /** <init>(LF/y;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.F.y$g) self).b = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.F.y$g) self).a = arg1;
        return;
    }

    /** a(LF/y$g;Lm6/n;J)V */
    public static void a(Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.F.y$g) arg1).e(arg2, arg3);
        return;
    }

    /** b(Ljava/lang/String;I)V */
    public static void b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.F.y$g) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.F.y$g) self).a;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                        o3 = ((api.m6.n) o3).c();
                        i3 = api.kotlin.jvm.internal.p.a(o3, arg1);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (o2 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = api.F.y.V1();
                        o1 = ((api.F.y$d) o1).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Adding app ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " with uid ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        o3 = " to the temporary allowed apps";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) o1).debug(o2);
                        o1 = ((api.F.y$g) self).a;
                        o2 = api.java.lang.Integer.valueOf(arg2);
                        o2 = api.m6.t.a(arg1, o2);
                        ((api.java.util.HashSet) o1).add(o2);
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = api.m6.t.a(arg1, oA2);
                        l1 = 60000L;
                        ((api.F.y$g) self).e(arg1, l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Ljava/util/HashSet; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.y$g) self).a;
        return o0;
    }

    /** d(I)Z */
    public static int d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.y$g) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.F.y$g) self).a;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                        o3 = ((api.m6.n) o3).d();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                        i3 = ((api.java.lang.Number) o3).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i3 != arg1) { block = 2; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    oA1 = caughtError;
                    block = 12; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    arg1 = 1;
                    block = 11; continue;
                case 10:
                    arg1 = 0;
                    oA1 = null;
                case 11:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** e(Lm6/n;J)V */
    public static void e(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.F.y$g) self).b;
        o0 = api.F.y.f2(o0);
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.F.y$g$a.$allocate();
        o2 = ((api.F.y$g) self).b;
        ((api.F.y$g$a) o1).$init(self, arg1, o2);
        ((api.p2.O) o0).d(arg2, o1);
        return;
    }
}
