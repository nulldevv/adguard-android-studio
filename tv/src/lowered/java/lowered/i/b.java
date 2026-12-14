package lowered.i;

/** i.b */
public final class b {
    /** Li/b$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** LV7/k; */
    public static Object j;
    /** LV7/k; */
    public static Object k;
    /** LB6/a; */
    public Object a;
    public String b;
    public String c;
    public long d;
    /** Landroid/content/pm/PackageManager; */
    public Object e;
    public String f;
    /** Ljava/lang/Object; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i.b$a) o0).$init(o1);
        api.i.b.h = o0;
        o0 = api.F2.q.a;
        o1 = api.i.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.i.b.i = o0;
        o0 = api.V7.k.$allocate();
        o1 = "[^A-Za-z0-9._-]";
        ((api.V7.k) o0).$init(o1);
        api.i.b.j = o0;
        o0 = api.V7.k.$allocate();
        o1 = "^[A-Za-z0-9._-]+(?:-[0-9a-f]{8})?$";
        ((api.V7.k) o0).$init(o1);
        api.i.b.k = o0;
        return;
    }

    /** <init>(LB6/a;Ljava/lang/String;Ljava/lang/String;JLandroid/content/pm/PackageManager;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "directoriesProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "apkFileName";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "appPackageName";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "packageManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i.b) self).a = arg1;
        ((api.i.b) self).b = arg2;
        ((api.i.b) self).c = arg3;
        ((api.i.b) self).d = arg4;
        ((api.i.b) self).e = arg5;
        arg1 = ".apk";
        arg1 = api.V7.o.u0(arg2, arg1);
        ((api.i.b) self).f = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.i.b) self).g = arg1;
        return;
    }

    /** a(Ljava/io/File;Ljava/lang/String;)Ljava/io/File; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "temp";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.i.b) self).g;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg2 = ((api.i.b) self).d(arg2);
                        i1 = 0;
                        o1 = null;
                        if (arg2 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg2 = o1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.io.File) arg2).exists();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.io.File) arg2).delete();
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = api.i.b.i;
                        arg2 = ((api.java.io.File) arg2).getName();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Cannot replace the stored APK ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) arg1).warn(arg2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.io.File) arg1).renameTo(arg2);
                        if (i2 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o2 = api.i.b.i;
                        arg1 = ((api.java.io.File) arg1).getName();
                        arg2 = ((api.java.io.File) arg2).getName();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Cannot rename ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = " to ";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        ((api.java.lang.StringBuilder) o3).append(arg2);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.n) o2).warn(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 2; continue;
                case 10:
                    bridge.Runtime.unlock(o0);
                    return arg2;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Ljava/io/File; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).t();
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.i.b$b.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.i.b$b) o0).a();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.i.b) self).s(arg1);
                    o1 = api.java.io.File.$allocate();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.i.b) self).f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 5; continue;
                case 4:
                    o2 = ((api.i.b) self).f;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "-";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 5:
                    ((api.java.io.File) o1).$init(o0, arg1);
                    return o1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/io/File; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ".apk";
        arg1 = ((api.i.b) self).c(arg1, o0);
        return arg1;
    }

    /** e(Ljava/lang/String;)Ljava/io/File; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).g;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.b) self).s(arg1);
                        i2 = 0;
                        o2 = null;
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.i.b) self).t();
                        o3 = ((api.java.util.List) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.i.b$b.class);
                        o5 = api.java.io.File.$allocate();
                        o4 = ((api.i.b$b) o4).a();
                        o6 = ((api.i.b) self).f;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = "-";
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        ((api.java.lang.StringBuilder) o7).append(o1);
                        o6 = ".apk";
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.java.io.File) o5).$init(o4, o6);
                        i4 = ((api.java.io.File) o5).isFile();
                        if (i4 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.i.b) self).l(o5);
                        api.kotlin.jvm.internal.p.c(arg1);
                        i4 = ((api.i.b) self).i(o4, arg1);
                        if (i4 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        o2 = o5;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o4 = api.i.b.i;
                        o6 = ((api.java.io.File) o5).getName();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Stored APK ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = " does not match the announced version, deleting it";
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.F2.n) o4).info(o6);
                        ((api.java.io.File) o5).delete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 4; continue;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = "SHA-256";
        o0 = api.java.security.MessageDigest.getInstance(o0);
        o1 = api.V7.d.b;
        arg1 = ((api.java.lang.String) arg1).getBytes(o1);
        o1 = "getBytes(...)";
        api.kotlin.jvm.internal.p.e(arg1, o1);
        arg1 = ((api.java.security.MessageDigest) o0).digest(arg1);
        api.kotlin.jvm.internal.p.c(arg1);
        i0 = 4;
        o1 = api.n6.i.l0(arg1, i0);
        o7 = api.i.b$c.e;
        i8 = 30;
        i9 = 0;
        o9 = null;
        o2 = "";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        arg1 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return arg1;
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = ".apk";
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.w(arg1, o2, i3, i0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.i.b) self).r(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i3 = 1;
                case 3:
                    return i3;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = ".apk.part";
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.w(arg1, o2, i3, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i.b) self).f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.i.b) self).r(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i3 = 1;
                case 4:
                    return i3;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i1 = api.V7.o.y(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    i1 = api.kotlin.jvm.internal.p.a(arg2, arg1);
                    i2 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o3 = ".";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i1 = api.V7.o.K(arg2, o1, i0, i4, o5);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = api.V7.o.s0(arg2, arg1);
                    iA2 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA2 = 46;
                    iA1 = api.V7.o.O(arg1, iA2, i0, i4, o5);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
            }
        }
    }

    /** j(Ljava/io/File;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i0 = api.V7.o.y(arg2);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = ((api.i.b) self).l(arg1);
                    iA1 = ((api.i.b) self).i(arg1, arg2);
                    return iA1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** k(Ljava/io/File;)Landroid/content/pm/PackageInfo; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.i.b) self).e;
                        o1 = ((api.java.io.File) arg1).getAbsolutePath();
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.pm.PackageManager) o0).getPackageArchiveInfo(o1, i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.i.b.i;
                    arg1 = ((api.java.io.File) arg1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot read the APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).warn(arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** l(Ljava/io/File;)Ljava/lang/String; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.i.b) self).k(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.android.content.pm.PackageInfo) arg1).packageName;
                    o2 = ((api.i.b) self).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.content.pm.PackageInfo) arg1).versionName;
                case 6:
                    return o0;
            }
        }
    }

    /** m(Ljava/io/File;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.java.io.File) arg1).lastModified();
                    l0 = l0 - l2;
                    l2 = 3600000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.i.b.i;
                    o1 = ((api.java.io.File) arg1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting the abandoned download ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    ((api.java.io.File) arg1).delete();
                case 2:
                    return;
            }
        }
    }

    /** n(Ljava/io/File;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).k(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.content.pm.PackageInfo) o0).packageName;
                    o2 = ((api.i.b) self).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.content.pm.PackageInfo) o0).versionCode;
                    l0 = (long) i0;
                    l2 = ((api.i.b) self).d;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    o0 = api.i.b.i;
                    o1 = ((api.java.io.File) arg1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting the stale APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    ((api.java.io.File) arg1).delete();
                case 4:
                    return;
            }
        }
    }

    /** o(Ljava/io/File;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "keep";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.i.b) self).g;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.b) self).t();
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.i.b$b.class);
                        o2 = ((api.i.b$b) o2).a();
                        o2 = ((api.java.io.File) o2).listFiles();
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.p.c(o2);
                        i3 = java.lang.reflect.Array.getLength(o2);
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        if (i4 >= i3) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o5 = ((Object[]) o2)[i4];
                        i6 = ((api.java.io.File) o5).isFile();
                        if (i6 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.java.io.File) o5).getAbsolutePath();
                        o7 = ((api.java.io.File) arg1).getAbsolutePath();
                        i6 = api.kotlin.jvm.internal.p.a(o6, o7);
                        if (i6 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o6 = ((api.java.io.File) o5).getName();
                        o7 = "getName(...)";
                        api.kotlin.jvm.internal.p.e(o6, o7);
                        i6 = ((api.i.b) self).g(o6);
                        if (i6 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o6 = api.i.b.i;
                        o7 = ((api.java.io.File) o5).getName();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Deleting the APK of another version: ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o7 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.F2.n) o6).info(o7);
                        ((api.java.io.File) o5).delete();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        i4 = i4 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).g;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.b) self).t();
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.i.b$b.class);
                        o3 = ((api.i.b$b) o2).a();
                        o3 = ((api.java.io.File) o3).listFiles();
                        if (o3 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.p.c(o3);
                        i4 = java.lang.reflect.Array.getLength(o3);
                        i5 = 0;
                        o5 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        if (i5 >= i4) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o6 = ((Object[]) o3)[i5];
                        i7 = ((api.java.io.File) o6).isFile();
                        if (i7 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o7 = ((api.java.io.File) o6).getName();
                        o8 = "getName(...)";
                        api.kotlin.jvm.internal.p.e(o7, o8);
                        i7 = ((api.i.b) self).g(o7);
                        if (i7 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        api.kotlin.jvm.internal.p.c(o6);
                        ((api.i.b) self).n(o6);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o7 = ((api.java.io.File) o6).getName();
                        o8 = "getName(...)";
                        api.kotlin.jvm.internal.p.e(o7, o8);
                        i7 = ((api.i.b) self).h(o7);
                        if (i7 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        api.kotlin.jvm.internal.p.c(o6);
                        ((api.i.b) self).m(o6);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o7 = ((api.java.io.File) o6).getName();
                        o8 = ((api.i.b) self).b;
                        i7 = api.kotlin.jvm.internal.p.a(o7, o8);
                        if (i7 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        i7 = ((api.i.b$b) o2).b();
                        if (i7 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.File) o6).delete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        i5 = i5 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    bridge.Runtime.unlock(o0);
                    return;
                case 18:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** q(Ljava/lang/String;)Ljava/io/File; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ".apk.part";
        arg1 = ((api.i.b) self).c(arg1, o0);
        return arg1;
    }

    /** r(Ljava/lang/String;)Ljava/lang/String; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ".apk.part";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = api.V7.o.w(arg1, o0, i1, i2, o3);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.V7.o.u0(arg1, o0);
                    block = 4; continue;
                case 2:
                    o0 = ".apk";
                    i4 = api.V7.o.w(arg1, o0, i1, i2, o3);
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    arg1 = api.V7.o.u0(arg1, o0);
                case 4:
                    o0 = ((api.i.b) self).f;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "-";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    i1 = api.V7.o.K(arg1, o4, i1, i2, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    o1 = ((api.i.b) self).f;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg1 = api.V7.o.s0(arg1, o0);
                    o0 = api.i.b.k;
                    i0 = ((api.V7.k) o0).e(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o3 = arg1;
                case 8:
                    return o3;
            }
        }
    }

    /** s(Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i1 = api.V7.o.y(arg1);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o1 = api.i.b.j;
                    o2 = "_";
                    o1 = ((api.V7.k) o1).f(arg1, o2);
                    i2 = 32;
                    o1 = api.V7.o.l1(o1, i2);
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    i0 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    arg1 = ((api.i.b) self).f(arg1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 11:
                    return o0;
            }
        }
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.b) self).f;
                    i0 = api.V7.o.y(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o0 = ((api.i.b) self).a;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Iterable.class);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.i.b$b.class);
                    o4 = ((api.i.b$b) o3).a();
                    i4 = ((api.java.io.File) o4).isDirectory();
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.i.b$b) o3).a();
                    i4 = ((api.java.io.File) o4).mkdirs();
                    if (i4 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.i.b$b) o3).a();
                    i3 = ((api.java.io.File) o3).canWrite();
                    if (i3 == 0) { block = 3; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }
}
