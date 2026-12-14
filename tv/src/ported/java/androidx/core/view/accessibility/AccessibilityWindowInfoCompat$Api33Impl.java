package androidx.core.view.accessibility;

/** AccessibilityWindowInfoCompat.java */
class AccessibilityWindowInfoCompat$Api33Impl {
    private AccessibilityWindowInfoCompat$Api33Impl() {}

    public static int getDisplayId(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo) {
        return accessibilityWindowInfo.getDisplayId();
    }

    public static void getRegionInScreen(android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo, android.graphics.Region region) {
        accessibilityWindowInfo.getRegionInScreen(region);
    }

    public static androidx.core.view.accessibility.AccessibilityNodeInfoCompat getRoot(Object object, int value) {
        android.view.accessibility.AccessibilityWindowInfo accessibilityWindowInfo = (android.view.accessibility.AccessibilityWindowInfo) object;
        android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo = accessibilityWindowInfo.getRoot(value);
        return androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance((Object) accessibilityNodeInfo);
    }
}
