package androidx.core.view.accessibility;

/** AccessibilityManagerCompat.java */
public final class AccessibilityManagerCompat {
    private AccessibilityManagerCompat() {}

    public static boolean addAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager accessibilityManager, androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener) {
        if (accessibilityStateChangeListener != null) {
            androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper accessibilityStateChangeListenerWrapper = new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper(accessibilityStateChangeListener);
            return accessibilityManager.addAccessibilityStateChangeListener((android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener) accessibilityStateChangeListenerWrapper);
        }
        return false;
    }

    public static boolean addTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager accessibilityManager, androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener) {
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper touchExplorationStateChangeListenerWrapper = new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper(touchExplorationStateChangeListener);
        return accessibilityManager.addTouchExplorationStateChangeListener((android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener) touchExplorationStateChangeListenerWrapper);
    }

    public static java.util.List getEnabledAccessibilityServiceList(android.view.accessibility.AccessibilityManager accessibilityManager, int value) {
        return accessibilityManager.getEnabledAccessibilityServiceList(value);
    }

    public static java.util.List getInstalledAccessibilityServiceList(android.view.accessibility.AccessibilityManager accessibilityManager) {
        return accessibilityManager.getInstalledAccessibilityServiceList();
    }

    public static boolean isRequestFromAccessibilityTool(android.view.accessibility.AccessibilityManager accessibilityManager) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 34) {
            return true;
        }
        return androidx.core.view.accessibility.AccessibilityManagerCompat$Api34Impl.isRequestFromAccessibilityTool(accessibilityManager);
    }

    public static boolean isTouchExplorationEnabled(android.view.accessibility.AccessibilityManager accessibilityManager) {
        return accessibilityManager.isTouchExplorationEnabled();
    }

    public static boolean removeAccessibilityStateChangeListener(android.view.accessibility.AccessibilityManager accessibilityManager, androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener) {
        if (accessibilityStateChangeListener != null) {
            androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper accessibilityStateChangeListenerWrapper = new androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper(accessibilityStateChangeListener);
            return accessibilityManager.removeAccessibilityStateChangeListener((android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener) accessibilityStateChangeListenerWrapper);
        }
        return false;
    }

    public static boolean removeTouchExplorationStateChangeListener(android.view.accessibility.AccessibilityManager accessibilityManager, androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener) {
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper touchExplorationStateChangeListenerWrapper = new androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper(touchExplorationStateChangeListener);
        return accessibilityManager.removeTouchExplorationStateChangeListener((android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener) touchExplorationStateChangeListenerWrapper);
    }
}
