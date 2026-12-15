package lowered.G;

/** FilteringLogManager.kt (G.n$y) */
public final class FilteringLogManager$y {
    /** LG/n; */
    public Object e;
    public long i;

    /** <init>(LG/n;J)V */
    public static void initialize(Object self, Object arg1, long arg2) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$y) self).e = arg1;
        ((api.G.FilteringLogManager$y) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LC5/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager$y) self).e;
                    o0 = api.G.FilteringLogManager.zb(o0);
                    l1 = ((api.G.FilteringLogManager$y) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o5).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o5).longValue();
                    i5 = Long.compare(l5, l1);
                    if (i5 != 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = o4;
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.e7.Tuples$n) o3).d();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.G.h.class);
                case 7:
                    o0 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o0).$init(o4);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$y) self).a();
        return o0;
    }
}
