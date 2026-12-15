package lowered.i;

/** ApkStorage.kt (i.b) */
public final class ApkStorage {
    /** Li/b$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** LV7/k; */
    public static Object j;
    /** LV7/k; */
    public static Object k;
    /** LB6/a; */
    public Object directoriesProvider;
    public String apkFileName;
    public String appPackageName;
    public long installedVersionCode;
    /** Landroid/content/pm/PackageManager; */
    public Object packageManager;
    public String stem;
    /** Ljava/lang/Object; */
    public Object lock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i.ApkStorage$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i.ApkStorage$a) o0).$init(o1);
        api.i.ApkStorage.h = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.i.ApkStorage.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.i.ApkStorage.i = o0;
        o0 = api.V7.Regex$k.$allocate();
        o1 = "[^A-Za-z0-9._-]";
        ((api.V7.Regex$k) o0).$init(o1);
        api.i.ApkStorage.j = o0;
        o0 = api.V7.Regex$k.$allocate();
        o1 = "^[A-Za-z0-9._-]+(?:-[0-9a-f]{8})?$";
        ((api.V7.Regex$k) o0).$init(o1);
        api.i.ApkStorage.k = o0;
        return;
    }

    /** <init>(LB6/a;Ljava/lang/String;Ljava/lang/String;JLandroid/content/pm/PackageManager;)V */
    public static void initialize(Object self, Object directoriesProvider, Object apkFileName, Object appPackageName, long installedVersionCode, Object packageManager) throws Throwable {
        Object o0 = null;
        o0 = "directoriesProvider";
        api.kotlin.jvm.internal.Intrinsics.f(directoriesProvider, o0);
        o0 = "apkFileName";
        api.kotlin.jvm.internal.Intrinsics.f(apkFileName, o0);
        o0 = "appPackageName";
        api.kotlin.jvm.internal.Intrinsics.f(appPackageName, o0);
        o0 = "packageManager";
        api.kotlin.jvm.internal.Intrinsics.f(packageManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i.ApkStorage) self).directoriesProvider = directoriesProvider;
        ((api.i.ApkStorage) self).apkFileName = apkFileName;
        ((api.i.ApkStorage) self).appPackageName = appPackageName;
        ((api.i.ApkStorage) self).installedVersionCode = installedVersionCode;
        ((api.i.ApkStorage) self).packageManager = packageManager;
        directoriesProvider = ".apk";
        directoriesProvider = api.V7.o.u0(apkFileName, directoriesProvider);
        ((api.i.ApkStorage) self).stem = directoriesProvider;
        directoriesProvider = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) directoriesProvider).$init();
        ((api.i.ApkStorage) self).lock = directoriesProvider;
        return;
    }

    /** a(Ljava/io/File;Ljava/lang/String;)Ljava/io/File; */
    public static Object a(Object self, Object arg1, Object version) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "temp";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.i.ApkStorage) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        version = ((api.i.ApkStorage) self).d(version);
                        i1 = 0;
                        o1 = null;
                        if (version != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        version = o1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.io.File) version).exists();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.io.File) version).delete();
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = api.i.ApkStorage.i;
                        version = ((api.java.io.File) version).getName();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Cannot replace the stored APK ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(version);
                        version = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) arg1).warn(version);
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
                        i2 = ((api.java.io.File) arg1).renameTo(version);
                        if (i2 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o2 = api.i.ApkStorage.i;
                        arg1 = ((api.java.io.File) arg1).getName();
                        version = ((api.java.io.File) version).getName();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Cannot rename ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = " to ";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        ((api.java.lang.StringBuilder) o3).append(version);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) o2).warn(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 2; continue;
                case 10:
                    bridge.Runtime.unlock(o0);
                    return version;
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
                    o0 = ((api.i.ApkStorage) self).t();
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.i.ApkStorage$b.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.i.ApkStorage$b) o0).a();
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
    public static Object c(Object self, Object version, Object suffix) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApkStorage) self).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    version = null;
                    return version;
                case 2:
                    version = ((api.i.ApkStorage) self).s(version);
                    o1 = api.java.io.File.$allocate();
                    if (version != null) { block = 4; continue; }
                case 3:
                    version = ((api.i.ApkStorage) self).stem;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(version);
                    ((api.java.lang.StringBuilder) o2).append(suffix);
                    version = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 5; continue;
                case 4:
                    o2 = ((api.i.ApkStorage) self).stem;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "-";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(version);
                    ((api.java.lang.StringBuilder) o3).append(suffix);
                    version = ((api.java.lang.StringBuilder) o3).$toString();
                case 5:
                    ((api.java.io.File) o1).$init(o0, version);
                    return o1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/io/File; */
    public static Object d(Object self, Object version) throws Throwable {
        Object o0 = null;
        o0 = ".apk";
        version = ((api.i.ApkStorage) self).c(version, o0);
        return version;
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
                    o0 = ((api.i.ApkStorage) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.ApkStorage) self).s(arg1);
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
                        o3 = ((api.i.ApkStorage) self).t();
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
                        o4 = bridge.Runtime.cast(o4, api.i.ApkStorage$b.class);
                        o5 = api.java.io.File.$allocate();
                        o4 = ((api.i.ApkStorage$b) o4).a();
                        o6 = ((api.i.ApkStorage) self).stem;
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
                        o4 = ((api.i.ApkStorage) self).l(o5);
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                        i4 = ((api.i.ApkStorage) self).i(o4, arg1);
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
                        o4 = api.i.ApkStorage.i;
                        o6 = ((api.java.io.File) o5).getName();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Stored APK ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = " does not match the announced version, deleting it";
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.F2.Logger) o4).info(o6);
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
    public static Object f(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = "SHA-256";
        o0 = api.java.security.MessageDigest.getInstance(o0);
        o1 = api.V7.Charsets.b;
        value = ((api.java.lang.String) value).getBytes(o1);
        o1 = "getBytes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(value, o1);
        value = ((api.java.security.MessageDigest) o0).digest(value);
        api.kotlin.jvm.internal.Intrinsics.c(value);
        i0 = 4;
        o1 = api.n6.i.l0(value, i0);
        o7 = api.i.ApkStorage$c.e;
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
        value = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return value;
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object self, Object name) throws Throwable {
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
                    i0 = api.V7.o.w(name, o2, i3, i0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    name = ((api.i.ApkStorage) self).r(name);
                    if (name == null) { block = 3; continue; }
                case 2:
                    i3 = 1;
                case 3:
                    return i3;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object name) throws Throwable {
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
                    i0 = api.V7.o.w(name, o2, i3, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.i.ApkStorage) self).stem;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(name, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    name = ((api.i.ApkStorage) self).r(name);
                    if (name == null) { block = 4; continue; }
                case 3:
                    i3 = 1;
                case 4:
                    return i3;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int i(Object self, Object apkVersionName, Object announcedVersion) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (apkVersionName == null) { block = 10; continue; }
                case 1:
                    i1 = api.V7.o.y(apkVersionName);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(announcedVersion, apkVersionName);
                    i2 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(apkVersionName);
                    o3 = ".";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i1 = api.V7.o.K(announcedVersion, o1, i0, i4, o5);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(apkVersionName);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    apkVersionName = ((api.java.lang.StringBuilder) o1).$toString();
                    apkVersionName = api.V7.o.s0(announcedVersion, apkVersionName);
                    iA2 = ((api.java.lang.CharSequence) apkVersionName).length();
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA2 = 46;
                    iA1 = api.V7.o.O(apkVersionName, iA2, i0, i4, o5);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
            }
        }
    }

    /** j(Ljava/io/File;Ljava/lang/String;)Z */
    public static int j(Object self, Object file, Object version) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    api.kotlin.jvm.internal.Intrinsics.f(file, o0);
                    if (version == null) { block = 7; continue; }
                case 1:
                    i0 = api.V7.o.y(version);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    version = null;
                case 4:
                    if (version != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    file = ((api.i.ApkStorage) self).l(file);
                    iA1 = ((api.i.ApkStorage) self).i(file, version);
                    return iA1;
                case 7:
                    iA1 = 0;
                    file = null;
                    return iA1;
            }
        }
    }

    /** k(Ljava/io/File;)Landroid/content/pm/PackageInfo; */
    public static Object k(Object self, Object file) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.i.ApkStorage) self).packageManager;
                        o1 = ((api.java.io.File) file).getAbsolutePath();
                        i2 = 0;
                        o2 = null;
                        file = ((api.android.content.pm.PackageManager) o0).getPackageArchiveInfo(o1, i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.i.ApkStorage.i;
                    file = ((api.java.io.File) file).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot read the APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(file);
                    file = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(file, o0);
                    iA1 = 0;
                    file = null;
                case 3:
                    return file;
            }
        }
    }

    /** l(Ljava/io/File;)Ljava/lang/String; */
    public static Object l(Object self, Object file) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    file = ((api.i.ApkStorage) self).k(file);
                    i0 = 0;
                    o0 = null;
                    if (file == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.android.content.pm.PackageInfo) file).packageName;
                    o2 = ((api.i.ApkStorage) self).appPackageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    file = o0;
                case 4:
                    if (file == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.content.pm.PackageInfo) file).versionName;
                case 6:
                    return o0;
            }
        }
    }

    /** m(Ljava/io/File;)V */
    public static void m(Object self, Object file) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.java.io.File) file).lastModified();
                    l0 = l0 - l2;
                    l2 = 3600000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.i.ApkStorage.i;
                    o1 = ((api.java.io.File) file).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting the abandoned download ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    ((api.java.io.File) file).delete();
                case 2:
                    return;
            }
        }
    }

    /** n(Ljava/io/File;)V */
    public static void n(Object self, Object file) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApkStorage) self).k(file);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.content.pm.PackageInfo) o0).packageName;
                    o2 = ((api.i.ApkStorage) self).appPackageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.content.pm.PackageInfo) o0).versionCode;
                    l0 = (long) i0;
                    l2 = ((api.i.ApkStorage) self).installedVersionCode;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    o0 = api.i.ApkStorage.i;
                    o1 = ((api.java.io.File) file).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleting the stale APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    ((api.java.io.File) file).delete();
                case 4:
                    return;
            }
        }
    }

    /** o(Ljava/io/File;)V */
    public static void o(Object self, Object keep) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "keep";
                    api.kotlin.jvm.internal.Intrinsics.f(keep, o0);
                    o0 = ((api.i.ApkStorage) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.ApkStorage) self).t();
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
                        o2 = bridge.Runtime.cast(o2, api.i.ApkStorage$b.class);
                        o2 = ((api.i.ApkStorage$b) o2).a();
                        o2 = ((api.java.io.File) o2).listFiles();
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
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
                        o7 = ((api.java.io.File) keep).getAbsolutePath();
                        i6 = api.kotlin.jvm.internal.Intrinsics.a(o6, o7);
                        if (i6 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o6 = ((api.java.io.File) o5).getName();
                        o7 = "getName(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                        i6 = ((api.i.ApkStorage) self).g(o6);
                        if (i6 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o6 = api.i.ApkStorage.i;
                        o7 = ((api.java.io.File) o5).getName();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Deleting the APK of another version: ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o7 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.F2.Logger) o6).info(o7);
                        ((api.java.io.File) o5).delete();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        keep = caughtError;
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
                        keep = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) keep;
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
                    o0 = ((api.i.ApkStorage) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.i.ApkStorage) self).t();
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
                        o2 = bridge.Runtime.cast(o2, api.i.ApkStorage$b.class);
                        o3 = ((api.i.ApkStorage$b) o2).a();
                        o3 = ((api.java.io.File) o3).listFiles();
                        if (o3 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o3);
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
                        api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                        i7 = ((api.i.ApkStorage) self).g(o7);
                        if (i7 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o6);
                        ((api.i.ApkStorage) self).n(o6);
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
                        api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                        i7 = ((api.i.ApkStorage) self).h(o7);
                        if (i7 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o6);
                        ((api.i.ApkStorage) self).m(o6);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o7 = ((api.java.io.File) o6).getName();
                        o8 = ((api.i.ApkStorage) self).apkFileName;
                        i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o8);
                        if (i7 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        i7 = ((api.i.ApkStorage$b) o2).b();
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
                        o1 = api.m6.Unit.a;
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
    public static Object q(Object self, Object version) throws Throwable {
        Object o0 = null;
        o0 = ".apk.part";
        version = ((api.i.ApkStorage) self).c(version, o0);
        return version;
    }

    /** r(Ljava/lang/String;)Ljava/lang/String; */
    public static Object r(Object self, Object name) throws Throwable {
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
                    i4 = api.V7.o.w(name, o0, i1, i2, o3);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    name = api.V7.o.u0(name, o0);
                    block = 4; continue;
                case 2:
                    o0 = ".apk";
                    i4 = api.V7.o.w(name, o0, i1, i2, o3);
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    name = api.V7.o.u0(name, o0);
                case 4:
                    o0 = ((api.i.ApkStorage) self).stem;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "-";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    i1 = api.V7.o.K(name, o4, i1, i2, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    o1 = ((api.i.ApkStorage) self).stem;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    name = api.V7.o.s0(name, o0);
                    o0 = api.i.ApkStorage.k;
                    i0 = ((api.V7.Regex$k) o0).e(name);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o3 = name;
                case 8:
                    return o3;
            }
        }
    }

    /** s(Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object self, Object version) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (version == null) { block = 11; continue; }
                case 1:
                    i1 = api.V7.o.y(version);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    version = o0;
                case 4:
                    if (version != null) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o1 = api.i.ApkStorage.j;
                    o2 = "_";
                    o1 = ((api.V7.Regex$k) o1).f(version, o2);
                    i2 = 32;
                    o1 = api.V7.o.l1(o1, i2);
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o1, version);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    version = ((api.i.ApkStorage) self).f(version);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(version);
                    version = ((api.java.lang.StringBuilder) o0).$toString();
                    return version;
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
                    o0 = ((api.i.ApkStorage) self).stem;
                    i0 = api.V7.o.y(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o0 = ((api.i.ApkStorage) self).directoriesProvider;
                    o0 = ((api.B6.Functions$a) o0).invoke();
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
                    o3 = bridge.Runtime.cast(o3, api.i.ApkStorage$b.class);
                    o4 = ((api.i.ApkStorage$b) o3).a();
                    i4 = ((api.java.io.File) o4).isDirectory();
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.i.ApkStorage$b) o3).a();
                    i4 = ((api.java.io.File) o4).mkdirs();
                    if (i4 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.i.ApkStorage$b) o3).a();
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
