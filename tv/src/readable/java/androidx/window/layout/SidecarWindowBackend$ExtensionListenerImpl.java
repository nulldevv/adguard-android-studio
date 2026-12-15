package androidx.window.layout;

import android.app.Activity;
import androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface;
import kotlin.jvm.internal.p;

/** SidecarWindowBackend.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Landroidx/window/layout/SidecarWindowBackend$ExtensionListenerImpl;", "Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface;", "<init>", "(Landroidx/window/layout/SidecarWindowBackend;)V", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/WindowLayoutInfo;", "newLayout", "Lm6/E;", "onWindowLayoutChanged", "(Landroid/app/Activity;Landroidx/window/layout/WindowLayoutInfo;)V", "window_release"},
    k = 1,
    mv = {1, 6, 0}
)
public final class SidecarWindowBackend$ExtensionListenerImpl implements ExtensionInterfaceCompat$ExtensionCallbackInterface {
    final SidecarWindowBackend this$0;

    public SidecarWindowBackend$ExtensionListenerImpl(SidecarWindowBackend this$02) {
        p.f(this$02, "this$0");
        this.this$0 = this$02;
    }

    public void onWindowLayoutChanged(Activity activity, WindowLayoutInfo newLayout) {
        p.f(activity, "activity");
        p.f(newLayout, "newLayout");

        for (Object elementOfvar3 : this.this$0.getWindowLayoutChangeCallbacks()) {
            SidecarWindowBackend$WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper = (SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) elementOfvar3;
            if (p.a(windowLayoutChangeCallbackWrapper.getActivity(), activity)) {
                windowLayoutChangeCallbackWrapper.accept(newLayout);
            }
        }
    }
}
