package androidx.core.view;

/** DisplayCompat.java */
public final class DisplayCompat$ModeCompat {
    private final boolean mIsNative;
    private final android.view.Display.Mode mMode;
    private final android.graphics.Point mPhysicalSize;

    public DisplayCompat$ModeCompat(android.graphics.Point point) {
        androidx.core.util.Preconditions.checkNotNull((Object) point, (Object) "physicalSize == null");
        this.mPhysicalSize = point;
        this.mMode = null;
        this.mIsNative = true;
    }

    public DisplayCompat$ModeCompat(android.view.Display.Mode mode, android.graphics.Point point) {
        androidx.core.util.Preconditions.checkNotNull((Object) mode, (Object) "mode == null, can\'t wrap a null reference");
        androidx.core.util.Preconditions.checkNotNull((Object) point, (Object) "physicalSize == null");
        this.mPhysicalSize = point;
        this.mMode = mode;
        this.mIsNative = true;
    }

    public DisplayCompat$ModeCompat(android.view.Display.Mode mode, boolean flag) {
        androidx.core.util.Preconditions.checkNotNull((Object) mode, (Object) "mode == null, can\'t wrap a null reference");
        int value = androidx.core.view.DisplayCompat$ModeCompat$Api23Impl.getPhysicalWidth(mode);
        int value2 = androidx.core.view.DisplayCompat$ModeCompat$Api23Impl.getPhysicalHeight(mode);
        android.graphics.Point point = new android.graphics.Point(value, value2);
        this.mPhysicalSize = point;
        this.mMode = mode;
        this.mIsNative = flag;
    }

    public int getPhysicalHeight() {
        android.graphics.Point point = this.mPhysicalSize;
        return point.y;
    }

    public int getPhysicalWidth() {
        android.graphics.Point point = this.mPhysicalSize;
        return point.x;
    }

    public boolean isNative() {
        return this.mIsNative;
    }

    public android.view.Display.Mode toMode() {
        return this.mMode;
    }
}
