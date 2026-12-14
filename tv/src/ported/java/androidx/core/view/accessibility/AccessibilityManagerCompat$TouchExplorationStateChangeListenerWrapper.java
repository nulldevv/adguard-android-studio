package androidx.core.view.accessibility;

/** AccessibilityManagerCompat.java */
final class AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper implements android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener {
    final androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener mListener;

    public AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper(androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener) {
        this.mListener = touchExplorationStateChangeListener;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper;
            if (flag) {
                androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper touchExplorationStateChangeListenerWrapper = (androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListenerWrapper) object;
                androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.mListener;
                androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener2 = touchExplorationStateChangeListenerWrapper.mListener;
                return touchExplorationStateChangeListener.equals((Object) touchExplorationStateChangeListener2);
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.mListener;
        return touchExplorationStateChangeListener.hashCode();
    }

    public void onTouchExplorationStateChanged(boolean flag) {
        androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.mListener;
        touchExplorationStateChangeListener.onTouchExplorationStateChanged(flag);
    }
}
