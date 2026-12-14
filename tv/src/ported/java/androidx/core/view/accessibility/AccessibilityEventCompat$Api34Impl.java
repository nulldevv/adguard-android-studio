package androidx.core.view.accessibility;

/** AccessibilityEventCompat.java */
class AccessibilityEventCompat$Api34Impl {
    private AccessibilityEventCompat$Api34Impl() {}

    public static boolean isAccessibilityDataSensitive(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.isAccessibilityDataSensitive();
    }

    public static void setAccessibilityDataSensitive(android.view.accessibility.AccessibilityEvent accessibilityEvent, boolean flag) {
        accessibilityEvent.setAccessibilityDataSensitive(flag);
    }
}
