package androidx.appcompat.widget;

/** DrawableUtils.java */
public class DrawableUtils {
    private static final int[] CHECKED_STATE_SET;
    private static final int[] EMPTY_STATE_SET;
    public static final android.graphics.Rect INSETS_NONE;

    static {
        int[] array = new int[] {0x10100a0};
        CHECKED_STATE_SET = array;
        int[] array2 = new int[0];
        EMPTY_STATE_SET = array2;
        android.graphics.Rect rect = new android.graphics.Rect();
        INSETS_NONE = rect;
    }

    private DrawableUtils() {}

    public static boolean canSafelyMutateDrawable(android.graphics.drawable.Drawable drawable) {
        return true;
    }

    public static void fixDrawable(android.graphics.drawable.Drawable drawable) {
        Class type = drawable.getClass();
        String text = type.getName();
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            return;
        }
        if (value >= 31) {
            return;
        }
        boolean flag = "android.graphics.drawable.ColorStateListDrawable".equals((Object) text);
        if (!flag) {
            return;
        }
        androidx.appcompat.widget.DrawableUtils.forceDrawableStateChange(drawable);
    }

    private static void forceDrawableStateChange(android.graphics.drawable.Drawable drawable) {
        int[] array = drawable.getState();
        if (array == null) {
            int[] array2 = androidx.appcompat.widget.DrawableUtils.CHECKED_STATE_SET;
            drawable.setState(array2);
            drawable.setState(array);
            return;
        }
        int length = array.length;
        if (length != 0) {
            int[] array3 = androidx.appcompat.widget.DrawableUtils.EMPTY_STATE_SET;
            drawable.setState(array3);
            drawable.setState(array);
            return;
        }
        int[] array4 = androidx.appcompat.widget.DrawableUtils.CHECKED_STATE_SET;
        drawable.setState(array4);
        drawable.setState(array);
    }

    public static android.graphics.Rect getOpticalBounds(android.graphics.drawable.Drawable drawable) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            android.graphics.drawable.Drawable drawable2 = androidx.core.graphics.drawable.DrawableCompat.unwrap(drawable);
            return androidx.appcompat.widget.DrawableUtils$Api18Impl.getOpticalInsets(drawable2);
        }
        android.graphics.Insets insets = androidx.appcompat.widget.DrawableUtils$Api29Impl.getOpticalInsets(drawable);
        int value2 = androidx.appcompat.widget.j.a(insets);
        int value3 = androidx.appcompat.widget.k.a(insets);
        int value4 = androidx.appcompat.widget.l.a(insets);
        int value5 = androidx.appcompat.widget.m.a(insets);
        return new android.graphics.Rect(value2, value3, value4, value5);
    }

    public static android.graphics.PorterDuff.Mode parseTintMode(int value, android.graphics.PorterDuff.Mode mode) {
        if (value == 3) {
            return android.graphics.PorterDuff.Mode.SRC_OVER;
        }
        if (value == 5) {
            return android.graphics.PorterDuff.Mode.SRC_IN;
        }
        if (value == 9) {
            return android.graphics.PorterDuff.Mode.SRC_ATOP;
        }
        switch (value) {
            case 14:
            {
                return android.graphics.PorterDuff.Mode.MULTIPLY;
            }
            case 15:
            {
                return android.graphics.PorterDuff.Mode.SCREEN;
            }
            case 16:
            {
                return android.graphics.PorterDuff.Mode.ADD;
            }
        }
        return mode;
    }
}
