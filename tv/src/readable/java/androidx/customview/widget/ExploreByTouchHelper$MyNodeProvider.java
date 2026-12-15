package androidx.customview.widget;

import android.os.Bundle;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;

/** ExploreByTouchHelper.java */
class ExploreByTouchHelper$MyNodeProvider extends AccessibilityNodeProviderCompat {
    final ExploreByTouchHelper this$0;

    public ExploreByTouchHelper$MyNodeProvider(ExploreByTouchHelper this$0) {
        this.this$0 = this$0;
    }

    public AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int number) {
        return AccessibilityNodeInfoCompat.obtain(this.this$0.obtainAccessibilityNodeInfo(number));
    }

    public AccessibilityNodeInfoCompat findFocus(int number) {
        if (number == 2) {
            number = this.this$0.mAccessibilityFocusedVirtualViewId;
        } else {
            number = this.this$0.mKeyboardFocusedVirtualViewId;
        }

        return number == Integer.MIN_VALUE ? null : this.createAccessibilityNodeInfo(number);
    }

    public boolean performAction(int number, int number2, Bundle bundle) {
        return this.this$0.performAction(number, number2, bundle);
    }
}
