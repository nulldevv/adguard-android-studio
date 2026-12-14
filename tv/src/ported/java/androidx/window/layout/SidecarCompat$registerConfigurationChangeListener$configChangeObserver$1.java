package androidx.window.layout;

/** SidecarCompat.kt */
public final class SidecarCompat$registerConfigurationChangeListener$configChangeObserver$1 implements android.content.ComponentCallbacks {
    final android.app.Activity $activity;
    final androidx.window.layout.SidecarCompat this$0;

    public SidecarCompat$registerConfigurationChangeListener$configChangeObserver$1(androidx.window.layout.SidecarCompat sidecarCompat, android.app.Activity activity) {
        this.this$0 = sidecarCompat;
        this.$activity = activity;
    }

    public void onConfigurationChanged(android.content.res.Configuration newConfig) {
        kotlin.jvm.internal.p.f((Object) newConfig, "newConfig");
        androidx.window.layout.SidecarCompat sidecarCompat = this.this$0;
        androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface extensionCallbackInterface = androidx.window.layout.SidecarCompat.access$getExtensionCallback$p(sidecarCompat);
        if (extensionCallbackInterface != null) {
            android.app.Activity activity = this.$activity;
            androidx.window.layout.SidecarCompat sidecarCompat2 = this.this$0;
            androidx.window.layout.WindowLayoutInfo windowLayoutInfo = sidecarCompat2.getWindowLayoutInfo(activity);
            extensionCallbackInterface.onWindowLayoutChanged(activity, windowLayoutInfo);
            return;
        }
    }

    public void onLowMemory() {

    }
}
