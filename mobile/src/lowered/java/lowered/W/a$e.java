package lowered.W;

/** W.a$e */
public final class a$e {
    /** LW/a$e; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W.a$e.$allocate();
        ((api.W.a$e) o0).$init();
        api.W.a$e.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)Ld3/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "arrayView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.c4.a) arg1).e();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o1 = api.W.a$e$a.a;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.d3.a.class);
                    o3 = ((api.java.lang.Enum) o3).name();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 2; continue; }
                case 4:
                    o0 = o2;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.d3.a.class);
                case 6:
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.a.class);
        arg1 = ((api.W.a$e) self).a(arg1);
        return arg1;
    }
}
