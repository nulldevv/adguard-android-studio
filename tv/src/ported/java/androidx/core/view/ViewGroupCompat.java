package androidx.core.view;

/** ViewGroupCompat.java */
public final class ViewGroupCompat {
    public static final int LAYOUT_MODE_CLIP_BOUNDS = 0;
    public static final int LAYOUT_MODE_OPTICAL_BOUNDS = 1;

    private ViewGroupCompat() {}

    public static int getLayoutMode(android.view.ViewGroup viewGroup) {
        return viewGroup.getLayoutMode();
    }

    public static int getNestedScrollAxes(android.view.ViewGroup viewGroup) {
        return androidx.core.view.ViewGroupCompat$Api21Impl.getNestedScrollAxes(viewGroup);
    }

    public static boolean isTransitionGroup(android.view.ViewGroup viewGroup) {
        return androidx.core.view.ViewGroupCompat$Api21Impl.isTransitionGroup(viewGroup);
    }

    public static boolean onRequestSendAccessibilityEvent(android.view.ViewGroup viewGroup, android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        return viewGroup.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public static void setLayoutMode(android.view.ViewGroup viewGroup, int value) {
        viewGroup.setLayoutMode(value);
    }

    public static void setMotionEventSplittingEnabled(android.view.ViewGroup viewGroup, boolean flag) {
        viewGroup.setMotionEventSplittingEnabled(flag);
    }

    public static void setTransitionGroup(android.view.ViewGroup viewGroup, boolean flag) {
        androidx.core.view.ViewGroupCompat$Api21Impl.setTransitionGroup(viewGroup, flag);
    }
}
