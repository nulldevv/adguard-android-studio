package lowered.t1;

/** t1.k$d */
public final class k$d {
    /** Lt1/k; */
    public Object e;

    /** <init>(Lt1/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.t1.k$d) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "json";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.t1.k$d) self).e;
                    o0 = api.t1.k.b(o0);
                    o1 = api.e3.d.j;
                    o1 = ((api.e3.d$a) o1).c();
                    arg1 = ((api.a3.c) o0).a(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.t1.k$d) self).e;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) arg1).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = api.t1.k.a(o0);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = ((api.K2.b) o4).a(o2);
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 2; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.t1.k$d) self).a(arg1);
        return arg1;
    }
}
