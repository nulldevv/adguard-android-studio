package androidx.core.view;

/** GravityCompat.java */
public final class GravityCompat {
    public static final int END = 0x800005;
    public static final int RELATIVE_HORIZONTAL_GRAVITY_MASK = 0x800007;
    public static final int RELATIVE_LAYOUT_DIRECTION = 0x800000;
    public static final int START = 0x800003;

    private GravityCompat() {}

    public static void apply(int value, int value2, int value3, android.graphics.Rect rect, int value4, int value5, android.graphics.Rect rect2, int value6) {
        android.view.Gravity.apply(value, value2, value3, rect, value4, value5, rect2, value6);
    }

    public static void apply(int value, int value2, int value3, android.graphics.Rect rect, android.graphics.Rect rect2, int value4) {
        android.view.Gravity.apply(value, value2, value3, rect, rect2, value4);
    }

    public static void applyDisplay(int value, android.graphics.Rect rect, android.graphics.Rect rect2, int value2) {
        android.view.Gravity.applyDisplay(value, rect, rect2, value2);
    }

    public static int getAbsoluteGravity(int value, int value2) {
        return android.view.Gravity.getAbsoluteGravity(value, value2);
    }
}
