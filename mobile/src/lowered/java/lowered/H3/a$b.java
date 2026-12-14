package lowered.H3;

/** H3.a$b */
public final class a$b {
    /** LH3/a$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H3.a$b.$allocate();
        ((api.H3.a$b) o0).$init();
        api.H3.a$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H3.a$b) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Ljava/util/Map; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.c4.a) arg1).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.L.h();
                    return arg1;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.H3.a$b$a.e;
                    o3 = ((api.c4.a) arg1).k(o2, o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    block = 7; continue;
                case 6:
                    o2 = api.e7.t.a(o2, o3);
                case 7:
                    if (o2 == null) { block = 3; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 9:
                    arg1 = api.f7.L.s(o1);
                    return arg1;
            }
        }
    }
}
