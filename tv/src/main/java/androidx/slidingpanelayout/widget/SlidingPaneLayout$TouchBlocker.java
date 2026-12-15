package androidx.slidingpanelayout.widget;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$TouchBlocker extends FrameLayout {
    public SlidingPaneLayout$TouchBlocker(View view) {
        super(view.getContext());
        this.addView(view);
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
