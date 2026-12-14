package lowered.t1;

/** t1.o$e */
public final class o$e {
    /** LA/a; */
    public Object e;
    /** Lo1/g; */
    public Object i;

    /** <init>(LA/a;Lo1/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.t1.o$e) self).e = arg1;
        ((api.t1.o$e) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.t1.o$e) self).invoke(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$updateExtensionInfos";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.o$e) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.o1.g.class);
                    o2 = ((api.o1.g) o2).d();
                    o3 = ((api.A.a) o0).d();
                    o3 = ((api.A.c) o3).d();
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o1.g.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.t1.o$e) self).i;
                    o0 = ((api.o1.g) arg1).f();
                    ((api.o1.g) o1).j(o0);
                    o0 = ((api.o1.g) arg1).e();
                    ((api.o1.g) o1).i(o0);
                    o0 = ((api.o1.g) arg1).c();
                    ((api.o1.g) o1).h(o0);
                    l2 = ((api.o1.g) arg1).b();
                    ((api.o1.g) o1).g(l2);
                case 7:
                    return;
            }
        }
    }
}
