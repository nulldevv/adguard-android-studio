package lowered.K2;

/** K2.a$f */
public final class a$f {
    /** LK2/a$f; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.K2.a$f.$allocate();
        ((api.K2.a$f) o0).$init();
        api.K2.a$f.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K2.a$f) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Ljava/util/Map; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.f3.a) arg1).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.L.h();
                    return arg1;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.V7.o.m(o2);
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 8; continue; }
                case 5:
                    o5 = api.K2.a$f$a.e;
                    o2 = ((api.f3.a) arg1).k(o2, o5);
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o4 = api.m6.t.a(o3, o2);
                case 8:
                    if (o4 == null) { block = 3; continue; }
                case 9:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 3; continue;
                case 10:
                    arg1 = api.n6.L.s(o1);
                    return arg1;
            }
        }
    }
}
