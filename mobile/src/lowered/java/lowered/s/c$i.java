package lowered.s;

/** s.c$i */
public final class c$i {
    /** LT0/i; */
    public Object e;
    /** Ls/c; */
    public Object i;

    /** <init>(LT0/i;Ls/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.s.c$i) self).e = arg1;
        ((api.s.c$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.s.c$i) self).invoke();
        o0 = api.e7.E.a;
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
                    o0 = ((api.s.c$i) self).e;
                    o0 = ((api.T0.i) o0).f();
                    o1 = api.s.c$i$a.a;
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
                    o0 = ((api.s.c$i) self).i;
                    o1 = api.s.e.Watching;
                    api.s.c.wb(o0, o1);
                    o0 = ((api.s.c$i) self).i;
                    o1 = api.s.c.o7(o0);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.s.a[].class);
                    api.s.c.C7(o0, o1);
                    block = 9; continue;
                case 5:
                    o0 = ((api.s.c$i) self).i;
                    o1 = api.s.e.Standby;
                    api.s.c.wb(o0, o1);
                    o0 = ((api.s.c$i) self).i;
                    o0 = api.s.c.R0(o0);
                    o0 = ((api.java.util.HashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = ((api.s.c$i) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.s.c$e.class);
                    o3 = api.s.c.U0(o1);
                    o2 = ((api.s.c$e) o2).a();
                    ((api.S4.b) o3).k(o2);
                    block = 6; continue;
                case 8:
                    o0 = ((api.s.c$i) self).i;
                    o0 = api.s.c.R0(o0);
                    ((api.java.util.HashMap) o0).clear();
                case 9:
                    return;
            }
        }
    }
}
