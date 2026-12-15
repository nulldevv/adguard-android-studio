package androidx.viewpager2.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/** ViewPager2.java */
class ViewPager2$RecyclerViewImpl extends RecyclerView {
    final ViewPager2 this$0;

    public ViewPager2$RecyclerViewImpl(ViewPager2 this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public CharSequence getAccessibilityClassName() {
        return this.this$0.mAccessibilityProvider.handlesRvGetAccessibilityClassName()
            ? this.this$0.mAccessibilityProvider.onRvGetAccessibilityClassName()
            : super.getAccessibilityClassName();
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setFromIndex(this.this$0.mCurrentItem);
        accessibilityEvent.setToIndex(this.this$0.mCurrentItem);
        this.this$0.mAccessibilityProvider.onRvInitializeAccessibilityEvent(accessibilityEvent);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean flag = this.this$0.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent);

        return flag;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean flag = this.this$0.isUserInputEnabled() && super.onTouchEvent(motionEvent);

        return flag;
    }
}
