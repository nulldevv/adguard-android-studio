package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
public final class WindowInsetsAnimationCompat$BoundsCompat {
    private final androidx.core.graphics.Insets mLowerBound;
    private final androidx.core.graphics.Insets mUpperBound;

    private WindowInsetsAnimationCompat$BoundsCompat(android.view.WindowInsetsAnimation.Bounds bounds) {
        androidx.core.graphics.Insets insets = androidx.core.view.WindowInsetsAnimationCompat$Impl30.getLowerBounds(bounds);
        this.mLowerBound = insets;
        androidx.core.graphics.Insets insets2 = androidx.core.view.WindowInsetsAnimationCompat$Impl30.getHigherBounds(bounds);
        this.mUpperBound = insets2;
    }

    public WindowInsetsAnimationCompat$BoundsCompat(androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        this.mLowerBound = insets;
        this.mUpperBound = insets2;
    }

    public static androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat toBoundsCompat(android.view.WindowInsetsAnimation.Bounds bounds) {
        return new androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat(bounds);
    }

    public androidx.core.graphics.Insets getLowerBound() {
        return this.mLowerBound;
    }

    public androidx.core.graphics.Insets getUpperBound() {
        return this.mUpperBound;
    }

    public androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat inset(androidx.core.graphics.Insets insets) {
        androidx.core.graphics.Insets insets2 = this.mLowerBound;
        int value = insets.left;
        int value2 = insets.top;
        int value3 = insets.right;
        int value4 = insets.bottom;
        androidx.core.graphics.Insets insets3 = androidx.core.view.WindowInsetsCompat.insetInsets(insets2, value, value2, value3, value4);
        androidx.core.graphics.Insets insets4 = this.mUpperBound;
        int value5 = insets.left;
        int value6 = insets.top;
        int value7 = insets.right;
        int value8 = insets.bottom;
        androidx.core.graphics.Insets insets5 = androidx.core.view.WindowInsetsCompat.insetInsets(insets4, value5, value6, value7, value8);
        return new androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat(insets3, insets5);
    }

    public android.view.WindowInsetsAnimation.Bounds toBounds() {
        return androidx.core.view.WindowInsetsAnimationCompat$Impl30.createPlatformBounds(this);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bounds{lower=");
        androidx.core.graphics.Insets insets = this.mLowerBound;
        stringBuilder.append((Object) insets);
        stringBuilder.append(" upper=");
        androidx.core.graphics.Insets insets2 = this.mUpperBound;
        stringBuilder.append((Object) insets2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
