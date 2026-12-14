package lowered.ch.qos.logback.core.android;

/** ch.qos.logback.core.android.AndroidContextUtil */
public final class AndroidContextUtil {
    /** Landroid/content/ContextWrapper; */
    public Object context;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.android.AndroidContextUtil.getContext();
        ((api.ch.qos.logback.core.android.AndroidContextUtil) self).$init(o0);
        return;
    }

    /** <init>(Landroid/content/ContextWrapper;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context = arg1;
        return;
    }

    /** absPath(Ljava/io/File;)Ljava/lang/String; */
    public static Object absPath(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    block = 3; continue;
                case 2:
                    arg1 = "";
                case 3:
                    return arg1;
            }
        }
    }

    /** getContext()Landroid/content/ContextWrapper; */
    public static Object getContext() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "android.app.AppGlobals";
                        o1 = api.java.lang.Class.forName(o1);
                        o2 = "getInitialApplication";
                        o2 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o0);
                        o1 = ((api.java.lang.reflect.Method) o2).invoke(o1, o0);
                        o1 = bridge.Runtime.cast(o1, api.android.content.ContextWrapper.class);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    return o0;
            }
        }
    }

    /** getCacheDirectoryPath()Ljava/lang/String; */
    public static Object getCacheDirectoryPath(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) o0).getCacheDir();
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getDatabaseDirectoryPath()Ljava/lang/String; */
    public static Object getDatabaseDirectoryPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = "x";
                    o0 = ((api.android.content.ContextWrapper) o0).getDatabasePath(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    o0 = ((api.android.content.ContextWrapper) o0).getDatabasePath(o1);
                    o0 = ((api.java.io.File) o0).getParent();
                    block = 4; continue;
                case 3:
                    o0 = "";
                case 4:
                    return o0;
            }
        }
    }

    /** getDatabasePath(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getDatabasePath(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.ContextWrapper) o0).getDatabasePath(arg1);
                    arg1 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = "";
                case 3:
                    return arg1;
            }
        }
    }

    /** getExternalCacheDirectoryPath()Ljava/lang/String; */
    public static Object getExternalCacheDirectoryPath(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) o0).getExternalCacheDir();
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getExternalFilesDirectoryPath()Ljava/lang/String; */
    public static Object getExternalFilesDirectoryPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.content.ContextWrapper) o0).getExternalFilesDir(o1);
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getExternalStorageDirectoryPath()Ljava/lang/String; */
    public static Object getExternalStorageDirectoryPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Environment.getExternalStorageDirectory();
        o0 = ((api.java.io.File) o0).getAbsolutePath();
        return o0;
    }

    /** getFilesDirectoryPath()Ljava/lang/String; */
    public static Object getFilesDirectoryPath(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) o0).getFilesDir();
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getMountedExternalStorageDirectoryPath()Ljava/lang/String; */
    public static Object getMountedExternalStorageDirectoryPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Environment.getExternalStorageState();
                    o1 = "mounted";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    o1 = "mounted_ro";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    o0 = api.android.os.Environment.getExternalStorageDirectory();
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                case 5:
                    return o0;
            }
        }
    }

    /** getNoBackupFilesDirectoryPath()Ljava/lang/String; */
    public static Object getNoBackupFilesDirectoryPath(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) o0).getNoBackupFilesDir();
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).absPath(o0);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getPackageName()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) o0).getPackageName();
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** getVersionCode()Ljava/lang/String; */
    public static Object getVersionCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    o1 = "";
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    try {
                        o0 = ((api.android.content.ContextWrapper) o0).getPackageManager();
                        o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getPackageName();
                        i3 = 0;
                        o3 = null;
                        o0 = ((api.android.content.pm.PackageManager) o0).getPackageInfo(o2, i3);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        i0 = ((api.android.content.pm.PackageInfo) o0).versionCode;
                        ((api.java.lang.StringBuilder) o2).append(i0);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o1;
            }
        }
    }

    /** getVersionName()Ljava/lang/String; */
    public static Object getVersionName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).context;
                    o1 = "";
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.android.content.ContextWrapper) o0).getPackageManager();
                        o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getPackageName();
                        i3 = 0;
                        o3 = null;
                        o0 = ((api.android.content.pm.PackageManager) o0).getPackageInfo(o2, i3);
                        o0 = ((api.android.content.pm.PackageInfo) o0).versionName;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** setupProperties(Lch/qos/logback/classic/LoggerContext;)V */
    public static void setupProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Properties.$allocate();
                    ((api.java.util.Properties) o0).$init();
                    o1 = "DATA_DIR";
                    o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getFilesDirectoryPath();
                    ((api.java.util.Properties) o0).setProperty(o1, o2);
                    o1 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getMountedExternalStorageDirectoryPath();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "EXT_DIR";
                    ((api.java.util.Properties) o0).setProperty(o2, o1);
                case 2:
                    o1 = "PACKAGE_NAME";
                    o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getPackageName();
                    ((api.java.util.Properties) o0).setProperty(o1, o2);
                    o1 = "VERSION_CODE";
                    o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getVersionCode();
                    ((api.java.util.Properties) o0).setProperty(o1, o2);
                    o1 = "VERSION_NAME";
                    o2 = ((api.ch.qos.logback.core.android.AndroidContextUtil) self).getVersionName();
                    ((api.java.util.Properties) o0).setProperty(o1, o2);
                    ((api.ch.qos.logback.classic.LoggerContext) arg1).putProperties(o0);
                    return;
            }
        }
    }
}
