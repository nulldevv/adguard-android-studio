package lowered.x5;

/** x5.a */
public final class a {
    /** Lx5/a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.x5.a.$allocate();
        ((api.x5.a) o0).$init();
        api.x5.a.a = o0;
        o0 = api.C3.q.a;
        o1 = api.x5.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.x5.a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Landroid/content/Context;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.T3.c.a;
                        arg1 = ((api.T3.c) o1).e(arg1);
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.content.pm.PackageInfo) arg1).applicationInfo;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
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
                        arg1 = api.x5.a.b;
                        o1 = "Application info doesn\'t exist, can\'t count the APK size";
                        ((api.C3.n) arg1).info(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.android.content.pm.PackageInfo) arg1).applicationInfo;
                        if (arg1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.android.content.pm.ApplicationInfo) arg1).publicSourceDir;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        arg1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        if (arg1 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        arg1 = api.x5.a.b;
                        o1 = "Public source directory doesn\'t exist, can\'t count the APK size";
                        ((api.C3.n) arg1).info(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(arg1);
                        l1 = ((api.java.io.File) o1).length();
                        arg1 = api.x5.a.b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "The APK size is ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o4 = " bytes";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.n) arg1).debug(o3);
                        iA0 = 1024;
                        l3 = (long) iA0;
                        l1 = l1 / l3;
                        l1 = Double.doubleToRawLongBits((double) l1);
                        l3 = 4652218415073722368L;
                        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                        arg1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l1));
                        o1 = api.java.math.RoundingMode.HALF_UP;
                        i2 = 2;
                        arg1 = ((api.java.math.BigDecimal) arg1).setScale(i2, o1);
                        arg1 = ((api.java.math.BigDecimal) arg1).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    return arg1;
                case 14:
                    o1 = api.x5.a.b;
                    o2 = "Error occurred while counting the APK size";
                    ((api.C3.n) o1).error(o2, arg1);
                    return o0;
            }
        }
    }

    /** a(Landroid/content/pm/ApplicationInfo;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "applicationInfo";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = api.f7.q.m();
                    o2 = api.x5.a.b;
                case 1:
                    try {
                        o0 = ((api.android.content.pm.ApplicationInfo) o0).sourceDir;
                        o3 = api.java.util.jar.JarFile.$allocate();
                        ((api.java.util.jar.JarFile) o3).$init(o0);
                        o0 = ((api.java.util.jar.JarFile) o3).entries();
                        o4 = "entries(...)";
                        api.kotlin.jvm.internal.p.f(o0, o4);
                        o0 = api.java.util.Collections.list(o0);
                        o4 = "list(...)";
                        api.kotlin.jvm.internal.p.f(o0, o4);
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
                        api.kotlin.jvm.internal.p.f(o7, o8);
                        o8 = "dex";
                        i9 = 2;
                        i10 = 0;
                        o10 = null;
                        i6 = api.N8.o.w(o7, o8, i6, i9, o10);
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
                        i5 = api.f7.q.x(o4, i5);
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
                        api.kotlin.jvm.internal.p.f(o10, o7);
                        o11 = "";
                        o16 = api.x5.a$a.e;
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
                        o7 = api.f7.i.c0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                        api.kotlin.jvm.internal.p.d(o5);
                        api.x3.f.a(o5);
                        ((api.java.util.Collection) o0).add(o7);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        api.x3.f.a(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    o1 = o0;
                    block = 15; continue;
                case 14:
                    o3 = "The error occurred while magic numbers generating the Lost serial";
                    ((api.C3.n) o2).error(o3, o0);
                case 15:
                    return o1;
            }
        }
    }

    /** c(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        ((api.android.content.Intent) o0).$init(o1);
        o1 = "application/vnd.android.package-archive";
        ((api.android.content.Intent) o0).setDataAndType(arg2, o1);
        iA2 = 1;
        ((api.android.content.Intent) o0).addFlags(iA2);
        ((api.android.content.Context) arg1).startActivity(o0);
        return;
    }
}
