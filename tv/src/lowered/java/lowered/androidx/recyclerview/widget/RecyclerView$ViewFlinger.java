package lowered.androidx.recyclerview.widget;

/** RecyclerView.java (androidx.recyclerview.widget.RecyclerView$ViewFlinger) */
public final class RecyclerView$ViewFlinger {
    public boolean mEatRunOnAnimationRequest;
    /** Landroid/view/animation/Interpolator; */
    public Object mInterpolator;
    public int mLastFlingX;
    public int mLastFlingY;
    /** Landroid/widget/OverScroller; */
    public Object mOverScroller;
    public boolean mReSchedulePostAnimationCallback;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.recyclerview.widget.RecyclerView.sQuinticInterpolator;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mInterpolator = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mEatRunOnAnimationRequest = i1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mReSchedulePostAnimationCallback = i1;
        o1 = api.android.widget.OverScroller.$allocate();
        arg1 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.OverScroller) o1).$init(arg1, o0);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller = o1;
        return;
    }

    /** computeScrollDuration(IIII)I */
    public static int computeScrollDuration(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long lA1 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Math.abs(arg1);
                    i1 = api.java.lang.Math.abs(arg2);
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    i2 = 1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    arg3 = arg3 * arg3;
                    arg4 = arg4 * arg4;
                    arg3 = arg3 + arg4;
                    lA3 = Double.doubleToRawLongBits((double) arg3);
                    lA3 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(lA3)));
                    arg3 = (int) Double.longBitsToDouble(lA3);
                    arg1 = arg1 * arg1;
                    arg2 = arg2 * arg2;
                    arg1 = arg1 + arg2;
                    lA1 = Double.doubleToRawLongBits((double) arg1);
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(lA1)));
                    arg1 = (int) Double.longBitsToDouble(lA1);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.android.view.View) oA2).getWidth();
                    block = 6; continue;
                case 5:
                    arg2 = ((api.android.view.View) oA2).getHeight();
                case 6:
                    arg4 = arg2 / 2;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i3 = 0x3f800000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i3));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(arg1)));
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    arg1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).distanceInfluenceForSnapDuration(Float.intBitsToFloat(arg1)));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg4));
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) + Float.intBitsToFloat(arg1));
                    if (arg3 <= 0) { block = 8; continue; }
                case 7:
                    arg1 = Float.floatToRawIntBits((float) arg3);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(arg4)));
                    arg2 = 0x447a0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
                    arg1 = arg1 * 4;
                    block = 12; continue;
                case 8:
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    arg1 = Float.floatToRawIntBits((float) i0);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i3));
                    arg2 = 0x43960000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                case 12:
                    arg2 = 2000;
                    arg1 = api.java.lang.Math.min(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** distanceInfluenceForSnapDuration(F)F */
    public static float distanceInfluenceForSnapDuration(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        i0 = 0x3f000000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        i0 = 0x3ef1463b;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** internalPostOnAnimation()V */
    public static void internalPostOnAnimation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
        ((api.android.view.View) o0).removeCallbacks(self);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
        api.androidx.core.view.ViewCompat.postOnAnimation(o0, self);
        return;
    }

    /** fling(II)V */
    public static void fling(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
                    i1 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).setScrollState(i1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mLastFlingY = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mLastFlingX = i0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mInterpolator;
                    o1 = api.androidx.recyclerview.widget.RecyclerView.sQuinticInterpolator;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mInterpolator = o1;
                    o0 = api.android.widget.OverScroller.$allocate();
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
                    o2 = ((api.android.view.View) o2).getContext();
                    ((api.android.widget.OverScroller) o0).$init(o2, o1);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller = o0;
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller;
                    i10 = -2147483648;
                    i11 = 0x7fffffff;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = -2147483648;
                    i9 = 0x7fffffff;
                    i6 = arg1;
                    i7 = arg2;
                    ((api.android.widget.OverScroller) o3).fling(i4, i5, i6, i7, i8, i9, i10, i11);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).postOnAnimation();
                    return;
            }
        }
    }

    /** postOnAnimation()V */
    public static void postOnAnimation(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mEatRunOnAnimationRequest;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mReSchedulePostAnimationCallback = i0;
                    block = 3; continue;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).internalPostOnAnimation();
                case 3:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o9 = null, o10 = null, o11 = null, o14 = null, o19 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mLayout;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).stop();
                    return;
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mReSchedulePostAnimationCallback = i2;
                    i3 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mEatRunOnAnimationRequest = i3;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).consumePendingUpdateOperations();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mOverScroller;
                    i4 = ((api.android.widget.OverScroller) o1).computeScrollOffset();
                    if (i4 == 0) { block = 58; continue; }
                case 3:
                    i4 = ((api.android.widget.OverScroller) o1).getCurrX();
                    i5 = ((api.android.widget.OverScroller) o1).getCurrY();
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mLastFlingX;
                    i6 = i4 - i6;
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mLastFlingY;
                    i13 = i5 - i7;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mLastFlingX = i4;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mLastFlingY = i5;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o10 = ((api.androidx.recyclerview.widget.RecyclerView) o7).mReusableIntPair;
                    ((int[]) o10)[i2] = i2;
                    ((int[]) o10)[i3] = i2;
                    i11 = 0;
                    o11 = null;
                    i12 = 1;
                    i8 = i6;
                    i9 = i13;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) o7).dispatchNestedPreScroll(i8, i9, o10, o11, i12);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mReusableIntPair;
                    i5 = ((int[]) o4)[i2];
                    i6 = i6 - i5;
                    i4 = ((int[]) o4)[i3];
                    i13 = i13 - i4;
                case 5:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    i4 = ((api.android.view.View) o4).getOverScrollMode();
                    i5 = 2;
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o4).considerReleasingGlowsOnScroll(i6, i13);
                case 7:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mAdapter;
                    if (o7 == null) { block = 16; continue; }
                case 8:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mReusableIntPair;
                    ((int[]) o7)[i2] = i2;
                    ((int[]) o7)[i3] = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) o4).scrollStep(i6, i13, o7);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mReusableIntPair;
                    i8 = ((int[]) o7)[i2];
                    i7 = ((int[]) o7)[i3];
                    i6 = i6 - i8;
                    i13 = i13 - i7;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mLayout;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o4).mSmoothScroller;
                    if (o4 == null) { block = 17; continue; }
                case 9:
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).isPendingInitialRun();
                    if (i9 != 0) { block = 17; continue; }
                case 10:
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).isRunning();
                    if (i9 == 0) { block = 17; continue; }
                case 11:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView) o9).mState;
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$State) o9).getItemCount();
                    if (i9 != 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).stop();
                    block = 17; continue;
                case 13:
                    i10 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).getTargetPosition();
                    if (i10 < i9) { block = 15; continue; }
                case 14:
                    i9 = i9 - i3;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).setTargetPosition(i9);
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).onAnimation(i8, i7);
                    block = 17; continue;
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o4).onAnimation(i8, i7);
                    block = 17; continue;
                case 16:
                    i7 = i2;
                    i8 = i7;
                case 17:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mItemDecorations;
                    i4 = ((api.java.util.ArrayList) o4).isEmpty();
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.android.view.View) o4).invalidate();
                case 19:
                    o14 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o14).mReusableIntPair;
                    ((int[]) o4)[i2] = i2;
                    ((int[]) o4)[i3] = i2;
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    i15 = i8;
                    i16 = i7;
                    i17 = i6;
                    i18 = i13;
                    o21 = o4;
                    ((api.androidx.recyclerview.widget.RecyclerView) o14).dispatchNestedScroll(i15, i16, i17, i18, o19, i20, o21);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mReusableIntPair;
                    i10 = ((int[]) o9)[i2];
                    i6 = i6 - i10;
                    i9 = ((int[]) o9)[i3];
                    i13 = i13 - i9;
                    if (i8 != 0) { block = 21; continue; }
                case 20:
                    if (i7 == 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.recyclerview.widget.RecyclerView) o4).dispatchOnScrolled(i8, i7);
                case 22:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    i4 = api.androidx.recyclerview.widget.RecyclerView.access$200(o4);
                    if (i4 != 0) { block = 24; continue; }
                case 23:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.android.view.View) o4).invalidate();
                case 24:
                    i4 = ((api.android.widget.OverScroller) o1).getCurrX();
                    i9 = ((api.android.widget.OverScroller) o1).getFinalX();
                    if (i4 != i9) { block = 26; continue; }
                case 25:
                    i4 = i3;
                    block = 27; continue;
                case 26:
                    i4 = i2;
                case 27:
                    i9 = ((api.android.widget.OverScroller) o1).getCurrY();
                    i10 = ((api.android.widget.OverScroller) o1).getFinalY();
                    if (i9 != i10) { block = 29; continue; }
                case 28:
                    i9 = i3;
                    block = 30; continue;
                case 29:
                    i9 = i2;
                case 30:
                    i10 = ((api.android.widget.OverScroller) o1).isFinished();
                    if (i10 != 0) { block = 37; continue; }
                case 31:
                    if (i4 != 0) { block = 33; continue; }
                case 32:
                    if (i6 == 0) { block = 36; continue; }
                case 33:
                    if (i9 != 0) { block = 37; continue; }
                case 34:
                    if (i13 == 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    i4 = i2;
                    block = 38; continue;
                case 37:
                    i4 = i3;
                case 38:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView) o9).mLayout;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o9).mSmoothScroller;
                    if (o9 == null) { block = 41; continue; }
                case 39:
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o9).isPendingInitialRun();
                    if (i9 == 0) { block = 41; continue; }
                case 40:
                    block = 56; continue;
                case 41:
                    if (i4 == 0) { block = 56; continue; }
                case 42:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    i4 = ((api.android.view.View) o4).getOverScrollMode();
                    if (i4 == i5) { block = 54; continue; }
                case 43:
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    if (i6 >= 0) { block = 45; continue; }
                case 44:
                    i4 = -i1;
                    block = 48; continue;
                case 45:
                    if (i6 <= 0) { block = 47; continue; }
                case 46:
                    i4 = i1;
                    block = 48; continue;
                case 47:
                    i4 = i2;
                case 48:
                    if (i13 >= 0) { block = 50; continue; }
                case 49:
                    i1 = -i1;
                    block = 53; continue;
                case 50:
                    if (i13 <= 0) { block = 52; continue; }
                case 51:
                    block = 53; continue;
                case 52:
                    i1 = i2;
                case 53:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o5).absorbGlows(i4, i1);
                case 54:
                    i1 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i1 == 0) { block = 58; continue; }
                case 55:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mPrefetchRegistry;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o1).clearPrefetchPositions();
                    block = 58; continue;
                case 56:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).postOnAnimation();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mGapWorker;
                    if (o4 == null) { block = 58; continue; }
                case 57:
                    ((api.androidx.recyclerview.widget.GapWorker) o4).postFromTraversal(o1, i8, i7);
                case 58:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).mSmoothScroller;
                    if (o1 == null) { block = 61; continue; }
                case 59:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o1).isPendingInitialRun();
                    if (i4 == 0) { block = 61; continue; }
                case 60:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o1).onAnimation(i2, i2);
                case 61:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mEatRunOnAnimationRequest = i2;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mReSchedulePostAnimationCallback;
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).internalPostOnAnimation();
                    block = 64; continue;
                case 63:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setScrollState(i2);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).stopNestedScroll(i3);
                case 64:
                    return;
            }
        }
    }

    /** smoothScrollBy(IIILandroid/view/animation/Interpolator;)V */
    public static void smoothScrollBy(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    i1 = 0;
                    o1 = null;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).computeScrollDuration(arg1, arg2, i1, i1);
                case 2:
                    i7 = arg3;
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    arg4 = api.androidx.recyclerview.widget.RecyclerView.sQuinticInterpolator;
                case 4:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mInterpolator;
                    if (oA3 == arg4) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mInterpolator = arg4;
                    oA3 = api.android.widget.OverScroller.$allocate();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
                    o0 = ((api.android.view.View) o0).getContext();
                    ((api.android.widget.OverScroller) oA3).$init(o0, arg4);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller = oA3;
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mLastFlingY = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mLastFlingX = i1;
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
                    iA4 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView) oA3).setScrollState(iA4);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = arg1;
                    i6 = arg2;
                    ((api.android.widget.OverScroller) o2).startScroll(i3, i4, i5, i6, i7);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).postOnAnimation();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).this$0;
        ((api.android.view.View) o0).removeCallbacks(self);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) self).mOverScroller;
        ((api.android.widget.OverScroller) o0).abortAnimation();
        return;
    }
}
