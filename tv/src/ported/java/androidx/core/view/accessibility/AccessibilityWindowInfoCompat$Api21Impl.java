package androidx.core.view.accessibility;

/** AccessibilityWindowInfoCompat.java */
class AccessibilityWindowInfoCompat$Api21Impl {
    private AccessibilityWindowInfoCompat$Api21Impl() {}

    public static void getBoundsInScreen(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo, android.graphics.Rect rect) {
        accessibilityWindowInfo.getBoundsInScreen(rect);
    }

    public static android.view.accessibility.AccessibilityWindowInfo getChild(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo, int value) {
        return accessibilityWindowInfo.getChild(value);
    }

    public static int getChildCount(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getChildCount();
    }

    public static int getId(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getId();
    }

    public static int getLayer(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getLayer();
    }

    public static android.view.accessibility.AccessibilityWindowInfo getParent(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getParent();
    }

    public static android.view.accessibility.AccessibilityNodeInfo getRoot(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getRoot();
    }

    public static int getType(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getType();
    }

    public static boolean isAccessibilityFocused(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.isAccessibilityFocused();
    }

    public static boolean isActive(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.isActive();
    }

    public static boolean isFocused(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.isFocused();
    }

    public static android.view.accessibility.AccessibilityWindowInfo obtain() {
        return android.view.accessibility.AccessibilityWindowInfo.obtain();
    }

    public static android.view.accessibility.AccessibilityWindowInfo obtain(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return android.view.accessibility.AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
    }
}
