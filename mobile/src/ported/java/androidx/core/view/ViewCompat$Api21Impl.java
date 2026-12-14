package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api21Impl {
    private ViewCompat$Api21Impl() {}

    public static void callCompatInsetAnimationCallback(android.view.WindowInsets windowInsets, android.view.View view) {
        int value = androidx.core.R.id.tag_window_insets_animation_callback;
        Object object = view.getTag(value);
        android.view.View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (android.view.View.OnApplyWindowInsetsListener) object;
        if (onApplyWindowInsetsListener == null) {
            return;
        }
        onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
    }

    public static androidx.core.view.WindowInsetsCompat computeSystemWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat, android.graphics.Rect rect) {
        android.view.WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets == null) {
            rect.setEmpty();
            return windowInsetsCompat;
        }
        android.view.WindowInsets windowInsets2 = view.computeSystemWindowInsets(windowInsets, rect);
        return androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets2, view);
    }

    public static boolean dispatchNestedFling(android.view.View view, float value, float value2, boolean flag) {
        return view.dispatchNestedFling(value, value2, flag);
    }

    public static boolean dispatchNestedPreFling(android.view.View view, float value, float value2) {
        return view.dispatchNestedPreFling(value, value2);
    }

    public static boolean dispatchNestedPreScroll(android.view.View view, int value, int value2, int[] array, int[] array2) {
        return view.dispatchNestedPreScroll(value, value2, array, array2);
    }

    public static boolean dispatchNestedScroll(android.view.View view, int value, int value2, int value3, int value4, int[] array) {
        return view.dispatchNestedScroll(value, value2, value3, value4, array);
    }

    public static android.content.res.ColorStateList getBackgroundTintList(android.view.View view) {
        return view.getBackgroundTintList();
    }

    public static android.graphics.PorterDuff.Mode getBackgroundTintMode(android.view.View view) {
        return view.getBackgroundTintMode();
    }

    public static float getElevation(android.view.View view) {
        return view.getElevation();
    }

    public static androidx.core.view.WindowInsetsCompat getRootWindowInsets(android.view.View view) {
        return androidx.core.view.WindowInsetsCompat$Api21ReflectionHolder.getRootWindowInsets(view);
    }

    public static String getTransitionName(android.view.View view) {
        return view.getTransitionName();
    }

    public static float getTranslationZ(android.view.View view) {
        return view.getTranslationZ();
    }

    public static float getZ(android.view.View view) {
        return view.getZ();
    }

    public static boolean hasNestedScrollingParent(android.view.View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean isImportantForAccessibility(android.view.View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean isNestedScrollingEnabled(android.view.View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void setBackgroundTintList(android.view.View view, android.content.res.ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void setBackgroundTintMode(android.view.View view, android.graphics.PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void setElevation(android.view.View view, float value) {
        view.setElevation(value);
    }

    public static void setNestedScrollingEnabled(android.view.View view, boolean flag) {
        view.setNestedScrollingEnabled(flag);
    }

    public static void setOnApplyWindowInsetsListener(android.view.View view, androidx.core.view.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value >= 30) {
            if (onApplyWindowInsetsListener != null) {
                androidx.core.view.ViewCompat$Api21Impl$1 item = new androidx.core.view.ViewCompat$Api21Impl$1(view, onApplyWindowInsetsListener);
                view.setOnApplyWindowInsetsListener((android.view.View.OnApplyWindowInsetsListener) item);
                return;
            }
            int value2 = androidx.core.R.id.tag_window_insets_animation_callback;
            Object object = view.getTag(value2);
            android.view.View.OnApplyWindowInsetsListener onApplyWindowInsetsListener2 = (android.view.View.OnApplyWindowInsetsListener) object;
            view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener2);
            return;
        }
        int value3 = androidx.core.R.id.tag_on_apply_window_listener;
        view.setTag(value3, (Object) onApplyWindowInsetsListener);
        if (onApplyWindowInsetsListener != null) {
            androidx.core.view.ViewCompat$Api21Impl$1 item2 = new androidx.core.view.ViewCompat$Api21Impl$1(view, onApplyWindowInsetsListener);
            view.setOnApplyWindowInsetsListener((android.view.View.OnApplyWindowInsetsListener) item2);
            return;
        }
        int value4 = androidx.core.R.id.tag_window_insets_animation_callback;
        Object object2 = view.getTag(value4);
        android.view.View.OnApplyWindowInsetsListener onApplyWindowInsetsListener3 = (android.view.View.OnApplyWindowInsetsListener) object2;
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener3);
    }

    public static void setTransitionName(android.view.View view, String text) {
        view.setTransitionName(text);
    }

    public static void setTranslationZ(android.view.View view, float value) {
        view.setTranslationZ(value);
    }

    public static void setZ(android.view.View view, float value) {
        view.setZ(value);
    }

    public static boolean startNestedScroll(android.view.View view, int value) {
        return view.startNestedScroll(value);
    }

    public static void stopNestedScroll(android.view.View view) {
        view.stopNestedScroll();
    }
}
