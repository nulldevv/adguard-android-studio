package androidx.core.view;

/** MarginLayoutParamsCompat.java */
public final class MarginLayoutParamsCompat {
    private MarginLayoutParamsCompat() {}

    public static int getLayoutDirection(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        int value = marginLayoutParams.getLayoutDirection();
        if (value == 0) {
            return value;
        }
        if (value == 1) {
            return value;
        }
        return 0;
    }

    public static int getMarginEnd(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    public static int getMarginStart(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    public static boolean isMarginRelative(android.view.ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    public static void resolveLayoutDirection(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value) {
        marginLayoutParams.resolveLayoutDirection(value);
    }

    public static void setLayoutDirection(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value) {
        marginLayoutParams.setLayoutDirection(value);
    }

    public static void setMarginEnd(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value) {
        marginLayoutParams.setMarginEnd(value);
    }

    public static void setMarginStart(android.view.ViewGroup.MarginLayoutParams marginLayoutParams, int value) {
        marginLayoutParams.setMarginStart(value);
    }
}
