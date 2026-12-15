package lowered.E;

/** FilteringLogEvents.kt (E.h$i$x) */
public final class FilteringLogEvents$i$x {
    /** LE/h$i$x; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.E.FilteringLogEvents$i$x.$allocate();
        ((api.E.FilteringLogEvents$i$x) o0).$init();
        api.E.FilteringLogEvents$i$x.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lf3/a;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.f3.DeserializedJsonView) arg1).i();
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
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.V7.o.m(o2);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    o4 = api.E.FilteringLogEvents$i$x$a.e;
                    o2 = ((api.f3.DeserializedJsonView) arg1).m(o2, o4);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = api.n6.q.j0(o2);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o2 = api.n6.q.m();
                case 8:
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.DeserializedJsonView.class);
        arg1 = ((api.E.FilteringLogEvents$i$x) self).a(arg1);
        return arg1;
    }
}
