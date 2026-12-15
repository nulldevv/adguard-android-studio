package lowered.h;

/** AppsProvider.kt (h.d) */
public final class AppsProvider {
    /** Lh/d$f; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** Landroid/content/Context; */
    public Object context;
    /** Lx5/n; */
    public Object iconCache;
    /** Lm3/e; */
    public Object bus;
    /** Lh/f; */
    public Object localizedContextProvider;
    /** Lm3/N; */
    public Object threading;
    /** Lj3/a; */
    public Object appsBox;
    public String cachedLanguage;
    /** Lh/d$d; */
    public Object selfApp;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.AppsProvider$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.AppsProvider$f) o0).$init(o1);
        api.h.AppsProvider.i = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.h.AppsProvider.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.h.AppsProvider.j = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lx5/n;Lm3/e;Lh/f;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object iconCache, Object bus, Object localizedContextProvider, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i3 = 0, i4 = 0, i5 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0;
        o0 = self;
        o1 = context;
        o2 = iconCache;
        o7 = bus;
        o3 = localizedContextProvider;
        o4 = threading;
        o5 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o5);
        o5 = "iconCache";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o5);
        o5 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o5);
        o5 = "localizedContextProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o5);
        o5 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o5);
        ((api.java.lang.Object) self).$init();
        ((api.h.AppsProvider) o0).context = o1;
        ((api.h.AppsProvider) o0).iconCache = o2;
        ((api.h.AppsProvider) o0).bus = o7;
        ((api.h.AppsProvider) o0).localizedContextProvider = o3;
        ((api.h.AppsProvider) o0).threading = o4;
        o1 = api.j3.CacheBox.$allocate();
        o9 = api.j3.CacheExpire$b.b;
        o12 = api.h.AppsProvider$h.$allocate();
        ((api.h.AppsProvider$h) o12).$init(self);
        i13 = 6;
        i14 = 0;
        o14 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o8 = o1;
        ((api.j3.CacheBox) o8).$init(o9, i10, i11, o12, i13, o14);
        ((api.h.AppsProvider) o0).appsBox = o1;
        o1 = ((api.h.LocalizedContextProvider) localizedContextProvider).c();
        o1 = ((api.h.AppsProvider) self).u(o1);
        o1 = ((api.h.AppsProvider) self).A(o1);
        ((api.h.AppsProvider) o0).selfApp = o1;
        o6 = api.h.AppsProvider$a.$allocate();
        ((api.h.AppsProvider$a) o6).$init(self);
        o1 = api.u1.PackageReceiver$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        o6 = api.h.AppsProvider$b.$allocate();
        ((api.h.AppsProvider$b) o6).$init(self);
        o1 = api.e4.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        o6 = api.h.AppsProvider$c.$allocate();
        ((api.h.AppsProvider$c) o6).$init(self);
        o1 = api.u1.SystemLocaleChangeReceiver$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        o1 = api.h.AppsProvider.j;
        o2 = "Apps settings provider is initialized";
        ((api.C3.Logger) o1).info(o2);
        return;
    }

    /** b(Lh/d;)Lh/d$g; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.h.AppsProvider) arg1).l();
        return arg1;
    }

    /** c(Lh/d;)Lj3/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.AppsProvider) arg1).appsBox;
        return arg1;
    }

    /** d(Lh/d;)Landroid/content/Context; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.h.AppsProvider) arg1).context;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.h.AppsProvider.j;
        return o0;
    }

    /** f(Lh/d;Lh/d$g;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.h.AppsProvider) arg1).n(arg2, arg3);
        return;
    }

    /** g(Lh/d;Lh/d$g;Ljava/lang/String;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.h.AppsProvider) arg1).o(arg2, arg3);
        return;
    }

    /** h(Lh/d;Lu1/d$b;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.h.AppsProvider) arg1).r(arg2);
        return;
    }

    /** i(Lh/d;Le4/b;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.h.AppsProvider) arg1).s(arg2);
        return;
    }

    /** j(Lh/d;Lu1/f$b;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.h.AppsProvider) arg1).t(arg2);
        return;
    }

    /** A(Landroid/content/Context;)Lh/d$d; */
    public static Object A(Object self, Object pinnedContext) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T3.PackageManagerWrapper.a;
                    o1 = ((api.h.AppsProvider) self).context;
                    o1 = ((api.T3.PackageManagerWrapper) o0).e(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.h.AppsProvider) self).context;
                    o4 = ((api.android.content.pm.PackageInfo) o1).packageName;
                    o5 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o0 = ((api.T3.PackageManagerWrapper) o0).a(o3, o4);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = api.h.AppsProvider$d.$allocate();
                    o1 = ((api.android.content.pm.PackageInfo) o1).packageName;
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    pinnedContext = ((api.h.AppsProvider) self).x(o0, pinnedContext);
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).uid;
                    ((api.h.AppsProvider$d) o2).$init(o1, pinnedContext, i0);
                case 3:
                    return o2;
            }
        }
    }

    /** B(Landroid/content/Context;)Ljava/util/List; */
    public static Object B(Object self, Object pinnedContext) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.T3.PackageManagerWrapper.a;
                    o2 = ((api.h.AppsProvider) self).context;
                    o1 = ((api.T3.PackageManagerWrapper) o1).b(o2);
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.PackageInfo.class);
                    o3 = ((api.android.content.pm.PackageInfo) o2).packageName;
                    o4 = ((api.h.AppsProvider) self).context;
                    o4 = ((api.android.content.Context) o4).getPackageName();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 != 0) { block = 1; continue; }
                case 3:
                    i3 = ((api.h.AppsProvider) self).p(o2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = api.T3.PackageManagerWrapper.a;
                    o4 = ((api.h.AppsProvider) self).context;
                    o5 = ((api.android.content.pm.PackageInfo) o2).packageName;
                    o6 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o3 = ((api.T3.PackageManagerWrapper) o3).a(o4, o5);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = ((api.h.AppsProvider) self).x(o3, pinnedContext);
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    o4 = ((api.android.content.pm.PackageInfo) o2).packageName;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o6);
                case 8:
                    o5 = api.h.AppsProvider$d.$allocate();
                    o2 = ((api.android.content.pm.PackageInfo) o2).packageName;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o6);
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    i3 = ((api.android.content.pm.ApplicationInfo) o3).uid;
                    block = 11; continue;
                case 10:
                    i3 = -1;
                case 11:
                    ((api.h.AppsProvider$d) o5).$init(o2, o4, i3);
                    ((api.java.util.ArrayList) o0).add(o5);
                    block = 1; continue;
                case 12:
                    return o0;
            }
        }
    }

    /** a(Z)Ljava/util/List; */
    public static Object a(Object self, int withAdGuard) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider) self).appsBox;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.h.AppsProvider) self).v();
                        if (o1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.h.AppsProvider$g) o1).b();
                        if (o1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = api.f7.q.Z0(o1);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.h.AppsProvider) self).selfApp;
                        if (withAdGuard == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (o2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = api.f7.q.I0(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    oA1 = caughtError;
                    block = 13; continue;
                case 10:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 11:
                    try {
                        oA1 = api.f7.q.m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return oA1;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider) self).appsBox;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.h.AppsProvider.j;
                        o2 = "The language has changed, dropping the cached apps to read their labels anew";
                        ((api.C3.Logger) o1).info(o2);
                        i1 = 0;
                        o1 = null;
                        ((api.h.AppsProvider) self).cachedLanguage = o1;
                        o1 = ((api.h.AppsProvider) self).appsBox;
                        ((api.j3.CacheBox) o1).g();
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** l()Lh/d$g; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider) self).appsBox;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.h.AppsProvider) self).localizedContextProvider;
                        o1 = ((api.h.LocalizedContextProvider) o1).c();
                        o2 = ((api.h.AppsProvider) self).u(o1);
                        ((api.h.AppsProvider) self).cachedLanguage = o1;
                        o1 = ((api.h.AppsProvider) self).A(o2);
                        ((api.h.AppsProvider) self).selfApp = o1;
                        o1 = ((api.h.AppsProvider) self).B(o2);
                        o2 = api.h.Comparisons$i.$allocate();
                        ((api.h.Comparisons$i) o2).$init();
                        o1 = api.f7.q.S0(o1, o2);
                        i2 = ((api.java.util.List) o1).size();
                        i3 = 10;
                        i2 = api.java.lang.Math.min(i2, i3);
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i3 >= i2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.h.AppsProvider) self).iconCache;
                        o5 = ((api.java.util.List) o1).get(i3);
                        o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                        o5 = ((api.h.AppsProvider$d) o5).b();
                        ((api.x5.MemCache) o4).i(o5);
                        i3 = i3 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.f7.q.b1(o1);
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o2).$init();
                        o3 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                        i5 = ((api.h.AppsProvider$d) o5).c();
                        o5 = api.java.lang.Integer.valueOf(i5);
                        o6 = ((api.java.util.Map) o2).get(o5);
                        if (o6 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        ((api.java.util.Map) o2).put(o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                        o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                        o4 = ((api.h.AppsProvider$d) o4).b();
                        ((api.java.util.List) o6).add(o4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o2 = api.f7.L.w(o2);
                        o1 = api.e7.Tuples$t.a(o1, o2);
                        o2 = ((api.e7.Tuples$n) o1).a();
                        o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                        o1 = ((api.e7.Tuples$n) o1).b();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                        o3 = api.h.AppsProvider$g.$allocate();
                        ((api.h.AppsProvider$g) o3).$init(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o3;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** m(Ljava/lang/String;)Ljava/lang/String; */
    public static Object m(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    o0 = ((api.h.AppsProvider) self).localizedContextProvider;
                    o0 = ((api.h.LocalizedContextProvider) o0).c();
                    o0 = ((api.h.AppsProvider) self).u(o0);
                    o1 = "com.adguard.system";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(packageName, o1);
                    o2 = "getString(...)";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.vy;
                    packageName = ((api.android.content.Context) o0).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o2);
                    block = 5; continue;
                case 2:
                    o1 = "com.adguard.dns";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(packageName, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.rw;
                    packageName = ((api.android.content.Context) o0).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o2);
                    block = 5; continue;
                case 4:
                    try {
                        o1 = ((api.h.AppsProvider) self).context;
                        o1 = ((api.android.content.Context) o1).getPackageManager();
                        i2 = 128;
                        o1 = ((api.android.content.pm.PackageManager) o1).getApplicationInfo(packageName, i2);
                        o2 = "getApplicationInfo(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        packageName = ((api.h.AppsProvider) self).x(o1, o0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    return packageName;
            }
        }
    }

    /** n(Lh/d$g;Ljava/lang/String;)V */
    public static void n(Object self, Object apps, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider$g) apps).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o2 = ((api.h.AppsProvider$d) o2).b();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, packageName);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = api.T3.PackageManagerWrapper.a;
                    o1 = ((api.h.AppsProvider) self).context;
                    i2 = 4224;
                    o1 = ((api.T3.PackageManagerWrapper) o0).f(o1, packageName, i2);
                    if (o1 == null) { block = 17; continue; }
                case 8:
                    i1 = ((api.h.AppsProvider) self).p(o1);
                    if (i1 == 0) { block = 17; continue; }
                case 9:
                    o1 = ((api.h.AppsProvider) self).context;
                    o0 = ((api.T3.PackageManagerWrapper) o0).a(o1, packageName);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).uid;
                    block = 12; continue;
                case 11:
                    i0 = -1;
                case 12:
                    o1 = ((api.h.AppsProvider$g) apps).b();
                    o2 = api.h.AppsProvider$d.$allocate();
                    o3 = ((api.h.AppsProvider) self).m(packageName);
                    ((api.h.AppsProvider$d) o2).$init(packageName, o3, i0);
                    ((api.java.util.List) o1).add(o2);
                    o1 = ((api.h.AppsProvider$g) apps).b();
                    i2 = ((api.java.util.List) o1).size();
                    i3 = 1;
                    if (i2 <= i3) { block = 14; continue; }
                case 13:
                    o2 = api.h.Comparisons$j.$allocate();
                    ((api.h.Comparisons$j) o2).$init();
                    api.f7.q.B(o1, o2);
                case 14:
                    o1 = ((api.h.AppsProvider$g) apps).a();
                    o2 = api.java.lang.Integer.valueOf(i0);
                    apps = ((api.h.AppsProvider$g) apps).a();
                    o3 = api.java.lang.Integer.valueOf(i0);
                    apps = ((api.java.util.Map) apps).get(o3);
                    apps = bridge.Runtime.cast(apps, api.java.util.List.class);
                    if (apps != null) { block = 16; continue; }
                case 15:
                    apps = api.f7.q.m();
                case 16:
                    apps = api.f7.q.I0(apps, packageName);
                    ((api.java.util.Map) o1).put(o2, apps);
                    apps = ((api.h.AppsProvider) self).bus;
                    o1 = api.h.AppsProvider$e.$allocate();
                    ((api.h.AppsProvider$e) o1).$init(i0, packageName);
                    packageName = api.h.AppsProvider$e.class;
                    packageName = api.kotlin.jvm.internal.Reflection.b(packageName);
                    ((api.m3.Bus$e) apps).a(packageName, o1);
                case 17:
                    return;
            }
        }
    }

    /** o(Lh/d$g;Ljava/lang/String;)V */
    public static void o(Object self, Object apps, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider$g) apps).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o2 = ((api.h.AppsProvider$d) o2).b();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$d.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    apps = api.h.AppsProvider.j;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to find app with packageName ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) apps).debug(arg2);
                    return;
                case 7:
                    o0 = ((api.h.AppsProvider$g) apps).b();
                    i0 = ((api.java.util.List) o0).indexOf(o1);
                    i2 = -1;
                    i3 = 1;
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    o2 = ((api.h.AppsProvider$g) apps).b();
                    ((api.java.util.List) o2).remove(i0);
                    ((api.h.AppsProvider$g) apps).a();
                    i0 = i3;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    o2 = ((api.h.AppsProvider$g) apps).a();
                    i4 = ((api.h.AppsProvider$d) o1).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o2 = ((api.java.util.Map) o2).get(o4);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o4 = api.h.AppsProvider$e.class;
                    if (o2 != null) { block = 14; continue; }
                case 11:
                    apps = api.h.AppsProvider.j;
                    i2 = ((api.h.AppsProvider$d) o1).c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Failed to find app group with uid ";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) apps).debug(o2);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    apps = ((api.h.AppsProvider) self).bus;
                    o0 = api.h.AppsProvider$e.$allocate();
                    i1 = ((api.h.AppsProvider$d) o1).c();
                    ((api.h.AppsProvider$e) o0).$init(i1, arg2);
                    arg2 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.m3.Bus$e) apps).a(arg2, o0);
                case 13:
                    return;
                case 14:
                    i0 = ((api.java.util.List) o2).size();
                    if (i0 != i3) { block = 17; continue; }
                case 15:
                    o0 = api.f7.q.n0(o2);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg2);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    apps = ((api.h.AppsProvider$g) apps).a();
                    i0 = ((api.h.AppsProvider$d) o1).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.Map) apps).remove(o0);
                    block = 18; continue;
                case 17:
                    apps = ((api.h.AppsProvider$g) apps).a();
                    i0 = ((api.h.AppsProvider$d) o1).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o2 = api.f7.q.E0(o2, arg2);
                    ((api.java.util.Map) apps).put(o0, o2);
                case 18:
                    apps = ((api.h.AppsProvider) self).bus;
                    o0 = api.h.AppsProvider$e.$allocate();
                    i1 = ((api.h.AppsProvider$d) o1).c();
                    ((api.h.AppsProvider$e) o0).$init(i1, arg2);
                    arg2 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.m3.Bus$e) apps).a(arg2, o0);
                    return;
            }
        }
    }

    /** p(Landroid/content/pm/PackageInfo;)Z */
    public static int p(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int iA1 = 0;
        o8 = "android.permission.DOWNLOAD_WITHOUT_NOTIFICATION";
        o9 = "com.android.vending.CHECK_LICENSE";
        o0 = "android.permission.INTERNET";
        o1 = "android.permission.ACCESS_NETWORK_STATE";
        o2 = "android.permission.CHANGE_NETWORK_STATE";
        o3 = "android.permission.ACCESS_WIFI_STATE";
        o4 = "android.permission.CHANGE_WIFI_STATE";
        o5 = "android.permission.ACCESS_DOWNLOAD_MANAGER";
        o6 = "android.permission.ACCESS_DOWNLOAD_MANAGER_ADVANCED";
        o7 = "android.permission.SEND_DOWNLOAD_COMPLETED_INTENTS";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9};
        iA1 = ((api.h.AppsProvider) self).q(info, o0);
        return iA1;
    }

    /** q(Landroid/content/pm/PackageInfo;[Ljava/lang/String;)Z */
    public static int q(Object self, Object info, Object perms) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    info = ((api.android.content.pm.PackageInfo) info).requestedPermissions;
                    i0 = 0;
                    o0 = null;
                    if (info == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(info);
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) info)[i2];
                    i3 = api.f7.i.D(perms, o3);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** r(Lu1/d$b;)V */
    public static void r(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h.AppsProvider) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.h.AppsProvider$k.$allocate();
        ((api.h.AppsProvider$k) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Le4/b;)V */
    public static void s(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    i0 = (event instanceof api.z1.StorageKey ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.z1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    o0 = api.z1.StorageKey.LanguageCode;
                    if (event == o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.h.AppsProvider) self).k();
                    return;
            }
        }
    }

    /** t(Lu1/f$b;)V */
    public static void t(Object self, Object event) throws Throwable {
        ((api.h.AppsProvider) self).k();
        return;
    }

    /** u(Ljava/lang/String;)Landroid/content/Context; */
    public static Object u(Object self, Object language) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h.AppsProvider) self).localizedContextProvider;
        o1 = ((api.h.AppsProvider) self).context;
        language = ((api.h.LocalizedContextProvider) o0).a(o1, language);
        return language;
    }

    /** v()Lh/d$g; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider) self).appsBox;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.h.AppsProvider) self).localizedContextProvider;
                        o1 = ((api.h.LocalizedContextProvider) o1).c();
                        o2 = ((api.h.AppsProvider) self).cachedLanguage;
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.h.AppsProvider.j;
                        o3 = ((api.h.AppsProvider) self).cachedLanguage;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "The app language has changed from ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = " to ";
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o3 = ", reading the apps list anew";
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o2).info(o3);
                        ((api.h.AppsProvider) self).cachedLanguage = o1;
                        o1 = ((api.h.AppsProvider) self).appsBox;
                        ((api.j3.CacheBox) o1).g();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.h.AppsProvider) self).appsBox;
                        o1 = ((api.j3.CacheBox) o1).b();
                        o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$g.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** w(Z)Ljava/util/Map; */
    public static Object w(Object self, int withAdGuard) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider) self).appsBox;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.h.AppsProvider) self).v();
                        if (o1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.h.AppsProvider$g) o1).a();
                        if (o1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = api.f7.L.u(o1);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.h.AppsProvider) self).selfApp;
                        if (withAdGuard == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (o2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        withAdGuard = ((api.h.AppsProvider$d) o2).c();
                        oA1 = api.java.lang.Integer.valueOf(withAdGuard);
                        oA1 = ((api.java.util.Map) o1).get(oA1);
                        if (oA1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) oA1).$init();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        oA1 = bridge.Runtime.cast(oA1, api.java.util.Collection.class);
                        o3 = ((api.h.AppsProvider$d) o2).b();
                        oA1 = api.f7.q.I0(oA1, o3);
                        i2 = ((api.h.AppsProvider$d) o2).c();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        oA1 = api.e7.Tuples$t.a(o2, oA1);
                        o1 = api.f7.L.n(o1, oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 12:
                    try {
                        oA1 = api.f7.L.h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return oA1;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** x(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Ljava/lang/String; */
    public static Object x(Object self, Object info, Object pinnedContext) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.pm.ApplicationInfo) info).nonLocalizedLabel;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.h.AppsProvider) self).y(info, pinnedContext);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.content.pm.ApplicationInfo) info).packageName;
                    info = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, info);
                case 4:
                    return o0;
            }
        }
    }

    /** y(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Ljava/lang/String; */
    public static Object y(Object self, Object info, Object pinnedContext) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.pm.ApplicationInfo) info).labelRes;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        pinnedContext = ((api.h.AppsProvider) self).z(info, pinnedContext);
                        if (pinnedContext == null) { block = 6; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.android.content.pm.ApplicationInfo) info).labelRes;
                        info = ((api.android.content.res.Resources) pinnedContext).getText(iA1);
                        if (info == null) { block = 6; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        info = ((api.java.lang.Object) info).$toString();
                        if (info == null) { block = 6; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        info = api.N8.o.c1(info);
                        o1 = ((api.java.lang.Object) info).$toString();
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return o1;
            }
        }
    }

    /** z(Landroid/content/pm/ApplicationInfo;Landroid/content/Context;)Landroid/content/res/Resources; */
    public static Object z(Object self, Object info, Object pinnedContext) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.k3.AndroidVersion.a;
                        i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.h.AppsProvider) self).context;
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        pinnedContext = ((api.android.content.Context) pinnedContext).getResources();
                        pinnedContext = ((api.android.content.res.Resources) pinnedContext).getConfiguration();
                        info = api.h.c.a(o0, info, pinnedContext);
                        block = 5; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.h.AppsProvider) self).context;
                        info = ((api.android.content.pm.ApplicationInfo) info).packageName;
                        i1 = 0;
                        o1 = null;
                        info = ((api.android.content.Context) o0).createPackageContext(info, i1);
                        pinnedContext = ((api.android.content.Context) pinnedContext).getResources();
                        pinnedContext = ((api.android.content.res.Resources) pinnedContext).getConfiguration();
                        info = ((api.android.content.Context) info).createConfigurationContext(pinnedContext);
                        info = ((api.android.content.Context) info).getResources();
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    info = null;
                case 5:
                    return info;
            }
        }
    }
}
