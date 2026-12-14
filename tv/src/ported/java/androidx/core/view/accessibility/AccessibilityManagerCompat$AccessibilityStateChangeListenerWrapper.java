package androidx.core.view.accessibility;

/** AccessibilityManagerCompat.java */
class AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper implements android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener {
    androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener mListener;

    public AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper(androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener) {
        this.mListener = accessibilityStateChangeListener;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper;
            if (flag) {
                androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper accessibilityStateChangeListenerWrapper = (androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListenerWrapper) object;
                androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener = this.mListener;
                androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener2 = accessibilityStateChangeListenerWrapper.mListener;
                return accessibilityStateChangeListener.equals((Object) accessibilityStateChangeListener2);
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener = this.mListener;
        return accessibilityStateChangeListener.hashCode();
    }

    public void onAccessibilityStateChanged(boolean flag) {
        androidx.core.view.accessibility.AccessibilityManagerCompat$AccessibilityStateChangeListener accessibilityStateChangeListener = this.mListener;
        accessibilityStateChangeListener.onAccessibilityStateChanged(flag);
    }
}
