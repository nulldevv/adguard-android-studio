package lowered.C3;

/** C3.o$a */
public final class o$a {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.C3.o$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LC3/r;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "manager";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C3.o$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C3.e.class);
                    ((api.C3.r) arg1).a(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C3.r.class);
        ((api.C3.o$a) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
