package androidx.customview.widget;

/** ExploreByTouchHelper.java */
class ExploreByTouchHelper$1 implements androidx.customview.widget.FocusStrategy$BoundsAdapter {
    public ExploreByTouchHelper$1() {}

    public void obtainBounds(androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, android.graphics.Rect rect) {
        accessibilityNodeInfoCompat.getBoundsInParent(rect);
    }

    public void obtainBounds(Object object, android.graphics.Rect rect) {
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) object;
        this.obtainBounds(accessibilityNodeInfoCompat, rect);
    }
}
