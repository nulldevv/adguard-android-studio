package androidx.recyclerview.widget;

/** LinearSmoothScroller.java */
public class LinearSmoothScroller extends androidx.recyclerview.widget.RecyclerView$SmoothScroller {
    private static final boolean DEBUG = false;
    private static final float MILLISECONDS_PER_INCH = 25.0f;
    public static final int SNAP_TO_ANY = 0;
    public static final int SNAP_TO_END = 1;
    public static final int SNAP_TO_START = -1;
    private static final float TARGET_SEEK_EXTRA_SCROLL_RATIO = 1.2f;
    private static final int TARGET_SEEK_SCROLL_DISTANCE_PX = 10000;
    protected final android.view.animation.DecelerateInterpolator mDecelerateInterpolator;
    private final android.util.DisplayMetrics mDisplayMetrics;
    private boolean mHasCalculatedMillisPerPixel;
    protected int mInterimTargetDx;
    protected int mInterimTargetDy;
    protected final android.view.animation.LinearInterpolator mLinearInterpolator;
    private float mMillisPerPixel;
    protected android.graphics.PointF mTargetVector;

    public LinearSmoothScroller(android.content.Context context) {
        super();
        android.view.animation.LinearInterpolator linearInterpolator = new android.view.animation.LinearInterpolator();
        this.mLinearInterpolator = linearInterpolator;
        android.view.animation.DecelerateInterpolator decelerateInterpolator = new android.view.animation.DecelerateInterpolator();
        this.mDecelerateInterpolator = decelerateInterpolator;
        this.mHasCalculatedMillisPerPixel = false;
        this.mInterimTargetDx = 0;
        this.mInterimTargetDy = 0;
        android.content.res.Resources resources = context.getResources();
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        this.mDisplayMetrics = displayMetrics;
    }

    private int clampApplyScroll(int value, int value2) {
        int value3 = (value - value2);
        int value4 = (value * value3);
        if (value4 > 0) {
            return value3;
        }
        return 0;
    }

    private float getSpeedPerPixel() {
        boolean flag = this.mHasCalculatedMillisPerPixel;
        if (flag) {
            return this.mMillisPerPixel;
        }
        android.util.DisplayMetrics displayMetrics = this.mDisplayMetrics;
        float value = this.calculateSpeedPerPixel(displayMetrics);
        this.mMillisPerPixel = value;
        this.mHasCalculatedMillisPerPixel = true;
        return this.mMillisPerPixel;
    }

