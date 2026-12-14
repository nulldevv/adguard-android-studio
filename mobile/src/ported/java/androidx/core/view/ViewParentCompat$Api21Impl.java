package androidx.core.view;

/** ViewParentCompat.java */
class ViewParentCompat$Api21Impl {
    private ViewParentCompat$Api21Impl() {}

    public static boolean onNestedFling(android.view.ViewParent viewParent, android.view.View view, float value, float value2, boolean flag) {
        return viewParent.onNestedFling(view, value, value2, flag);
    }

    public static boolean onNestedPreFling(android.view.ViewParent viewParent, android.view.View view, float value, float value2) {
        return viewParent.onNestedPreFling(view, value, value2);
    }

    public static void onNestedPreScroll(android.view.ViewParent viewParent, android.view.View view, int value, int value2, int[] array) {
        viewParent.onNestedPreScroll(view, value, value2, array);
    }

    public static void onNestedScroll(android.view.ViewParent viewParent, android.view.View view, int value, int value2, int value3, int value4) {
        viewParent.onNestedScroll(view, value, value2, value3, value4);
    }

    public static void onNestedScrollAccepted(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int value) {
        viewParent.onNestedScrollAccepted(view, view2, value);
    }

    public static boolean onStartNestedScroll(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int value) {
        return viewParent.onStartNestedScroll(view, view2, value);
    }

    public static void onStopNestedScroll(android.view.ViewParent viewParent, android.view.View view) {
        viewParent.onStopNestedScroll(view);
    }
}
