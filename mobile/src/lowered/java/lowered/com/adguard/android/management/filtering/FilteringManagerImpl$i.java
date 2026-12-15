package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b$i) */
public final class FilteringManagerImpl$i {
    /** Lcom/adguard/android/management/filtering/b; */
    public Object e;
    /** Ljava/util/Map; */
    public Object i;
    /** Lcom/adguard/android/management/filtering/b$e; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;

    /** <init>(Lcom/adguard/android/management/filtering/b;Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).e = arg1;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).i = arg2;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).j = arg3;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldPermissions";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).i;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).j;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).k;
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.z1.PersistentFilteringPermissionsBundle.class);
                    o5 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o5).next();
                    i7 = ((api.java.util.Map) o0).containsKey(o6);
                    if (i7 == 0) { block = 3; continue; }
                case 5:
                    o5 = ((api.java.util.Map) o0).get(o6);
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    o6 = api.com.adguard.android.management.filtering.FilteringManagerImpl$i$a.a;
                    i7 = ((api.java.lang.Enum) o1).ordinal();
                    i6 = ((int[]) o6)[i7];
                    i7 = 1;
                    if (i6 == i7) { block = 11; continue; }
                case 8:
                    i7 = 2;
                    if (i6 == i7) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    ((api.kotlin.jvm.functions.Function2) o2).invoke(o4, o5);
                    block = 13; continue;
                case 11:
                    if (o5 == null) { block = 13; continue; }
                case 12:
                    ((api.kotlin.jvm.functions.Function2) o2).invoke(o4, o5);
                case 13:
                    o4 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 1; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    ((api.java.util.Map) o0).remove(o5);
                    block = 14; continue;
                case 16:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).e;
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.O2(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 17:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 18:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o3, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 19:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = api.java.lang.Integer.valueOf(i4);
                    o6 = api.e7.Tuples$t.a(o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 19; continue;
                case 21:
                    api.f7.q.C(o1, o5);
                    block = 17; continue;
                case 22:
                    o1 = api.f7.L.s(o1);
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init();
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) self).i;
                    o3 = ((api.java.util.Map) o3).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 31; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o8 = o4;
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Boolean.class);
                    i4 = ((api.java.util.HashSet) o2).contains(o5);
                    if (i4 != 0) { block = 23; continue; }
                case 25:
                    o4 = ((api.java.util.Map) o1).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    if (o4 == null) { block = 29; continue; }
                case 26:
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = ((api.java.util.Map) o0).get(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 == null) { block = 29; continue; }
                case 27:
                    ((api.java.util.AbstractCollection) o2).addAll(o4);
                case 28:
                    o7 = o4;
                    block = 30; continue;
                case 29:
                    o4 = api.f7.q.e(o5);
                    o6 = api.com.adguard.android.management.filtering.FilteringManagerImpl.A5();
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o6).a();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o9 = "No group associated with packageName ";
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o6).debug(o5);
                    block = 28; continue;
                case 30:
                    o4 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    i11 = 12;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = o4;
                    ((api.z1.PersistentFilteringPermissionsBundle) o6).$init(o7, o8, o9, o10, i11, o12);
                    ((api.java.util.List) arg1).add(o4);
                    block = 23; continue;
                case 31:
                    return;
            }
        }
    }
}
