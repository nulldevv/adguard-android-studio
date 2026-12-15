package androidx.viewpager.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** ViewPager.java */
class ViewPager$MyAccessibilityDelegate extends AccessibilityDelegateCompat {
    final ViewPager this$0;

    public ViewPager$MyAccessibilityDelegate(ViewPager this$0) {
        this.this$0 = this$0;
    }

    private boolean canScroll() {
        PagerAdapter pagerAdapter = this.this$0.mAdapter;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            boolean flag = true;
            if (count > 1) {
                return flag;
            }
        }

        return false;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(ViewPager.class.getName());
        accessibilityEvent.setScrollable(this.canScroll());
        if (accessibilityEvent.getEventType() == 4096) {
            PagerAdapter pagerAdapter = this.this$0.mAdapter;
            if (pagerAdapter != null) {
                accessibilityEvent.setItemCount(pagerAdapter.getCount());
                accessibilityEvent.setFromIndex(this.this$0.mCurItem);
                accessibilityEvent.setToIndex(this.this$0.mCurItem);
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
        accessibilityNodeInfoCompat.setScrollable(this.canScroll());
        if (this.this$0.canScrollHorizontally(1)) {
            accessibilityNodeInfoCompat.addAction(4096);
        }

        if (this.this$0.canScrollHorizontally(-1)) {
            accessibilityNodeInfoCompat.addAction(8192);
        }
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        if (super.performAccessibilityAction(view, number, bundle)) {
            return true;
        } else if (number != 4096) {
            if (number != 8192) {
                return false;
            } else if (this.this$0.canScrollHorizontally(-1)) {
                ViewPager viewPager = this.this$0;
                viewPager.setCurrentItem(viewPager.mCurItem - 1);
                return true;
            } else {
                return false;
            }
        } else if (this.this$0.canScrollHorizontally(1)) {
            ViewPager viewPager2 = this.this$0;
            viewPager2.setCurrentItem(viewPager2.mCurItem + 1);
            return true;
        } else {
            return false;
        }
    }
}
