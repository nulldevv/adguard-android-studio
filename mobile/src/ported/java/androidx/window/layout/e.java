package androidx.window.layout;

/** R8$$SyntheticClass */
public final class e implements androidx.core.util.Consumer {
    public final R8.d e;

    public e(R8.d item) {
        this.e = item;
    }

    public final void accept(Object object) {
        R8.d item = this.e;
        androidx.window.layout.WindowLayoutInfo windowLayoutInfo = (androidx.window.layout.WindowLayoutInfo) object;
        androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.b(item, windowLayoutInfo);
    }
}
