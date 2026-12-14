package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$SmoothScroller */
public abstract class RecyclerView$SmoothScroller {
    /** Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public Object mLayoutManager;
    public boolean mPendingInitialRun;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    /** Landroidx/recyclerview/widget/RecyclerView$SmoothScroller$Action; */
    public Object mRecyclingAction;
    public boolean mRunning;
    public boolean mStarted;
    public int mTargetPosition;
    /** Landroid/view/View; */
    public Object mTargetView;

    /** onSeekTargetStep(IILandroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$SmoothScroller$Action;)V */
    public abstract void onSeekTargetStep(int arg1, int arg2, Object arg3, Object arg4);

    /** onStart()V */
    public abstract void onStart();

    /** onStop()V */
    public abstract void onStop();

    /** onTargetFound(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$SmoothScroller$Action;)V */
    public abstract void onTargetFound(Object arg1, Object arg2, Object arg3);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition = i0;
        o0 = api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action) o0).$init(i1, i1);
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction = o0;
        return;
    }

    /** computeScrollVectorForPosition(I)Landroid/graphics/PointF; */
    public static Object computeScrollVectorForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).getLayoutManager();
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.class);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) o0).computeScrollVectorForPosition(arg1);
                    return oA1;
                case 2:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "You should override computeScrollVectorForPosition when the LayoutManager does not implement ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.class;
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    o0 = "RecyclerView";
                    api.io.sentry.android.core.w0.f(o0, oA1);
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findViewByPosition(I)Landroid/view/View; */
    public static Object findViewByPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mLayout;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).findViewByPosition(arg1);
        return oA1;
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mLayout;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
        return i0;
    }

    /** getChildPosition(Landroid/view/View;)I */
    public static int getChildPosition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getChildLayoutPosition(arg1);
        return iA1;
    }

    /** getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public static Object getLayoutManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mLayoutManager;
        return o0;
    }

    /** getTargetPosition()I */
    public static int getTargetPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition;
        return i0;
    }

    /** instantScrollToPosition(I)V */
    public static void instantScrollToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).scrollToPosition(arg1);
        return;
    }

    /** isPendingInitialRun()Z */
    public static int isPendingInitialRun(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun;
        return i0;
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning;
        return i0;
    }

    /** normalize(Landroid/graphics/PointF;)V */
    public static void normalize(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i0));
        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        ((api.android.graphics.PointF) arg1).x = Float.intBitsToFloat(i1);
        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        ((api.android.graphics.PointF) arg1).y = Float.intBitsToFloat(i1);
        return;
    }

    /** onAnimation(II)V */
    public static void onAnimation(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition;
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).stop();
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView;
                    if (o1 != null) { block = 10; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mLayoutManager;
                    if (o1 == null) { block = 10; continue; }
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).computeScrollVectorForPosition(i1);
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i4 = 0;
                    o4 = null;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i3)));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i1)));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).scrollStep(i3, i1, o2);
                case 10:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun = i1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView;
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).getChildPosition(o1);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition;
                    if (i1 != i3) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).onTargetFound(o1, o2, o3);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action) o1).runIfNecessary(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).stop();
                    block = 14; continue;
                case 13:
                    o1 = "RecyclerView";
                    o3 = "Passed over target position while smooth scrolling.";
                    api.io.sentry.android.core.w0.d(o1, o3);
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView = o2;
                case 14:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning;
                    if (i1 == 0) { block = 18; continue; }
                case 15:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).onSeekTargetStep(arg1, arg2, o1, o2);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action) oA1).hasJumpTarget();
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclingAction;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action) oA2).runIfNecessary(o0);
                    if (arg1 == 0) { block = 18; continue; }
                case 16:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning;
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) oA1).postOnAnimation();
                case 18:
                    return;
            }
        }
    }

    /** onChildAttachedToWindow(Landroid/view/View;)V */
    public static void onChildAttachedToWindow(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).getChildPosition(arg1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).getTargetPosition();
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setTargetPosition(I)V */
    public static void setTargetPosition(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition = arg1;
        return;
    }

    /** start(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V */
    public static void start(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).stop();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mStarted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "An instance of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " was started more than once. Each instance of";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " is intended to only be used once. You should create a new instance for each use.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "RecyclerView";
                    api.io.sentry.android.core.w0.f(o1, o0);
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mLayoutManager = arg2;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition;
                    i0 = -1;
                    if (iA2 == i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mTargetPosition = iA2;
                    iA1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun = iA1;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).getTargetPosition();
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).findViewByPosition(iA2);
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView = arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).onStart();
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) arg2).postOnAnimation();
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mStarted = iA1;
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Invalid target position";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRunning = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).onStop();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mState;
                    i2 = -1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o1).mTargetPosition = i2;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetView = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mTargetPosition = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mPendingInitialRun = i0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mLayoutManager;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onSmoothScrollerStopped(self);
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mLayoutManager = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) self).mRecyclerView = o1;
                    return;
            }
        }
    }
}
