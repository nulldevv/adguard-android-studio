package lowered.f3;

/** f3.c */
public final class c {
    public String a;
    public String b;
    /** Ljava/util/List; */
    public Object c;
    public String d;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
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
                    api.kotlin.jvm.internal.p.g(arg1, o1);
                    ((api.java.lang.Object) self).$init();
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.android.content.Context) arg1).getFilesDir();
                    o3 = "flm";
                    ((api.java.io.File) o1).$init(o2, o3);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.io.File) o1).mkdirs();
                case 2:
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o2 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    ((api.f3.c) self).a = o1;
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    o2 = "getPackageName(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    ((api.f3.c) self).b = o1;
                    o1 = "adguard";
                    o2 = "adguard_app_android";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.f7.q.p(o1);
                    ((api.f3.c) self).c = o1;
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
                        o1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.Context) arg1).getPackageName();
                        l2 = 0L;
                        o2 = api.f3.a.a(l2);
                        arg1 = api.f3.b.a(o1, arg1, o2);
                        arg1 = ((api.android.content.pm.PackageInfo) arg1).versionName;
                        if (arg1 != null) { block = 6; continue; }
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
                        o0 = arg1;
                        block = 9; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.android.content.Context) arg1).getPackageManager();
                        arg1 = ((api.android.content.Context) arg1).getPackageName();
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.pm.PackageManager) o1).getPackageInfo(arg1, i2);
                        arg1 = ((api.android.content.pm.PackageInfo) arg1).versionName;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    if (arg1 != null) { block = 6; continue; }
                case 9:
                    arg1 = "run(...)";
                    api.kotlin.jvm.internal.p.f(o0, arg1);
                    ((api.f3.c) self).d = o0;
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.c) self).c;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.c) self).d;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.c) self).a;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f3.c) self).b;
        return o0;
    }
}
