package lowered.w8;

/** w8.n */
public final class n {
    /** LJ7/M; */
    public Object a;

    /** <init>(LJ7/M;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "packageFragmentProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w8.n) self).a = arg1;
        return;
    }

    /** a(Li8/b;)Lw8/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.w8.n) self).a;
                    o1 = ((api.i8.b) arg1).h();
                    o2 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = api.J7.O.c(o0, o1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.L.class);
                    i2 = (o1 instanceof api.w8.o ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.w8.o.class);
                    o1 = ((api.w8.o) o1).G0();
                    o1 = ((api.w8.h) o1).a(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 4:
                    return o1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
