package lowered.G;

/** FilteringLogManager.kt (G.n$j$a) */
public final class FilteringLogManager$j$a {
    /** Ljava/util/ArrayDeque; */
    public Object e;
    /** LG/n; */
    public Object i;

    /** <init>(Ljava/util/ArrayDeque;LG/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$j$a) self).e = arg1;
        ((api.G.FilteringLogManager$j$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.G.FilteringLogManager$j$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.G.FilteringLogManager$j$a) self).e;
                    o1 = ((api.G.FilteringLogManager$j$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.B1.PersistentFilteringLogData.class);
                    o4 = api.G.FilteringLogManager.wb(o1, o3);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    l5 = ((api.B1.PersistentFilteringLogData) o3).b();
                    o3 = api.java.lang.Long.valueOf(l5);
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 7:
                    arg1 = api.G.FilteringLogManager.Kb(o1, o2);
                    ((api.java.util.ArrayDeque) o0).addAll(arg1);
                    return;
            }
        }
    }
}
