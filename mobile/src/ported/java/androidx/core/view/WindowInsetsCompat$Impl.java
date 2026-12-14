package androidx.core.view;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$Impl {
    static final androidx.core.view.WindowInsetsCompat CONSUMED;
    final androidx.core.view.WindowInsetsCompat mHost;

    static {
        androidx.core.view.WindowInsetsCompat$Builder builder = new androidx.core.view.WindowInsetsCompat$Builder();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = builder.build();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = windowInsetsCompat.consumeDisplayCutout();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat3 = windowInsetsCompat2.consumeStableInsets();
        androidx.core.view.WindowInsetsCompat windowInsetsCompat4 = windowInsetsCompat3.consumeSystemWindowInsets();
        CONSUMED = windowInsetsCompat4;
    }

    public WindowInsetsCompat$Impl(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        this.mHost = windowInsetsCompat;
    }

    public androidx.core.view.WindowInsetsCompat consumeDisplayCutout() {
        return this.mHost;
    }

    public androidx.core.view.WindowInsetsCompat consumeStableInsets() {
        return this.mHost;
    }

    public androidx.core.view.WindowInsetsCompat consumeSystemWindowInsets() {
        return this.mHost;
    }

    public void copyRootViewBounds(android.view.View view) {

    }

    public void copyWindowDataInto(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {

    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.view.WindowInsetsCompat$Impl;
            if (flag) {
                androidx.core.view.WindowInsetsCompat$Impl impl = (androidx.core.view.WindowInsetsCompat$Impl) object;
                boolean flag2 = this.isRound();
                boolean flag3 = impl.isRound();
                if (flag2 != flag3) {
                    return false;
                }
                boolean flag4 = this.isConsumed();
                boolean flag5 = impl.isConsumed();
                if (flag4 != flag5) {
                    return false;
                }
                androidx.core.graphics.Insets insets = this.getSystemWindowInsets();
                androidx.core.graphics.Insets insets2 = impl.getSystemWindowInsets();
                boolean flag6 = androidx.core.util.ObjectsCompat.equals((Object) insets, (Object) insets2);
                if (!flag6) {
                    return false;
                }
                androidx.core.graphics.Insets insets3 = this.getStableInsets();
                androidx.core.graphics.Insets insets4 = impl.getStableInsets();
                boolean flag7 = androidx.core.util.ObjectsCompat.equals((Object) insets3, (Object) insets4);
                if (!flag7) {
                    return false;
                }
                androidx.core.view.DisplayCutoutCompat displayCutoutCompat = this.getDisplayCutout();
                androidx.core.view.DisplayCutoutCompat displayCutoutCompat2 = impl.getDisplayCutout();
                boolean flag8 = androidx.core.util.ObjectsCompat.equals((Object) displayCutoutCompat, (Object) displayCutoutCompat2);
                if (!flag8) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public androidx.core.view.DisplayCutoutCompat getDisplayCutout() {
        return null;
    }

    public androidx.core.graphics.Insets getInsets(int value) {
        return androidx.core.graphics.Insets.NONE;
    }

    public androidx.core.graphics.Insets getInsetsIgnoringVisibility(int value) {
        int value2 = (value & 8);
        if (value2 != 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Unable to query the maximum insets for IME");
            throw illegalArgumentException;
        }
        return androidx.core.graphics.Insets.NONE;
    }

    public androidx.core.graphics.Insets getMandatorySystemGestureInsets() {
        return this.getSystemWindowInsets();
    }

    public androidx.core.graphics.Insets getStableInsets() {
        return androidx.core.graphics.Insets.NONE;
    }

    public androidx.core.graphics.Insets getSystemGestureInsets() {
        return this.getSystemWindowInsets();
    }

    public androidx.core.graphics.Insets getSystemWindowInsets() {
        return androidx.core.graphics.Insets.NONE;
    }

    public androidx.core.graphics.Insets getTappableElementInsets() {
        return this.getSystemWindowInsets();
    }

    public int hashCode() {
        boolean flag = this.isRound();
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.isConsumed();
        Boolean item2 = Boolean.valueOf(flag2);
        androidx.core.graphics.Insets insets = this.getSystemWindowInsets();
        androidx.core.graphics.Insets insets2 = this.getStableInsets();
        androidx.core.view.DisplayCutoutCompat displayCutoutCompat = this.getDisplayCutout();
        Object[] array = new Object[] {item, item2, insets, insets2, displayCutoutCompat};
        return androidx.core.util.ObjectsCompat.hash(array);
    }

    public androidx.core.view.WindowInsetsCompat inset(int value, int value2, int value3, int value4) {
        return androidx.core.view.WindowInsetsCompat$Impl.CONSUMED;
    }

    public boolean isConsumed() {
        return false;
    }

    public boolean isRound() {
        return false;
    }

    public boolean isVisible(int value) {
        return true;
    }

    public void setOverriddenInsets(androidx.core.graphics.Insets[] array) {

    }

    public void setRootViewData(androidx.core.graphics.Insets insets) {

    }

    public void setRootWindowInsets(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {

    }

    public void setStableInsets(androidx.core.graphics.Insets insets) {

    }
}
