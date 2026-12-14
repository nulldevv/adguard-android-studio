package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarCompat$Companion */
public final class SidecarCompat$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.layout.SidecarCompat$Companion) self).$init();
        return;
    }

    /** getActivityWindowToken$window_release(Landroid/app/Activity;)Landroid/os/IBinder; */
    public static Object getActivityWindowToken$window_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg1 = ((api.android.view.Window) arg1).getAttributes();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.android.view.WindowManager$LayoutParams) arg1).token;
                case 7:
                    return o0;
            }
        }
    }

    /** getSidecarCompat$window_release(Landroid/content/Context;)Landroidx/window/sidecar/SidecarInterface; */
    public static Object getSidecarCompat$window_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        arg1 = api.androidx.window.sidecar.SidecarProvider.getSidecarImpl(arg1);
        return arg1;
    }

    /** getSidecarVersion()Landroidx/window/core/Version; */
    public static Object getSidecarVersion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.window.sidecar.SidecarProvider.getApiVersion();
                        i2 = api.android.text.TextUtils.isEmpty(o1);
                        if (i2 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.window.core.Version.Companion;
                        o0 = ((api.androidx.window.core.Version$Companion) o2).parse(o1);
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }
}
