package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b$z$a) */
public final class FilteringManagerImpl$z$a {
    /** Lcom/adguard/android/management/filtering/b; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    public boolean j;

    /** <init>(Lcom/adguard/android/management/filtering/b;Ljava/util/List;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).e = arg1;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).i = arg2;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).e;
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.O2(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).i;
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z$a) self).j;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o0).get(o4);
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    o4 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o4).a();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "No package names associated with uid ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).debug(o3);
                    block = 1; continue;
                case 4:
                    o4 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.z1.PersistentFilteringPermissionsBundle.class);
                    o7 = ((api.z1.PersistentFilteringPermissionsBundle) o7).getPackageNames();
                    o7 = api.f7.q.d1(o7);
                    o8 = ((api.java.lang.Iterable) o6).iterator();
                case 7:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 5; continue; }
                case 8:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i9 = ((api.java.util.Set) o7).contains(o9);
                    if (i9 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i5 = 0;
                    o5 = null;
                case 11:
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o5 == null) { block = 21; continue; }
                case 12:
                    o4 = api.java.lang.Boolean.valueOf(i2);
                    ((api.z1.PersistentFilteringPermissionsBundle) o5).setBlockAds(o4);
                    o4 = ((api.z1.PersistentFilteringPermissionsBundle) o5).getPackageNames();
                    if (o4 == null) { block = 20; continue; }
                case 13:
                    i7 = ((api.java.util.Collection) o4).size();
                    i8 = ((api.java.util.Collection) o6).size();
                    if (i7 == i8) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    o4 = api.f7.q.b1(o4);
                    o7 = ((api.java.util.Collection) o6).iterator();
                case 16:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 1; continue; }
                case 17:
                    o8 = ((api.java.util.Iterator) o7).next();
                    i9 = ((api.java.util.List) o4).contains(o8);
                    if (i9 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    ((api.java.util.List) o4).remove(o8);
                    block = 16; continue;
                case 20:
                    o4 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o4).a();
                    o5 = ((api.z1.PersistentFilteringPermissionsBundle) o5).getPackageNames();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Group for uid ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i3);
                    o3 = " has been changed. Old group: ";
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    o3 = ", new group: ";
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    ((api.java.lang.StringBuilder) o7).append$2(o6);
                    o3 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o4).debug(o3);
                    block = 1; continue;
                case 21:
                    o3 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    o8 = api.java.lang.Boolean.valueOf(i2);
                    i10 = 10;
                    i11 = 0;
                    o11 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o3;
                    ((api.z1.PersistentFilteringPermissionsBundle) o5).$init(o6, o7, o8, o9, i10, o11);
                    ((api.java.util.List) arg1).add(o3);
                    block = 1; continue;
                case 22:
                    return;
            }
        }
    }
}
