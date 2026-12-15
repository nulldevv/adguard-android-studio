package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j$w$a) */
public final class HttpsFilteringManagerImpl$w$a {
    /** LJ/j; */
    public Object e;
    public int i;

    /** <init>(LJ/j;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.J.HttpsFilteringManagerImpl$w$a) self).e = arg1;
        ((api.J.HttpsFilteringManagerImpl$w$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.J.HttpsFilteringManagerImpl$w$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J.HttpsFilteringManagerImpl$w$a) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.z(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    i1 = ((api.J.HttpsFilteringManagerImpl$w$a) self).i;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistentFilteringPermissionsBundle.class);
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    o3 = api.f7.q.d1(o3);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i5 = ((api.java.util.Set) o3).contains(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).setFilterHttpsTraffic(o2);
                case 12:
                    return;
            }
        }
    }
}
