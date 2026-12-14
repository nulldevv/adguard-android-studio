package androidx.core.widget;

/** ScrollerCompat.java */
public final class ScrollerCompat {
    android.widget.OverScroller mScroller;

    public ScrollerCompat(android.content.Context context, android.view.animation.Interpolator interpolator) {
        if (interpolator == null) {
            android.widget.OverScroller overScroller = new android.widget.OverScroller(context);
            this.mScroller = overScroller;
            return;
        }
        android.widget.OverScroller overScroller2 = new android.widget.OverScroller(context, interpolator);
        this.mScroller = overScroller2;
    }

    public static androidx.core.widget.ScrollerCompat create(android.content.Context context) {
        return androidx.core.widget.ScrollerCompat.create(context, (android.view.animation.Interpolator) null);
    }

    public static androidx.core.widget.ScrollerCompat create(android.content.Context context, android.view.animation.Interpolator interpolator) {
        return new androidx.core.widget.ScrollerCompat(context, interpolator);
    }

    public void abortAnimation() {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.abortAnimation();
    }

    public boolean computeScrollOffset() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.computeScrollOffset();
    }

    public void fling(int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.fling(value, value2, value3, value4, value5, value6, value7, value8);
    }

    public void fling(int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8, int value9, int value10) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.fling(value, value2, value3, value4, value5, value6, value7, value8, value9, value10);
    }

    public float getCurrVelocity() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.getCurrVelocity();
    }

    public int getCurrX() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.getCurrX();
    }

    public int getCurrY() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.getCurrY();
    }

    public int getFinalX() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.getFinalX();
    }

    public int getFinalY() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.getFinalY();
    }

    public boolean isFinished() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.isFinished();
    }

    public boolean isOverScrolled() {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.isOverScrolled();
    }

    public void notifyHorizontalEdgeReached(int value, int value2, int value3) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.notifyHorizontalEdgeReached(value, value2, value3);
    }

    public void notifyVerticalEdgeReached(int value, int value2, int value3) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.notifyVerticalEdgeReached(value, value2, value3);
    }

    public boolean springBack(int value, int value2, int value3, int value4, int value5, int value6) {
        android.widget.OverScroller overScroller = this.mScroller;
        return overScroller.springBack(value, value2, value3, value4, value5, value6);
    }

    public void startScroll(int value, int value2, int value3, int value4) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.startScroll(value, value2, value3, value4);
    }

    public void startScroll(int value, int value2, int value3, int value4, int value5) {
        android.widget.OverScroller overScroller = this.mScroller;
        overScroller.startScroll(value, value2, value3, value4, value5);
    }
}
