package androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java */
class AccessibilityNodeInfoCompat$Api34Impl {
    private AccessibilityNodeInfoCompat$Api34Impl() {}

    public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction getActionScrollInDirection() {
        return android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static void getBoundsInWindow(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, android.graphics.Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence getContainerTitle(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static long getMinDurationBetweenContentChangeMillis(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        java.time.Duration duration = accessibilityNodeInfo.getMinDurationBetweenContentChanges();
        return duration.toMillis();
    }

    public static boolean hasRequestInitialAccessibilityFocus(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
    }

    public static boolean isAccessibilityDataSensitive(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void setAccessibilityDataSensitive(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, boolean flag) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(flag);
    }

    public static void setBoundsInWindow(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, android.graphics.Rect rect) {
        accessibilityNodeInfo.setBoundsInWindow(rect);
    }

    public static void setContainerTitle(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setContainerTitle(charSequence);
    }

    public static void setMinDurationBetweenContentChangeMillis(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, long value) {
        java.time.Duration duration = java.time.Duration.ofMillis(value);
        accessibilityNodeInfo.setMinDurationBetweenContentChanges(duration);
    }

    public static void setQueryFromAppProcessEnabled(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, android.view.View view, boolean flag) {
        accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, flag);
    }

    public static void setRequestInitialAccessibilityFocus(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo, boolean flag) {
        accessibilityNodeInfo.setRequestInitialAccessibilityFocus(flag);
    }
}
