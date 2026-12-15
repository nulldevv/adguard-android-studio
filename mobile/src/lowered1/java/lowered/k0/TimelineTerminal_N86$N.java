package lowered.k0;

/** TimelineTerminal_N86.kt (k0.d$N) */
public final class TimelineTerminal_N86$N {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.k0.TimelineTerminal_N86$N) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.k0.TimelineTerminal_N86$N) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.c4.SerializedJsonView) view).g(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
