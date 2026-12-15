package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b$w$a) */
public final class FilteringManagerImpl$w$a {
    /** Lcom/adguard/android/management/filtering/b; */
    public Object e;
    public int i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;

    /** <init>(Lcom/adguard/android/management/filtering/b;ILkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).e = arg1;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).i = arg2;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).e;
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.O2(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).i;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 20; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).j;
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o2;
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.z1.PersistentFilteringPermissionsBundle.class);
                    o4 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    o4 = api.f7.q.d1(o4);
                    o5 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 2; continue; }
                case 5:
                    o6 = ((api.java.util.Iterator) o5).next();
                    i6 = ((api.java.util.Set) o4).contains(o6);
                    if (i6 == 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = o3;
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o1 == null) { block = 18; continue; }
                case 9:
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).setFilterTraffic(o3);
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).i;
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o1).getPackageNames();
                    if (o0 == null) { block = 17; continue; }
                case 10:
                    i3 = ((api.java.util.Collection) o0).size();
                    i4 = ((api.java.util.Collection) o2).size();
                    if (i3 == i4) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    o0 = api.f7.q.b1(o0);
                    o3 = ((api.java.util.Collection) o2).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 19; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o0).contains(o4);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.java.util.List) o0).remove(o4);
                    block = 13; continue;
                case 17:
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o0).a();
                    o1 = ((api.z1.PersistentFilteringPermissionsBundle) o1).getPackageNames();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Group for uid ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(iA1);
                    arg1 = " has been changed. Old group: ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    arg1 = ", new group: ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).debug(arg1);
                    block = 19; continue;
                case 18:
                    o0 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o0;
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).$init(o2, o3, o4, o5, i6, o7);
                    ((api.java.util.List) arg1).add(o0);
                case 19:
                    return;
                case 20:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) arg1).a();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w$a) self).i;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No package names associated with uid ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).debug(o0);
                    return;
            }
        }
    }
}
