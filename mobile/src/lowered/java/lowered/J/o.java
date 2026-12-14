package lowered.J;

/** J.o */
public final class o {
    /** Landroid/content/Context; */
    public Object a;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J.o) self).a = arg1;
        return;
    }

    /** a()Landroid/content/Intent; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.o) self).a;
        o0 = ((api.android.content.Context) o0).getPackageManager();
        o1 = "com.topjohnwu.magisk";
        o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o1);
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.o) self).c();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.N8.k.$allocate();
                    o2 = "[^0-9.]";
                    ((api.N8.k) o1).$init(o2);
                    o2 = "";
                    o0 = ((api.N8.k) o1).f(o0, o2);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ".";
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.N8.o.Y0(o0, o1, o3, i2, o3);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = api.N8.o.m(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 6; continue;
                case 5:
                    i0 = -1;
                case 6:
                    return i0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.J.o) self).a;
                        o1 = ((api.android.content.Context) o1).getPackageManager();
                        o2 = "com.topjohnwu.magisk";
                        i3 = 0;
                        o3 = null;
                        o1 = ((api.android.content.pm.PackageManager) o1).getPackageInfo(o2, i3);
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.android.content.pm.PackageInfo) o1).versionName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }
}
