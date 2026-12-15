package androidx.viewpager2.widget;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import androidx.viewpager2.widget.ViewPager2$AccessibilityProvider;

/** ViewPager2.java */
class ViewPager2$BasicAccessibilityProvider extends ViewPager2$AccessibilityProvider {
    final ViewPager2 this$0;

    public ViewPager2$BasicAccessibilityProvider(ViewPager2 this$0) {
        super(this$0, null);
        this.this$0 = this$0;
    }

    public boolean handlesLmPerformAccessibilityAction(int number) {
        boolean flag = (number == 8192 || number == 4096) && !this.this$0.isUserInputEnabled();

        return flag;
    }

    public boolean handlesRvGetAccessibilityClassName() {
        return true;
    }

    public void onLmInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!this.this$0.isUserInputEnabled()) {
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfoCompat.setScrollable(false);
        }
    }

    public boolean onLmPerformAccessibilityAction(int number) {
        if (this.handlesLmPerformAccessibilityAction(number)) {
            return false;
        } else {
            throw new IllegalStateException();
        }
    }

    public CharSequence onRvGetAccessibilityClassName() {
        if (this.handlesRvGetAccessibilityClassName()) {
            return "androidx.viewpager.widget.ViewPager";
        } else {
            throw new IllegalStateException();
        }
    }
}
