package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$SmoothScroller$Action {
    public static final int UNDEFINED_DURATION = -2147483648;
    private boolean mChanged;
    private int mConsecutiveUpdates;
    private int mDuration;
    private int mDx;
    private int mDy;
    private android.view.animation.Interpolator mInterpolator;
    private int mJumpToPosition;

    public RecyclerView$SmoothScroller$Action(int value, int value2) {
        this(value, value2, -2147483648, (android.view.animation.Interpolator) null);
    }

    public RecyclerView$SmoothScroller$Action(int value, int value2, int value3) {
        this(value, value2, value3, (android.view.animation.Interpolator) null);
    }

    public RecyclerView$SmoothScroller$Action(int value, int value2, int value3, android.view.animation.Interpolator interpolator) {
        this.mJumpToPosition = -1;
        this.mChanged = false;
        this.mConsecutiveUpdates = 0;
        this.mDx = value;
        this.mDy = value2;
        this.mDuration = value3;
        this.mInterpolator = interpolator;
    }

    private void validate() {
        android.view.animation.Interpolator interpolator = this.mInterpolator;
        if (interpolator == null) {
            int value = this.mDuration;
            if (value < 1) {
                IllegalStateException illegalStateException = new IllegalStateException("Scroll duration must be a positive number");
                throw illegalStateException;
            }
            return;
        }
        int value2 = this.mDuration;
        if (value2 < 1) {
            IllegalStateException illegalStateException2 = new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            throw illegalStateException2;
        }
        int value3 = this.mDuration;
        if (value3 < 1) {
            IllegalStateException illegalStateException3 = new IllegalStateException("Scroll duration must be a positive number");
            throw illegalStateException3;
        }
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getDx() {
        return this.mDx;
    }

    public int getDy() {
        return this.mDy;
    }

    public android.view.animation.Interpolator getInterpolator() {
        return this.mInterpolator;
    }

    public boolean hasJumpTarget() {
        int value = this.mJumpToPosition;
        if (value < 0) {
            return false;
        }
        return true;
    }

    public void jumpTo(int value) {
        this.mJumpToPosition = value;
    }

    public void runIfNecessary(androidx.recyclerview.widget.RecyclerView recyclerView) {
        int value = this.mJumpToPosition;
        if (value < 0) {
            boolean flag = this.mChanged;
            if (!flag) {
                this.mConsecutiveUpdates = 0;
                return;
            }
            this.validate();
            androidx.recyclerview.widget.RecyclerView$ViewFlinger viewFlinger = recyclerView.mViewFlinger;
            int value2 = this.mDx;
            int value3 = this.mDy;
            int value4 = this.mDuration;
            android.view.animation.Interpolator interpolator = this.mInterpolator;
            viewFlinger.smoothScrollBy(value2, value3, value4, interpolator);
            int value5 = this.mConsecutiveUpdates;
            int value6 = (value5 + 1);
            this.mConsecutiveUpdates = value6;
            if (value6 <= 10) {
                this.mChanged = false;
                return;
            }
            io.sentry.android.core.w0.d("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            this.mChanged = false;
            return;
        }
        this.mJumpToPosition = -1;
        recyclerView.jumpToPositionForSmoothScroller(value);
        this.mChanged = false;
    }

    public void setDuration(int value) {
        this.mChanged = true;
        this.mDuration = value;
    }

    public void setDx(int value) {
        this.mChanged = true;
        this.mDx = value;
    }

    public void setDy(int value) {
        this.mChanged = true;
        this.mDy = value;
    }

    public void setInterpolator(android.view.animation.Interpolator interpolator) {
        this.mChanged = true;
        this.mInterpolator = interpolator;
    }

    public void update(int value, int value2, int value3, android.view.animation.Interpolator interpolator) {
        this.mDx = value;
        this.mDy = value2;
        this.mDuration = value3;
        this.mInterpolator = interpolator;
        this.mChanged = true;
    }
}
