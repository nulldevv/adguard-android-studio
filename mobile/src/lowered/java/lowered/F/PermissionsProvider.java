package lowered.F;

/** PermissionsProvider.kt (F.b) */
public final class PermissionsProvider {
    /** LF/b$d; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** LE1/p; */
    public Object storage;
    /** Lh/d; */
    public Object appsProvider;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/L; */
    public Object singleThread;
    /** LF/b$c; */
    public Object assistant;
    /** Lj3/a; */
    public Object permissionsBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F.PermissionsProvider$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F.PermissionsProvider$d) o0).$init(o1);
        api.F.PermissionsProvider.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.F.PermissionsProvider.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.F.PermissionsProvider.h = o0;
        return;
    }

    /** <init>(LE1/p;Lh/d;Lm3/e;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object appsProvider, Object bus, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.F.PermissionsProvider) self).storage = storage;
        ((api.F.PermissionsProvider) self).appsProvider = appsProvider;
        ((api.F.PermissionsProvider) self).jsonSerializer = jsonSerializer;
        storage = "permissions-provider";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.F.PermissionsProvider) self).singleThread = storage;
        appsProvider = api.F.PermissionsProvider$c.$allocate();
        ((api.F.PermissionsProvider$c) appsProvider).$init();
        ((api.F.PermissionsProvider) self).assistant = appsProvider;
        appsProvider = api.j3.CacheBox.$allocate();
        o1 = api.j3.CacheExpire$b.b;
        o4 = api.F.PermissionsProvider$k.$allocate();
        ((api.F.PermissionsProvider$k) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = appsProvider;
        ((api.j3.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.F.PermissionsProvider) self).permissionsBox = appsProvider;
        appsProvider = api.F.PermissionsProvider$a.$allocate();
        ((api.F.PermissionsProvider$a) appsProvider).$init(self);
        ((api.m3.WorkExecutor$P) storage).d(appsProvider);
        o5 = api.F.PermissionsProvider$b.$allocate();
        ((api.F.PermissionsProvider$b) o5).$init(self);
        storage = api.u1.PackageReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(storage);
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.F.PermissionsProvider) arg1).j(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** b(LF/b;[LF/b$e;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.F.PermissionsProvider) arg1).k(arg2);
        return;
    }

    /** c(LF/b;)Lh/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.F.PermissionsProvider) arg1).appsProvider;
        return arg1;
    }

    /** d(LF/b;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.F.PermissionsProvider) arg1).getFilteringPermissionsList();
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.F.PermissionsProvider.h;
        return o0;
    }

    /** f(LF/b;)Lj3/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.F.PermissionsProvider) arg1).permissionsBox;
        return arg1;
    }

    /** g(LF/b;Lu1/d$b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.F.PermissionsProvider) arg1).u(arg2);
        return;
    }

    /** h([LF/b$e;)Lm3/s; */
    public static Object h(Object self, Object exclusions) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "exclusions";
        api.kotlin.jvm.internal.Intrinsics.g(exclusions, o0);
        o0 = ((api.F.PermissionsProvider) self).singleThread;
        o1 = api.F.PermissionsProvider$h.$allocate();
        ((api.F.PermissionsProvider$h) o1).$init(self, exclusions);
        exclusions = api.m3.WorkExecutor$Q.a(o0, o1);
        return exclusions;
    }

    /** i(Ljava/util/List;LF/b$e;)V */
    public static void i(Object self, Object packageNames, Object exclusions) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        o0 = "exclusions";
        api.kotlin.jvm.internal.Intrinsics.g(exclusions, o0);
        o0 = ((api.F.PermissionsProvider) self).singleThread;
        o1 = api.F.PermissionsProvider$i.$allocate();
        ((api.F.PermissionsProvider$i) o1).$init(self, exclusions, packageNames);
        packageNames = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) packageNames).c();
        return;
    }

    /** j(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistentFilteringPermissionsBundle.class);
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    i3 = ((api.java.util.List) o3).contains(o0);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.z1.PersistentFilteringPermissionsBundle.class);
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(o2);
                    if (o0 != null) { block = 1; continue; }
                case 9:
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(o2);
                    block = 1; continue;
                case 10:
                    o1 = ((api.java.util.Map) arg4).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.java.util.Map) arg3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o3 = o1;
                    block = 15; continue;
                case 14:
                    o1 = api.f7.q.e(o0);
                    block = 13; continue;
                case 15:
                    o0 = api.z1.PersistentFilteringPermissionsBundle.$allocate();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 14;
                    i8 = 0;
                    o8 = null;
                    o2 = o0;
                    ((api.z1.PersistentFilteringPermissionsBundle) o2).$init(o3, o4, o5, o6, i7, o8);
                    ((api.kotlin.jvm.functions.Function1) arg6).invoke(o0);
                    ((api.java.util.List) arg1).add(o0);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** k([LF/b$e;)V */
    public static void k(Object self, Object exclusions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.PermissionsProvider) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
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
                case 3:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = api.java.lang.Integer.valueOf(i4);
                    o6 = api.e7.Tuples$t.a(o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o1, o5);
                    block = 1; continue;
                case 6:
                    o1 = api.f7.L.s(o1);
                    o2 = api.F.PermissionsProvider$j.$allocate();
                    ((api.F.PermissionsProvider$j) o2).$init(exclusions, self, o0, o1);
                    ((api.F.PermissionsProvider) self).y(o2);
                    return;
            }
        }
    }

    /** l()Ljava/util/List; */
    public static Object getBlockAdsDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = api.a4.ListDeserializer.$allocate();
                    o2 = api.D1.FilteringExclusion.k;
                    ((api.a4.ListDeserializer) o1).$init(o2);
                    o2 = ((api.F.PermissionsProvider) self).jsonSerializer;
                    o3 = "/preset/permissions/block_ads_exclusions.json";
                    o0 = ((api.x5.AssetsProvider) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.JsonSerializer) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.FilteringExclusion.class);
                    o3 = ((api.D1.FilteringExclusion) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** m(LF/b$e;Ljava/lang/String;)LD1/g; */
    public static Object m(Object self, Object defaultExclusions, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "defaultExclusions";
                    api.kotlin.jvm.internal.Intrinsics.g(defaultExclusions, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    o0 = api.F.PermissionsProvider$g.a;
                    iA1 = ((api.java.lang.Enum) defaultExclusions).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    defaultExclusions = ((api.F.PermissionsProvider) self).getBlockAdsDefaultExclusions();
                    block = 7; continue;
                case 4:
                    defaultExclusions = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) defaultExclusions).$init();
                    throw (Throwable) defaultExclusions;
                case 5:
                    defaultExclusions = ((api.F.PermissionsProvider) self).getFilterHttpsTrafficDefaultExclusions();
                    block = 7; continue;
                case 6:
                    defaultExclusions = ((api.F.PermissionsProvider) self).getFilterTrafficDefaultExclusions();
                case 7:
                    defaultExclusions = ((api.java.lang.Iterable) defaultExclusions).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) defaultExclusions).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) defaultExclusions).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.D1.FilteringExclusion.class);
                    o1 = ((api.D1.FilteringExclusion) o1).a();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, packageName);
                    if (i1 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.D1.FilteringExclusion.class);
                    return o0;
            }
        }
    }

    /** n()Ljava/util/List; */
    public static Object getFilterHttpsTrafficDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = api.a4.ListDeserializer.$allocate();
                    o2 = api.D1.FilteringExclusion.k;
                    ((api.a4.ListDeserializer) o1).$init(o2);
                    o2 = ((api.F.PermissionsProvider) self).jsonSerializer;
                    o3 = "/preset/permissions/filter_https_traffic_exclusions.json";
                    o0 = ((api.x5.AssetsProvider) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.JsonSerializer) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.FilteringExclusion.class);
                    o3 = ((api.D1.FilteringExclusion) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** o()Ljava/util/List; */
    public static Object getFilterHttpsTrafficDefaultInclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.PermissionsProvider) self).assistant;
        o0 = ((api.F.PermissionsProvider$c) o0).b();
        o0 = ((api.F.PermissionsProvider) self).p(o0);
        return o0;
    }

    /** p(LF/b$f;)Ljava/util/List; */
    public static Object p(Object self, Object inclusions) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    inclusions = ((api.F.PermissionsProvider) self).q(inclusions);
                    i1 = 1;
                    inclusions = ((api.x5.AssetsProvider) o0).e(inclusions, i1);
                    if (inclusions != null) { block = 2; continue; }
                case 1:
                    inclusions = api.f7.q.m();
                case 2:
                    return inclusions;
            }
        }
    }

    /** q(LF/b$f;)Ljava/lang/String; */
    public static Object q(Object self, Object list) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F.PermissionsProvider$g.b;
                    iA1 = ((api.java.lang.Enum) list).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    list = "/preset/permissions/filter_https_traffic_inclusions.txt";
                    block = 5; continue;
                case 3:
                    list = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) list).$init();
                    throw (Throwable) list;
                case 4:
                    list = "/preset/permissions/filter_https_traffic_inclusions_problematic_devices.txt";
                case 5:
                    return list;
            }
        }
    }

    /** r()Ljava/util/List; */
    public static Object getFilterTrafficDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = api.a4.ListDeserializer.$allocate();
                    o2 = api.D1.FilteringExclusion.k;
                    ((api.a4.ListDeserializer) o1).$init(o2);
                    o2 = ((api.F.PermissionsProvider) self).jsonSerializer;
                    o3 = "/preset/permissions/filter_traffic_exclusions.json";
                    o0 = ((api.x5.AssetsProvider) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X3.JsonSerializer) o2).b(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.D1.FilteringExclusion.class);
                    o3 = ((api.D1.FilteringExclusion) o3).a();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 8:
                    o1 = api.f7.q.m();
                case 9:
                    return o1;
            }
        }
    }

    /** s()Ljava/util/List; */
    public static Object getFilteringPermissionsList(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.PermissionsProvider) self).storage;
                    o0 = ((api.E1.FilteringPermissionsStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** t(Ljava/lang/String;)Z */
    public static int t(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    o0 = ((api.F.PermissionsProvider) self).getFilterHttpsTrafficDefaultInclusions();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = 1;
                    i1 = api.N8.o.x(o1, packageName, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    return i2;
            }
        }
    }

    /** u(Lu1/d$b;)V */
    public static void u(Object self, Object event) throws Throwable {
        event = ((api.F.PermissionsProvider) self).permissionsBox;
        ((api.j3.CacheBox) event).g();
        return;
    }

    /** v()Ljava/util/Map; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.PermissionsProvider) self).singleThread;
        o1 = api.F.PermissionsProvider$l.$allocate();
        ((api.F.PermissionsProvider$l) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.F.PermissionsProvider) self).singleThread;
        o1 = api.F.PermissionsProvider$m.$allocate();
        ((api.F.PermissionsProvider$m) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** x(Ljava/util/List;)V */
    public static void setFilteringPermissionsList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.PermissionsProvider) self).storage;
        ((api.E1.FilteringPermissionsStorage) o0).b(arg1);
        return;
    }

    /** y(Lkotlin/jvm/functions/Function1;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "block";
                        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                        o0 = ((api.F.PermissionsProvider) self).getFilteringPermissionsList();
                        o0 = api.f7.q.b1(o0);
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                        ((api.F.PermissionsProvider) self).setFilteringPermissionsList(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
