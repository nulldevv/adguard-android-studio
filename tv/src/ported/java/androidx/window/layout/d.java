package androidx.window.layout;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper e;
    public final androidx.window.layout.WindowLayoutInfo i;

    public d(androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper, androidx.window.layout.WindowLayoutInfo windowLayoutInfo) {
        this.e = windowLayoutChangeCallbackWrapper;
        this.i = windowLayoutInfo;
    }

    public final void run() {
        androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper = this.e;
        androidx.window.layout.WindowLayoutInfo windowLayoutInfo = this.i;
        androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.a(windowLayoutChangeCallbackWrapper, windowLayoutInfo);
    }
}
