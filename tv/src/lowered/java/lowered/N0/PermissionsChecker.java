package lowered.N0;

/** PermissionsChecker.kt (N0.f) */
public final class PermissionsChecker {
    /** Ljava/util/Map; */
    public Object outboundProxyPermissions;
    /** Lp/a; */
    public Object browsersManager;
    public boolean filterAllAppsTraffic;
    /** LH/f; */
    public Object httpsFilteringChecker;
    /** Ljava/util/HashMap; */
    public Object permissions;

    /** <init>(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lp/a;ZLH/f;)V */
    public static void initialize(Object self, Object installedApps, Object filteringPermissions, Object outboundProxyPermissions, Object browsersManager, int filterAllAppsTraffic, Object httpsFilteringChecker) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0, i4 = 0, i5 = 0, i7 = 0, i11 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = filteringPermissions;
                    o2 = outboundProxyPermissions;
                    o3 = browsersManager;
                    o4 = httpsFilteringChecker;
                    o5 = "installedApps";
                    o6 = installedApps;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
                    o5 = "filteringPermissions";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o5 = "outboundProxyPermissions";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    o5 = "browsersManager";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o5);
                    o5 = "httpsFilteringChecker";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    ((api.java.lang.Object) self).$init();
                    ((api.N0.PermissionsChecker) o0).outboundProxyPermissions = o2;
                    ((api.N0.PermissionsChecker) o0).browsersManager = o3;
                    i2 = filterAllAppsTraffic;
                    ((api.N0.PermissionsChecker) o0).filterAllAppsTraffic = i2;
                    ((api.N0.PermissionsChecker) o0).httpsFilteringChecker = o4;
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o3 = ((api.java.lang.Iterable) installedApps).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    i5 = ((api.h.AppsProvider$d) o4).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.HashMap) o2).containsKey(o5);
                    if (i5 != 0) { block = 1; continue; }
                case 3:
                    i5 = ((api.h.AppsProvider$d) o4).c();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o5 = ((api.java.util.Map) o1).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.D.FilteringPermissionsBundle.class);
                    if (o5 == null) { block = 5; continue; }
                case 4:
                    i4 = ((api.h.AppsProvider$d) o4).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o12 = api.D.FilteringPermissionsBundle.$allocate();
                    i7 = ((api.D.FilteringPermissionsBundle) o5).k();
                    o8 = api.n6.q.m();
                    o9 = ((api.o1.PersistentFilteringPermissionsBundle) o5).getFilterTraffic();
                    o10 = ((api.o1.PersistentFilteringPermissionsBundle) o5).getBlockAds();
                    i11 = 0;
                    o11 = null;
                    o6 = o12;
                    ((api.D.FilteringPermissionsBundle) o6).$init(i7, o8, o9, o10, o11);
                    ((api.java.util.Map) o2).put(o4, o12);
                    block = 1; continue;
                case 5:
                    o5 = api.D.FilteringPermissionsBundle.$allocate();
                    i14 = ((api.h.AppsProvider$d) o4).c();
                    o15 = api.n6.q.m();
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o13 = o5;
                    ((api.D.FilteringPermissionsBundle) o13).$init(i14, o15, o16, o17, o18);
                    i4 = ((api.h.AppsProvider$d) o4).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 1; continue;
                case 6:
                    ((api.N0.PermissionsChecker) o0).permissions = o2;
                    return;
            }
        }
    }

    /** a(ILjava/lang/String;)Z */
    public static int a(Object self, int uid, Object packageName) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
                    i0 = ((api.N0.PermissionsChecker) self).filterAllAppsTraffic;
                    i1 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.N0.PermissionsChecker) self).browsersManager;
                    iA2 = ((api.p.BrowsersManager) o0).a(packageName);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    packageName = ((api.N0.PermissionsChecker) self).permissions;
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.HashMap) packageName).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.D.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    uid = ((api.D.FilteringPermissionsBundle) oA1).i();
                    uid = uid ^ i1;
                    block = 6; continue;
                case 5:
                    uid = 0;
                    oA1 = null;
                case 6:
                    return uid;
            }
        }
    }

    /** b(I)Z */
    public static int b(Object self, int uid) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.N0.PermissionsChecker) self).httpsFilteringChecker;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i1 = uid;
        uid = api.H.HttpsFilteringChecker.d(o0, i1, i2, i3, i4, o5);
        return uid;
    }

    /** c(I)Z */
    public static int c(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.PermissionsChecker) self).permissions;
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.HashMap) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.D.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.D.FilteringPermissionsBundle) oA1).j();
                    uid = uid ^ 1;
                    block = 3; continue;
                case 2:
                    uid = 0;
                    oA1 = null;
                case 3:
                    return uid;
            }
        }
    }

    /** d(I)Z */
    public static int d(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.PermissionsChecker) self).outboundProxyPermissions;
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.C0.OutboundProxyPermissionBundle.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.C0.OutboundProxyPermissionBundle) oA1).g();
                    block = 3; continue;
                case 2:
                    uid = 1;
                case 3:
                    return uid;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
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
                    o2 = api.N0.PermissionsChecker.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.protection.PermissionsChecker";
                    api.kotlin.jvm.internal.Intrinsics.d(other, o1);
                    other = bridge.Runtime.cast(other, api.N0.PermissionsChecker.class);
                    o1 = ((api.N0.PermissionsChecker) self).httpsFilteringChecker;
                    o3 = ((api.N0.PermissionsChecker) other).httpsFilteringChecker;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o1 = ((api.N0.PermissionsChecker) self).permissions;
                    o3 = ((api.N0.PermissionsChecker) other).permissions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    o1 = ((api.N0.PermissionsChecker) self).outboundProxyPermissions;
                    other = ((api.N0.PermissionsChecker) other).outboundProxyPermissions;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.N0.PermissionsChecker) self).httpsFilteringChecker;
        i0 = ((api.H.HttpsFilteringChecker) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.N0.PermissionsChecker) self).permissions;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.N0.PermissionsChecker) self).outboundProxyPermissions;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }
}
