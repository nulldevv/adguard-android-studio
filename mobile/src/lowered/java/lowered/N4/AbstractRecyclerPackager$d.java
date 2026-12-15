package lowered.N4;

/** AbstractRecyclerPackager.kt (N4.a$d) */
public final class AbstractRecyclerPackager$d {
    /** LN4/a; */
    public Object e;
    /** Lt7/a; */
    public Object i;
    /** Lj3/a; */
    public Object j;
    /** LC5/b; */
    public Object k;

    /** <init>(LN4/a;Lt7/a;Lj3/a;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.N4.AbstractRecyclerPackager$d) self).e = arg1;
        ((api.N4.AbstractRecyclerPackager$d) self).i = arg2;
        ((api.N4.AbstractRecyclerPackager$d) self).j = arg3;
        ((api.N4.AbstractRecyclerPackager$d) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cachedList";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.N4.AbstractRecyclerPackager$d) self).e;
                    o0 = api.N4.AbstractRecyclerPackager.e(o0);
                    if (o0 == null) { block = 15; continue; }
                case 1:
                    o0 = ((api.N4.SearchHandlers$i) o0).m();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    o1 = ((api.N4.AbstractRecyclerPackager$d) self).i;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.N4.AbstractRecyclerPackager$d) self).j;
                    o3 = ((api.N4.AbstractRecyclerPackager$d) self).k;
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    ((api.C5.OptionalHolder) o3).e(arg1);
                    o2 = ((api.j3.CacheBox) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = o2;
                case 7:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.N4.RecyclerEntities$S.class);
                    o4 = ((api.kotlin.jvm.functions.Function2) o0).invoke(o4, o1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 8; continue;
                case 11:
                    arg1 = ((api.N4.AbstractRecyclerPackager$d) self).e;
                    api.N4.AbstractRecyclerPackager.j(arg1, o2);
                    arg1 = ((api.N4.AbstractRecyclerPackager$d) self).e;
                    arg1 = api.N4.AbstractRecyclerPackager.e(arg1);
                    if (arg1 == null) { block = 14; continue; }
                case 12:
                    arg1 = ((api.N4.SearchHandlers$i) arg1).o();
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                case 14:
                    return o2;
                case 15:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        arg1 = ((api.N4.AbstractRecyclerPackager$d) self).a(arg1);
        return arg1;
    }
}
