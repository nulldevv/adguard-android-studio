package lowered.t4;

/** Android.kt (t4.a) */
public final class Android {
    /** Lt4/a; */
    public static Object a;
    /** LF2/n; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.t4.Android.$allocate();
        ((api.t4.Android) o0).$init();
        api.t4.Android.a = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t4.Android.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t4.Android.LOG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Landroid/content/Context;)Ljava/lang/String; */
    public static Object b(Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.W2.PackageManagerWrapper.a;
                        context = ((api.W2.PackageManagerWrapper) o1).e(context);
                        if (context == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.content.pm.PackageInfo) context).applicationInfo;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        context = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o1 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        context = api.t4.Android.LOG;
                        o1 = "Application info doesn\'t exist, can\'t count the APK size";
                        ((api.F2.Logger) context).info(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        context = ((api.android.content.pm.PackageInfo) context).applicationInfo;
                        if (context == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        context = ((api.android.content.pm.ApplicationInfo) context).publicSourceDir;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        context = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        if (context != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        context = api.t4.Android.LOG;
                        o1 = "Public source directory doesn\'t exist, can\'t count the APK size";
                        ((api.F2.Logger) context).info(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(context);
                        l1 = ((api.java.io.File) o1).length();
                        context = api.t4.Android.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "The APK size is ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o4 = " bytes";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) context).debug(o3);
                        iA0 = 1024;
                        l3 = (long) iA0;
                        l1 = l1 / l3;
                        l1 = Double.doubleToRawLongBits((double) l1);
                        l3 = 4652218415073722368L;
                        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                        context = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l1));
                        o1 = api.java.math.RoundingMode.HALF_UP;
                        i2 = 2;
                        context = ((api.java.math.BigDecimal) context).setScale(i2, o1);
                        context = ((api.java.math.BigDecimal) context).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    return context;
                case 14:
                    o1 = api.t4.Android.LOG;
                    o2 = "Error occurred while counting the APK size";
                    ((api.F2.Logger) o1).error(o2, context);
                    return o0;
            }
        }
    }

    /** a(Landroid/content/pm/ApplicationInfo;)Ljava/util/List; */
    public static Object a(Object self, Object applicationInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = applicationInfo;
                    o1 = "applicationInfo";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.n6.q.m();
                    o2 = api.t4.Android.LOG;
                case 1:
                    try {
                        o0 = ((api.android.content.pm.ApplicationInfo) o0).sourceDir;
                        o3 = api.java.util.jar.JarFile.$allocate();
                        ((api.java.util.jar.JarFile) o3).$init(o0);
                        o0 = ((api.java.util.jar.JarFile) o3).entries();
                        o4 = "entries(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                        o0 = api.java.util.Collections.list(o0);
                        o4 = "list(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                        o4 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o4).$init();
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i5 = ((api.java.util.Iterator) o0).hasNext();
                        i6 = 0;
                        o6 = null;
                        if (i5 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o5 = ((api.java.util.Iterator) o0).next();
                        o7 = o5;
                        o7 = bridge.Runtime.cast(o7, api.java.util.jar.JarEntry.class);
                        o7 = ((api.java.util.zip.ZipEntry) o7).getName();
                        o8 = "getName(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                        o8 = "dex";
                        i9 = 2;
                        i10 = 0;
                        o10 = null;
                        i6 = api.V7.o.w(o7, o8, i6, i9, o10);
                        if (i6 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.Collection) o4).add(o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        i5 = 10;
                        i5 = api.n6.q.x(o4, i5);
                        ((api.java.util.ArrayList) o0).$init(i5);
                        o4 = ((api.java.lang.Iterable) o4).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i5 = ((api.java.util.Iterator) o4).hasNext();
                        if (i5 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.java.util.Iterator) o4).next();
                        o5 = bridge.Runtime.cast(o5, api.java.util.jar.JarEntry.class);
                        o7 = "MD5";
                        o7 = api.java.security.MessageDigest.getInstance(o7);
                        o5 = ((api.java.util.jar.JarFile) o3).getInputStream(o5);
                        i8 = 8192;
                        o8 = new byte[i8];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        i9 = ((api.java.io.InputStream) o5).available();
                        if (i9 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i9 = ((api.java.io.InputStream) o5).read(o8);
                        ((api.java.security.MessageDigest) o7).update(o8, i6, i9);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o10 = ((api.java.security.MessageDigest) o7).digest();
                        o7 = "digest(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o10, o7);
                        o11 = "";
                        o16 = api.t4.Android$a.e;
                        i17 = 30;
                        i18 = 0;
                        o18 = null;
                        i12 = 0;
                        o12 = null;
                        i13 = 0;
                        o13 = null;
                        i14 = 0;
                        o14 = null;
                        i15 = 0;
                        o15 = null;
                        o7 = api.n6.i.a0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                        api.kotlin.jvm.internal.Intrinsics.c(o5);
                        api.A2.CloseableExtensions.a(o5);
                        ((api.java.util.Collection) o0).add(o7);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        api.A2.CloseableExtensions.a(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    o1 = o0;
                    block = 15; continue;
                case 14:
                    o3 = "The error occurred while magic numbers generating the Lost serial";
                    ((api.F2.Logger) o2).error(o3, o0);
                case 15:
                    return o1;
            }
        }
    }

    /** c(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void c(Object self, Object context, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "application/vnd.android.package-archive";
        ((api.android.content.Intent) o0).setDataAndType(uri, o1);
        iA2 = 1;
        ((api.android.content.Intent) o0).addFlags(iA2);
        ((api.android.content.Context) context).startActivity(o0);
        return;
    }
}
