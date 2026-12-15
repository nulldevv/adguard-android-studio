package lowered.G;

/** FilteringLogManager.kt (G.n$C) */
public final class FilteringLogManager$C {
    /** Ljava/util/Set; */
    public Object e;
    /** LG/n; */
    public Object i;
    /** Ljava/util/ArrayList; */
    public Object j;

    /** <init>(Ljava/util/Set;LG/n;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$C) self).e = arg1;
        ((api.G.FilteringLogManager$C) self).i = arg2;
        ((api.G.FilteringLogManager$C) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.G.FilteringLogManager$C) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0;
        long l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.G.FilteringLogManager$C) self).e;
                    o1 = ((api.G.FilteringLogManager$C) self).i;
                    o2 = ((api.G.FilteringLogManager$C) self).j;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.B1.PersistentFilteringLogData.class);
                    l4 = ((api.B1.PersistentFilteringLogData) o3).b();
                    o4 = api.java.lang.Long.valueOf(l4);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.G.FilteringLogManager.Cb(o1);
                    o5 = ((api.B1.PersistentFilteringLogData) o3).a();
                    o6 = api.G.h.e;
                    o4 = ((api.X3.JsonSerializer) o4).b(o5, o6);
                    if (o4 != null) { block = 1; continue; }
                case 4:
                    l3 = ((api.B1.PersistentFilteringLogData) o3).b();
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.ArrayList) o2).add(o3);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }
}
