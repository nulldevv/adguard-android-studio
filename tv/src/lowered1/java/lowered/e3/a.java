package lowered.e3;

/** e3.a */
public final class a {
    /** LB6/a; */
    public Object e;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "valueDeserializerFactory";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.a) self).e = arg1;
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.e3.a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Ljava/util/Map; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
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
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.V7.o.m(o2);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    o4 = ((api.e3.a) self).e;
                    o4 = ((api.B6.a) o4).invoke();
                    o4 = bridge.Runtime.cast(o4, api.a3.a.class);
                    o2 = ((api.f3.a) arg1).p(o2, o4);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }
}
