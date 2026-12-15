package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b$A$a) */
public final class FilteringManagerImpl$A$a {
    /** Lcom/adguard/android/management/filtering/b; */
    public Object e;
    public int i;
    public boolean j;

    /** <init>(Lcom/adguard/android/management/filtering/b;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).e = arg1;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).i = arg2;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).e;
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.O2(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).i;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) arg1).a();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).i;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No package names associated with uid ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).debug(o0);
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
                    if (o1 == null) { block = 19; continue; }
                case 10:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).j;
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).setFilterTraffic(arg1);
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).i;
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o1).getPackageNames();
                    if (o0 == null) { block = 18; continue; }
                case 11:
                    i3 = ((api.java.util.Collection) o0).size();
                    i4 = ((api.java.util.Collection) o2).size();
                    if (i3 == i4) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o0 = api.f7.q.b1(o0);
                    o3 = ((api.java.util.Collection) o2).iterator();
                case 14:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 15:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o0).contains(o4);
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    ((api.java.util.List) o0).remove(o4);
                    block = 14; continue;
                case 18:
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
                    block = 20; continue;
                case 19:
                    o0 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A$a) self).j;
                    o3 = api.java.lang.Boolean.valueOf(i1);
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o0;
                    ((api.z1.PersistentFilteringPermissionsBundle) o1).$init(o2, o3, o4, o5, i6, o7);
                    ((api.java.util.List) arg1).add(o0);
                case 20:
                    return;
            }
        }
    }
}
