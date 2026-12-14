package androidx.core.widget;

/** NestedScrollView.java */
class NestedScrollView$DifferentialMotionFlingTargetImpl implements androidx.core.view.DifferentialMotionFlingTarget {
    final androidx.core.widget.NestedScrollView this$0;

    public NestedScrollView$DifferentialMotionFlingTargetImpl(androidx.core.widget.NestedScrollView nestedScrollView) {
        this.this$0 = nestedScrollView;
    }

    public float getScaledScrollFactor() {
        androidx.core.widget.NestedScrollView nestedScrollView = this.this$0;
        float value = nestedScrollView.getVerticalScrollFactorCompat();
        return -value;
    }

    public boolean startDifferentialMotionFling(float value) {
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 != 0) {
            this.stopDifferentialMotionFling();
            androidx.core.widget.NestedScrollView nestedScrollView = this.this$0;
            int value3 = (int) value;
            nestedScrollView.fling(value3);
            return true;
        }
        return false;
    }

    public void stopDifferentialMotionFling() {
        androidx.core.widget.NestedScrollView nestedScrollView = this.this$0;
        android.widget.OverScroller overScroller = androidx.core.widget.NestedScrollView.access$000(nestedScrollView);
        overScroller.abortAnimation();
    }
}
