package lowered.f3;

/** AndroidFlmPlatformEnvironment.kt (f3.c) */
public final class AndroidFlmPlatformEnvironment {
    public String workingDirectory;
    public String appName;
    /** Ljava/util/List; */
    public Object compilerConditionalConstants;
    public String appVersion;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "";
                    o1 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o1);
                    ((api.java.lang.Object) self).$init();
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.android.content.Context) context).getFilesDir();
                    o3 = "flm";
                    ((api.java.io.File) o1).$init(o2, o3);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.io.File) o1).mkdirs();
                case 2:
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o2 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.f3.AndroidFlmPlatformEnvironment) self).workingDirectory = o1;
                    o1 = ((api.android.content.Context) context).getPackageName();
                    o2 = "getPackageName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.f3.AndroidFlmPlatformEnvironment) self).appName = o1;
                    o1 = "adguard";
                    o2 = "adguard_app_android";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.f7.q.p(o1);
                    ((api.f3.AndroidFlmPlatformEnvironment) self).compilerConditionalConstants = o1;
                case 3:
                    try {
                        i1 = api.android.os.Build$VERSION.SDK_INT;
                        i2 = 33;
                        if (i1 < i2) { block = 7; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.android.content.Context) context).getPackageManager();
                        context = ((api.android.content.Context) context).getPackageName();
                        l2 = 0L;
                        o2 = api.f3.a.a(l2);
                        context = api.f3.b.a(o1, context, o2);
                        context = ((api.android.content.pm.PackageInfo) context).versionName;
                        if (context != null) { block = 6; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        block = 9; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o0 = context;
                        block = 9; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.android.content.Context) context).getPackageManager();
                        context = ((api.android.content.Context) context).getPackageName();
                        i2 = 0;
                        o2 = null;
                        context = ((api.android.content.pm.PackageManager) o1).getPackageInfo(context, i2);
                        context = ((api.android.content.pm.PackageInfo) context).versionName;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    if (context != null) { block = 6; continue; }
                case 9:
                    context = "run(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, context);
                    ((api.f3.AndroidFlmPlatformEnvironment) self).appVersion = o0;
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getCompilerConditionalConstants(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.AndroidFlmPlatformEnvironment) self).compilerConditionalConstants;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getAppVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.AndroidFlmPlatformEnvironment) self).appVersion;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getWorkingDirectory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.AndroidFlmPlatformEnvironment) self).workingDirectory;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getAppName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.AndroidFlmPlatformEnvironment) self).appName;
        return o0;
    }
}
