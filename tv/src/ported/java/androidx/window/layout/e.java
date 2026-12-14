package androidx.window.layout;

/** R8$$SyntheticClass */
public final class e implements androidx.core.util.Consumer {
    public final Z7.d e;

    public e(Z7.d item) {
        this.e = item;
    }

    public final void accept(Object object) {
        Z7.d item = this.e;
        androidx.window.layout.WindowLayoutInfo windowLayoutInfo = (androidx.window.layout.WindowLayoutInfo) object;
        androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.d(item, windowLayoutInfo);
    }
}
