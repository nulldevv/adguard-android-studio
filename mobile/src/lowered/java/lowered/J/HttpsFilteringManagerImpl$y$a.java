package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j$y$a) */
public final class HttpsFilteringManagerImpl$y$a {
    /** LJ/j; */
    public Object e;
    public int i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(LJ/j;ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.J.HttpsFilteringManagerImpl$y$a) self).e = arg1;
        ((api.J.HttpsFilteringManagerImpl$y$a) self).i = arg2;
        ((api.J.HttpsFilteringManagerImpl$y$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.J.HttpsFilteringManagerImpl$y$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J.HttpsFilteringManagerImpl$y$a) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.z(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    i1 = ((api.J.HttpsFilteringManagerImpl$y$a) self).i;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.J.HttpsFilteringManagerImpl.K1();
                    i0 = ((api.J.HttpsFilteringManagerImpl$y$a) self).i;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", cannot update permissions list";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 2:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistentFilteringPermissionsBundle.class);
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    o3 = api.f7.q.d1(o3);
                    o4 = ((api.java.lang.Iterable) o2).iterator();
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
                    i1 = 0;
                    o1 = null;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o1 == null) { block = 18; continue; }
                case 10:
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o1).getPackageNames();
                    if (o0 == null) { block = 18; continue; }
                case 11:
                    i3 = ((api.java.util.Collection) o0).size();
                    i4 = ((api.java.util.Collection) o2).size();
                    if (i3 == i4) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    o0 = api.f7.q.b1(o0);
                    o3 = ((api.java.util.Collection) o2).iterator();
                case 14:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 18; continue; }
                case 15:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o0).contains(o4);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    o0 = api.J.HttpsFilteringManagerImpl.K1();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "App group with id has been changed. Old packages list: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o4 = ", new packages list: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o3);
                    block = 18; continue;
                case 17:
                    ((api.java.util.List) o0).remove(o4);
                    block = 14; continue;
                case 18:
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.J.HttpsFilteringManagerImpl$y$a) self).j;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).setFilterHttpsTraffic(arg1);
                    block = 21; continue;
                case 20:
                    o0 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    o1 = ((api.J.HttpsFilteringManagerImpl$y$a) self).j;
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).$init(o2, o3, o4, o5, i6, o7);
                    ((api.java.util.List) arg1).add(o0);
                case 21:
                    return;
            }
        }
    }
}
