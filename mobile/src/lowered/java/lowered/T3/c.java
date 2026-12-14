package lowered.T3;

/** T3.c */
public final class c {
    /** LT3/c; */
    public static Object a;
    /** Le7/g; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T3.c.$allocate();
        ((api.T3.c) o0).$init();
        api.T3.c.a = o0;
        o0 = api.T3.c$a.e;
        o0 = api.e7.h.b(o0);
        api.T3.c.b = o0;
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
                    arg1 = ((api.T3.c) arg1).f(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        i0 = 0;
                        o0 = null;
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getApplicationInfo(arg2, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.T3.c) self).d();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error getting application info for the ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg1).warn(arg2);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.f7.q.m();
                    o1 = ((api.T3.c) self).d();
                case 1:
                    try {
                        o2 = api.k3.a.a;
                        i2 = ((api.k3.a) o2).i();
                        i3 = 4224;
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        l2 = (long) i3;
                        o2 = api.f3.a.a(l2);
                        arg1 = api.T3.b.a(arg1, o2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getInstalledPackages(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.p.d(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    o0 = arg1;
                    block = 8; continue;
                case 7:
                    o2 = "The error occurred while getting list of installed application";
                    ((api.C3.n) o1).error(o2, arg1);
                case 8:
                    return o0;
            }
        }
    }

    /** c(Landroid/content/Context;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = 132;
                    o0 = ((api.android.content.pm.PackageManager) o0).getInstalledPackages(i1);
                    o1 = "getInstalledPackages(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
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
                    o5 = ((api.android.content.Context) arg1).getPackageName();
                    i4 = api.kotlin.jvm.internal.p.b(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    o4 = api.T3.c.a;
                    api.kotlin.jvm.internal.p.d(o3);
                    i3 = ((api.T3.c) o4).k(o3);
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
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.T3.c.b;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C3.n.class);
        return o0;
    }

    /** e(Landroid/content/Context;)Landroid/content/pm/PackageInfo; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o3 = ((api.android.content.Context) arg1).getPackageName();
        o0 = "getPackageName(...)";
        api.kotlin.jvm.internal.p.f(o3, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        arg1 = api.T3.c.g(o1, o2, o3, i4, i5, o6);
        return arg1;
    }

    /** f(Landroid/content/Context;Ljava/lang/String;I)Landroid/content/pm/PackageInfo; */
    public static Object f(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    oA3 = ((api.T3.c) self).d();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error getting package info for the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) oA3).warn(arg2, arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** h(Landroid/content/Context;I)Ljava/util/List; */
    public static Object h(Object self, Object arg1, int arg2) throws Throwable {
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
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackagesForUid(i1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 12; continue;
                case 9:
                    arg1 = caughtError;
                    o1 = ((api.T3.c) self).d();
                    i1 = ((api.C3.n) o1).c();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.T3.c) self).d();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot get package name by uid: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).warn(oA2, arg1);
                case 11:
                    arg1 = o0;
                case 12:
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o0 = api.f7.i.y0(arg1);
                case 14:
                    return o0;
            }
        }
    }

    /** i(Landroid/content/Context;I)Ljava/util/List; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    oA2 = ((api.T3.c) self).h(arg1, arg2);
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
                        o2 = ((api.android.content.Context) arg1).getPackageManager();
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
                    o2 = api.T3.c.a;
                    o2 = ((api.T3.c) o2).d();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Cannot find package info for the installed package: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o2).warn(o1);
                    block = 2; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** j(Landroid/content/Context;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getApplicationInfo(arg2, i0);
                        arg1 = ((api.android.content.pm.ApplicationInfo) arg1).packageName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.T3.c) self).d();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error getting application info for the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " package. Likely, it hasn\'t been installed";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).warn(arg2);
                case 5:
                    return i0;
            }
        }
    }

    /** k(Landroid/content/pm/PackageInfo;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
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
                    api.kotlin.jvm.internal.p.d(o7);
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
                    o0 = api.T3.c.a;
                    o0 = ((api.T3.c) o0).d();
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).packageName;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "A VPN app has been detected: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(arg1);
                case 15:
                    return i1;
            }
        }
    }
}
