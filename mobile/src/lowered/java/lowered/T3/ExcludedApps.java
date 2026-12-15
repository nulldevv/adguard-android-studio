package lowered.T3;

/** ExcludedApps.kt (T3.a) */
public final class ExcludedApps {
    /** Ljava/util/Map; */
    public Object appsMap;

    /** <init>(Ljava/util/List;Landroid/content/Context;)V */
    public static void initialize(Object self, Object list, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(list, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    list = ((api.java.lang.Iterable) list).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) list).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) list).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.N8.o.m(o2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.java.lang.Number) o3).intValue();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 4:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 5:
                    list = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) list).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 10;
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o4 = api.T3.PackageManagerWrapper.a;
                    o4 = ((api.T3.PackageManagerWrapper) o4).i(context, i2);
                    o5 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o4, i3);
                    ((api.java.util.ArrayList) o5).$init(i3);
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.android.content.pm.PackageInfo.class);
                    o6 = api.e7.Tuples$n.$allocate();
                    o4 = ((api.android.content.pm.PackageInfo) o4).packageName;
                    o7 = api.java.lang.Integer.valueOf(i2);
                    ((api.e7.Tuples$n) o6).$init(o4, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 8; continue;
                case 10:
                    api.f7.q.C(list, o5);
                    block = 6; continue;
                case 11:
                    i0 = api.f7.q.x(list, i3);
                    i0 = api.f7.L.d(i0);
                    i2 = 16;
                    i0 = api.z7.l.c(i0, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i0);
                    list = ((api.java.lang.Iterable) list).iterator();
                case 12:
                    i0 = ((api.java.util.Iterator) list).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.java.util.Iterator) list).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o0).c();
                    o0 = ((api.e7.Tuples$n) o0).d();
                    ((api.java.util.Map) o2).put(o3, o0);
                    block = 12; continue;
                case 14:
                    list = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) list).$init();
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = ((api.java.util.Map) o2).containsKey(o1);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    i1 = 0;
                    o1 = null;
                    block = 25; continue;
                case 18:
                    o3 = api.x5.ReservedApps.a;
                    i4 = ((api.x5.ReservedApps) o3).a(o1);
                    if (i4 == 0) { block = 21; continue; }
                case 19:
                    o4 = api.e7.Tuples$n.$allocate();
                    i3 = ((api.x5.ReservedApps) o3).d(o1);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.e7.Tuples$n) o4).$init(o1, o3);
                case 20:
                    o1 = o4;
                    block = 25; continue;
                case 21:
                    o3 = api.T3.PackageManagerWrapper.a;
                    o3 = ((api.T3.PackageManagerWrapper) o3).a(context, o1);
                    if (o3 == null) { block = 23; continue; }
                case 22:
                    i3 = ((api.android.content.pm.ApplicationInfo) o3).uid;
                    block = 24; continue;
                case 23:
                    i3 = -1;
                case 24:
                    o4 = api.e7.Tuples$n.$allocate();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.e7.Tuples$n) o4).$init(o1, o3);
                    block = 20; continue;
                case 25:
                    if (o1 == null) { block = 15; continue; }
                case 26:
                    ((api.java.util.Collection) list).add(o1);
                    block = 15; continue;
                case 27:
                    list = api.f7.L.o(o2, list);
                    ((api.T3.ExcludedApps) self).appsMap = list;
                    return;
            }
        }
    }

    /** a()Ljava/util/Map; */
    public static Object getAppsMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T3.ExcludedApps) self).appsMap;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (other == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) other).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.T3.ExcludedApps.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.packagemanagement.ExcludedApps";
                    api.kotlin.jvm.internal.Intrinsics.e(other, o1);
                    other = bridge.Runtime.cast(other, api.T3.ExcludedApps.class);
                    o1 = ((api.T3.ExcludedApps) self).appsMap;
                    other = ((api.T3.ExcludedApps) other).appsMap;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.T3.ExcludedApps) self).appsMap;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }
}