    public int calculateDtToFit(int value, int value2, int value3, int value4, int value5) {
        if (value5 == -1) {
            return (value3 - value);
        }
        if (value5 == 0) {
            int value6 = (value3 - value);
            if (value6 <= 0) {
                int value7 = (value4 - value2);
                if (value7 >= 0) {
                    return 0;
                }
                return value7;
            }
            return value6;
        }
        if (value5 != 1) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            throw illegalArgumentException;
        }
        return (value4 - value2);
    }

    public int calculateDxToMakeVisible(android.view.View view, int value) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.getLayoutManager();
        if (layoutManager == null) {
            return 0;
        }
        boolean flag = layoutManager.canScrollHorizontally();
        if (flag) {
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
            int value2 = layoutManager.getDecoratedLeft(view);
            int value3 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            int value4 = (value2 - value3);
            int value5 = layoutManager.getDecoratedRight(view);
            int value6 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            int value7 = (value5 + value6);
            int value8 = layoutManager.getPaddingLeft();
            int value9 = layoutManager.getWidth();
            int value10 = layoutManager.getPaddingRight();
            int value11 = (value9 - value10);
            return this.calculateDtToFit(value4, value7, value8, value11, value);
        }
        return 0;
    }

    public int calculateDyToMakeVisible(android.view.View view, int value) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.getLayoutManager();
        if (layoutManager == null) {
            return 0;
        }
        boolean flag = layoutManager.canScrollVertically();
        if (flag) {
            android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
            int value2 = layoutManager.getDecoratedTop(view);
            int value3 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
            int value4 = (value2 - value3);
            int value5 = layoutManager.getDecoratedBottom(view);
            int value6 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            int value7 = (value5 + value6);
            int value8 = layoutManager.getPaddingTop();
            int value9 = layoutManager.getHeight();
            int value10 = layoutManager.getPaddingBottom();
            int value11 = (value9 - value10);
            return this.calculateDtToFit(value4, value7, value8, value11, value);
        }
        return 0;
    }

    public float calculateSpeedPerPixel(android.util.DisplayMetrics displayMetrics) {
        int value = displayMetrics.densityDpi;
        float value2 = (float) value;
        return (25.0f / value2);
    }

    public int calculateTimeForDeceleration(int value) {
        int value2 = this.calculateTimeForScrolling(value);
        double value3 = (double) value2;
        double value4 = (value3 / 0.3356d);
        double value5 = Math.ceil(value4);
        return (int) value5;
    }

    public int calculateTimeForScrolling(int value) {
        int value2 = Math.abs(value);
        float value3 = (float) value2;
        float value4 = this.getSpeedPerPixel();
        float value5 = (value3 * value4);
        double value6 = (double) value5;
        double value7 = Math.ceil(value6);
        return (int) value7;
    }

    public int getHorizontalSnapPreference() {
        android.graphics.PointF pointF = this.mTargetVector;
        if (pointF == null) {
            return 0;
        }
        float value = pointF.x;
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 != 0) {
            int value3 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
            if (value3 <= 0) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public int getVerticalSnapPreference() {
        android.graphics.PointF pointF = this.mTargetVector;
        if (pointF == null) {
            return 0;
        }
        float value = pointF.y;
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 != 0) {
            int value3 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
            if (value3 <= 0) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public void onSeekTargetStep(int value, int value2, androidx.recyclerview.widget.RecyclerView$State state, androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action action) {
        int value3 = this.getChildCount();
        if (value3 != 0) {
            int value4 = this.mInterimTargetDx;
            int value5 = this.clampApplyScroll(value4, value);
            this.mInterimTargetDx = value5;
            int value6 = this.mInterimTargetDy;
            int value7 = this.clampApplyScroll(value6, value2);
            this.mInterimTargetDy = value7;
            int value8 = this.mInterimTargetDx;
            if (value8 != 0) {
                return;
            }
            if (value7 != 0) {
                return;
            }
            this.updateActionForInterimTarget(action);
            return;
        }
        this.stop();
    }

    public void onStart() {

    }

    public void onStop() {
        this.mInterimTargetDy = 0;
        this.mInterimTargetDx = 0;
        this.mTargetVector = null;
    }

    public void onTargetFound(android.view.View view, androidx.recyclerview.widget.RecyclerView$State state, androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action action) {
        int value = this.getHorizontalSnapPreference();
        int value2 = this.calculateDxToMakeVisible(view, value);
        int value3 = this.getVerticalSnapPreference();
        int value4 = this.calculateDyToMakeVisible(view, value3);
        int value5 = (value2 * value2);
        int value6 = (value4 * value4);
        int value7 = (value5 + value6);
        double value8 = (double) value7;
        double value9 = Math.sqrt(value8);
        int value10 = (int) value9;
        int value11 = this.calculateTimeForDeceleration(value10);
        if (value11 <= 0) {
            return;
        }
        int value12 = -value2;
        int value13 = -value4;
        android.view.animation.DecelerateInterpolator decelerateInterpolator = this.mDecelerateInterpolator;
        action.update(value12, value13, value11, (android.view.animation.Interpolator) decelerateInterpolator);
    }

    public void updateActionForInterimTarget(androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action action) {
        int value = this.getTargetPosition();
        android.graphics.PointF pointF = this.computeScrollVectorForPosition(value);
        if (pointF == null) {
            int value2 = this.getTargetPosition();
            action.jumpTo(value2);
            this.stop();
            return;
        }
        float value3 = pointF.x;
        int value4 = (value3 == 0.0f ? 0 : value3 > 0.0f ? 1 : -1);
        if (value4 != 0) {
            this.normalize(pointF);
            this.mTargetVector = pointF;
            float value5 = pointF.x;
            float value6 = (value5 * 10000.0f);
            int value7 = (int) value6;
            this.mInterimTargetDx = value7;
            float value8 = pointF.y;
            float value9 = (value8 * 10000.0f);
            int value10 = (int) value9;
            this.mInterimTargetDy = value10;
            int value11 = this.calculateTimeForScrolling(10000);
            int value12 = this.mInterimTargetDx;
            float value13 = (float) value12;
            float value14 = (value13 * 1.2000000476837158f);
            int value15 = (int) value14;
            int value16 = this.mInterimTargetDy;
            float value17 = (float) value16;
            float value18 = (value17 * 1.2000000476837158f);
            int value19 = (int) value18;
            float value20 = (float) value11;
            float value21 = (value20 * 1.2000000476837158f);
            int value22 = (int) value21;
            android.view.animation.LinearInterpolator linearInterpolator = this.mLinearInterpolator;
            action.update(value15, value19, value22, (android.view.animation.Interpolator) linearInterpolator);
            return;
        }
        float value23 = pointF.y;
        int value24 = (value23 == 0.0f ? 0 : value23 > 0.0f ? 1 : -1);
        if (value24 != 0) {
            this.normalize(pointF);
            this.mTargetVector = pointF;
            float value25 = pointF.x;
            float value26 = (value25 * 10000.0f);
            int value27 = (int) value26;
            this.mInterimTargetDx = value27;
            float value28 = pointF.y;
            float value29 = (value28 * 10000.0f);
            int value30 = (int) value29;
            this.mInterimTargetDy = value30;
            int value31 = this.calculateTimeForScrolling(10000);
            int value32 = this.mInterimTargetDx;
            float value33 = (float) value32;
            float value34 = (value33 * 1.2000000476837158f);
            int value35 = (int) value34;
            int value36 = this.mInterimTargetDy;
            float value37 = (float) value36;
            float value38 = (value37 * 1.2000000476837158f);
            int value39 = (int) value38;
            float value40 = (float) value31;
            float value41 = (value40 * 1.2000000476837158f);
            int value42 = (int) value41;
            android.view.animation.LinearInterpolator linearInterpolator2 = this.mLinearInterpolator;
            action.update(value35, value39, value42, (android.view.animation.Interpolator) linearInterpolator2);
            return;
        }
        int value43 = this.getTargetPosition();
        action.jumpTo(value43);
        this.stop();
    }
}
