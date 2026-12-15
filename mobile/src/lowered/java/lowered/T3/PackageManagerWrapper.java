package lowered.T3;

/** PackageManagerWrapper.kt (T3.c) */
public final class PackageManagerWrapper {
    /** LT3/c; */
    public static Object a;
    /** Le7/g; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T3.PackageManagerWrapper.$allocate();
        ((api.T3.PackageManagerWrapper) o0).$init();
        api.T3.PackageManagerWrapper.a = o0;
        o0 = api.T3.PackageManagerWrapper$a.e;
        o0 = api.e7.h.b(o0);
        api.T3.PackageManagerWrapper.LOG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** g(LT3/c;Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;)Landroid/content/pm/PackageInfo; */
    public static Object g(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = ((api.T3.PackageManagerWrapper) arg1).f(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo; */
    public static Object a(Object self, Object context, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                case 1:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        i0 = 0;
                        o0 = null;
                        context = ((api.android.content.pm.PackageManager) context).getApplicationInfo(packageName, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = ((api.T3.PackageManagerWrapper) self).getLOG();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error getting application info for the ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(packageName);
                    packageName = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o0).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) context).warn(packageName);
                    iA1 = 0;
                    context = null;
                case 4:
                    return context;
            }
        }
    }

    /** b(Landroid/content/Context;)Ljava/util/List; */
    public static Object b(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = api.f7.q.m();
                    o1 = ((api.T3.PackageManagerWrapper) self).getLOG();
                case 1:
                    try {
                        o2 = api.k3.AndroidVersion.a;
                        i2 = ((api.k3.AndroidVersion) o2).isAndroidTOrNewer();
                        i3 = 4224;
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        l2 = (long) i3;
                        o2 = api.f3.a.a(l2);
                        context = api.T3.b.a(context, o2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        context = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        context = ((api.android.content.pm.PackageManager) context).getInstalledPackages(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(context);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o0 = context;
                    block = 8; continue;
                case 7:
                    o2 = "The error occurred while getting list of installed application";
                    ((api.C3.Logger) o1).error(o2, context);
                case 8:
                    return o0;
            }
        }
    }

    /** c(Landroid/content/Context;)Ljava/util/List; */
    public static Object c(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = ((api.android.content.Context) context).getPackageManager();
                    i1 = 132;
                    o0 = ((api.android.content.pm.PackageManager) o0).getInstalledPackages(i1);
                    o1 = "getInstalledPackages(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.PackageInfo.class);
                    o4 = ((api.android.content.pm.PackageInfo) o3).packageName;
                    o5 = ((api.android.content.Context) context).getPackageName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    o4 = api.T3.PackageManagerWrapper.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i3 = ((api.T3.PackageManagerWrapper) o4).isVpnApp(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** d()LC3/n; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.T3.PackageManagerWrapper.LOG;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C3.Logger.class);
        return o0;
    }

    /** e(Landroid/content/Context;)Landroid/content/pm/PackageInfo; */
    public static Object e(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o3 = ((api.android.content.Context) context).getPackageName();
        o0 = "getPackageName(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = context;
        context = api.T3.PackageManagerWrapper.g(o1, o2, o3, i4, i5, o6);
        return context;
    }

    /** f(Landroid/content/Context;Ljava/lang/String;I)Landroid/content/pm/PackageInfo; */
    public static Object f(Object self, Object context, Object packageName, int flags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        if (context == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.android.content.pm.PackageManager) context).getPackageInfo(packageName, flags);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    context = caughtError;
                    oA3 = ((api.T3.PackageManagerWrapper) self).getLOG();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error getting package info for the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) oA3).warn(packageName, context);
                case 5:
                    return o0;
            }
        }
    }

    /** h(Landroid/content/Context;I)Ljava/util/List; */
    public static Object h(Object self, Object context, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Process.myUserHandle();
                    i0 = ((api.android.os.UserHandle) o0).$hashCode();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 0x186a0;
                    i1 = i1 * i0;
                    if (arg2 >= i1) { block = 5; continue; }
                case 2:
                    i2 = 10000;
                    if (arg2 >= i2) { block = 4; continue; }
                case 3:
                    i1 = i1 + arg2;
                    block = 6; continue;
                case 4:
                    i0 = i0 * i2;
                    i1 = i0 + arg2;
                    block = 6; continue;
                case 5:
                    i1 = arg2;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        context = ((api.android.content.pm.PackageManager) context).getPackagesForUid(i1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 12; continue;
                case 9:
                    context = caughtError;
                    o1 = ((api.T3.PackageManagerWrapper) self).getLOG();
                    i1 = ((api.C3.Logger) o1).isDebugEnabled();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.T3.PackageManagerWrapper) self).getLOG();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot get package name by uid: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).warn(oA2, context);
                case 11:
                    context = o0;
                case 12:
                    if (context == null) { block = 14; continue; }
                case 13:
                    o0 = api.f7.i.y0(context);
                case 14:
                    return o0;
            }
        }
    }

    /** i(Landroid/content/Context;I)Ljava/util/List; */
    public static Object i(Object self, Object context, int uid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    oA2 = ((api.T3.PackageManagerWrapper) self).h(context, uid);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    if (oA2 == null) { block = 7; continue; }
                case 1:
                    oA2 = ((api.java.util.List) oA2).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) oA2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                case 4:
                    try {
                        o2 = ((api.android.content.Context) context).getPackageManager();
                        i3 = 4224;
                        o2 = ((api.android.content.pm.PackageManager) o2).getPackageInfo(o1, i3);
                        ((api.java.util.ArrayList) o0).add(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    o2 = api.T3.PackageManagerWrapper.a;
                    o2 = ((api.T3.PackageManagerWrapper) o2).getLOG();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Cannot find package info for the installed package: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).warn(o1);
                    block = 2; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** j(Landroid/content/Context;Ljava/lang/String;)Z */
    public static int j(Object self, Object context, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        context = ((api.android.content.pm.PackageManager) context).getApplicationInfo(packageName, i0);
                        context = ((api.android.content.pm.ApplicationInfo) context).packageName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    if (context == null) { block = 5; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    context = ((api.T3.PackageManagerWrapper) self).getLOG();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error getting application info for the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) context).warn(packageName);
                case 5:
                    return i0;
            }
        }
    }

    /** k(Landroid/content/pm/PackageInfo;)Z */
    public static int isVpnApp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.pm.PackageInfo) arg1).applicationInfo;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).enabled;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.android.content.pm.PackageInfo) arg1).services;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 == null) { block = 11; continue; }
                case 5:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i5 = i1;
                case 6:
                    if (i5 >= i4) { block = 11; continue; }
                case 7:
                    o6 = ((Object[]) o0)[i5];
                    o7 = ((api.android.content.pm.ServiceInfo) o6).permission;
                    if (o7 == null) { block = 10; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.d(o7);
                    o8 = "android.permission.BIND_VPN_SERVICE";
                    i7 = api.N8.o.N(o7, o8, i3);
                    if (i7 != i3) { block = 10; continue; }
                case 9:
                    o2 = o6;
                    block = 11; continue;
                case 10:
                    i5 = i5 + 1;
                    block = 6; continue;
                case 11:
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    i1 = i3;
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.T3.PackageManagerWrapper.a;
                    o0 = ((api.T3.PackageManagerWrapper) o0).getLOG();
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).packageName;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "A VPN app has been detected: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(arg1);
                case 15:
                    return i1;
            }
        }
    }
}
