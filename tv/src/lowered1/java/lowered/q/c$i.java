package lowered.q;

/** q.c$i */
public final class c$i {
    /** LN0/i; */
    public Object e;
    /** Lq/c; */
    public Object i;

    /** <init>(LN0/i;Lq/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.q.c$i) self).e = arg1;
        ((api.q.c$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.q.c$i) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q.c$i) self).e;
                    o0 = ((api.N0.i) o0).f();
                    o1 = api.q.c$i$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 5;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = ((api.q.c$i) self).i;
                    o1 = api.q.e.Watching;
                    api.q.c.f2(o0, o1);
                    o0 = ((api.q.c$i) self).i;
                    o1 = api.q.c.b2(o0);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf$2(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.q.a[].class);
                    api.q.c.c2(o0, o1);
                    block = 9; continue;
                case 5:
                    o0 = ((api.q.c$i) self).i;
                    o1 = api.q.e.Standby;
                    api.q.c.f2(o0, o1);
                    o0 = ((api.q.c$i) self).i;
                    o0 = api.q.c.R1(o0);
                    o0 = ((api.java.util.HashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = ((api.q.c$i) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.q.c$e.class);
                    o3 = api.q.c.S1(o1);
                    o2 = ((api.q.c$e) o2).a();
                    ((api.P3.b) o3).k(o2);
                    block = 6; continue;
                case 8:
                    o0 = ((api.q.c$i) self).i;
                    o0 = api.q.c.R1(o0);
                    ((api.java.util.HashMap) o0).clear();
                case 9:
                    return;
            }
        }
    }
}
