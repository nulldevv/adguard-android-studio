package lowered.androidx.window.layout;

/** SidecarCompat.kt (androidx.window.layout.SidecarCompat$TranslatingCallback) */
public final class SidecarCompat$TranslatingCallback {
    /** Landroidx/window/layout/SidecarCompat; */
    public Object this$0;

    /** <init>(Landroidx/window/layout/SidecarCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onDeviceStateChanged(Landroidx/window/sidecar/SidecarDeviceState;)V */
    public static void onDeviceStateChanged(Object self, Object newDeviceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newDeviceState";
                    api.kotlin.jvm.internal.Intrinsics.f(newDeviceState, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o0 = api.androidx.window.layout.SidecarCompat.access$getWindowListenerRegisteredContexts$p(o0);
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.app.Activity.class);
                    o3 = api.androidx.window.layout.SidecarCompat.Companion;
                    o3 = ((api.androidx.window.layout.SidecarCompat$Companion) o3).getActivityWindowToken(o2);
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o5 = ((api.androidx.window.layout.SidecarCompat) o1).getSidecar();
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o4 = ((api.androidx.window.sidecar.SidecarInterface) o5).getWindowLayoutInfo(o3);
                case 7:
                    o3 = api.androidx.window.layout.SidecarCompat.access$getExtensionCallback$p(o1);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    o5 = api.androidx.window.layout.SidecarCompat.access$getSidecarAdapter$p(o1);
                    o4 = ((api.androidx.window.layout.SidecarAdapter) o5).translate3(o4, newDeviceState);
                    ((api.androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface) o3).onWindowLayoutChanged(o2, o4);
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** onWindowLayoutChanged(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V */
    public static void onWindowLayoutChanged(Object self, Object windowToken, Object newLayout) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "windowToken";
                    api.kotlin.jvm.internal.Intrinsics.f(windowToken, o0);
                    o0 = "newLayout";
                    api.kotlin.jvm.internal.Intrinsics.f(newLayout, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o0 = api.androidx.window.layout.SidecarCompat.access$getWindowListenerRegisteredContexts$p(o0);
                    windowToken = ((api.java.util.Map) o0).get(windowToken);
                    windowToken = bridge.Runtime.cast(windowToken, api.android.app.Activity.class);
                    if (windowToken != null) { block = 2; continue; }
                case 1:
                    windowToken = "SidecarCompat";
                    newLayout = "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(windowToken, newLayout);
                    return;
                case 2:
                    o0 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o0 = api.androidx.window.layout.SidecarCompat.access$getSidecarAdapter$p(o0);
                    o1 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o1 = ((api.androidx.window.layout.SidecarCompat) o1).getSidecar();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.window.sidecar.SidecarInterface) o1).getDeviceState();
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.androidx.window.sidecar.SidecarDeviceState.$allocate();
                    ((api.androidx.window.sidecar.SidecarDeviceState) o1).$init();
                case 7:
                    newLayout = ((api.androidx.window.layout.SidecarAdapter) o0).translate3(newLayout, o1);
                    o0 = ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) self).this$0;
                    o0 = api.androidx.window.layout.SidecarCompat.access$getExtensionCallback$p(o0);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface) o0).onWindowLayoutChanged(windowToken, newLayout);
                case 10:
                    return;
            }
        }
    }
}
