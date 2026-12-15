package lowered.k0;

/** TimelineTerminal_N88.kt (k0.f$r) */
public final class TimelineTerminal_N88$r {
    /** Ljava/util/Map; */
    public Object e;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.k0.TimelineTerminal_N88$r) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/a;)Le7/E; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "nestedView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.c4.DeserializedJsonView) arg1).i();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.k0.TimelineTerminal_N88$r) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.c4.DeserializedJsonView) arg1).g(o2);
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 2; continue;
                case 4:
                    arg1 = api.e7.Unit.a;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.k0.TimelineTerminal_N88$r) self).a(arg1);
        return arg1;
    }
}
