package lowered.androidx.window.layout;

/** SidecarCompat.kt (androidx.window.layout.SidecarCompat$Companion) */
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
    public static Object getActivityWindowToken(Object self, Object activity) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (activity != null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    activity = ((api.android.app.Activity) activity).getWindow();
                    if (activity != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    activity = ((api.android.view.Window) activity).getAttributes();
                    if (activity != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.android.view.WindowManager$LayoutParams) activity).token;
                case 7:
                    return o0;
            }
        }
    }

    /** getSidecarCompat$window_release(Landroid/content/Context;)Landroidx/window/sidecar/SidecarInterface; */
    public static Object getSidecarCompat(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = ((api.android.content.Context) context).getApplicationContext();
        context = api.androidx.window.sidecar.SidecarProvider.getSidecarImpl(context);
        return context;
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
