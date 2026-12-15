package lowered.androidx.customview.widget;

/** ViewDragHelper.java (androidx.customview.widget.ViewDragHelper) */
public final class ViewDragHelper {
    public static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    public static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    public static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public static final String TAG = "ViewDragHelper";
    /** Landroid/view/animation/Interpolator; */
    public static Object sInterpolator;
    public int mActivePointerId;
    /** Landroidx/customview/widget/ViewDragHelper$Callback; */
    public Object mCallback;
    /** Landroid/view/View; */
    public Object mCapturedView;
    public int mDefaultEdgeSize;
    public int mDragState;
    /** [I */
    public int[] mEdgeDragsInProgress;
    /** [I */
    public int[] mEdgeDragsLocked;
    public int mEdgeSize;
    /** [I */
    public int[] mInitialEdgesTouched;
    /** [F */
    public float[] mInitialMotionX;
    /** [F */
    public float[] mInitialMotionY;
    /** [F */
    public float[] mLastMotionX;
    /** [F */
    public float[] mLastMotionY;
    public float mMaxVelocity;
    public float mMinVelocity;
    /** Landroid/view/ViewGroup; */
    public Object mParentView;
    public int mPointersDown;
    public boolean mReleaseInProgress;
    /** Landroid/widget/OverScroller; */
    public Object mScroller;
    /** Ljava/lang/Runnable; */
    public Object mSetIdleRunnable;
    public int mTouchSlop;
    public int mTrackingEdges;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.customview.widget.ViewDragHelper$1.$allocate();
        ((api.androidx.customview.widget.ViewDragHelper$1) o0).$init();
        api.androidx.customview.widget.ViewDragHelper.sInterpolator = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroidx/customview/widget/ViewDragHelper$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId = i0;
                    o0 = api.androidx.customview.widget.ViewDragHelper$2.$allocate();
                    ((api.androidx.customview.widget.ViewDragHelper$2) o0).$init(self);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mSetIdleRunnable = o0;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mParentView = arg2;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mCallback = arg3;
                    arg2 = api.android.view.ViewConfiguration.get(arg1);
                    arg3 = ((api.android.content.Context) arg1).getResources();
                    arg3 = ((api.android.content.res.Resources) arg3).getDisplayMetrics();
                    iA3 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).density);
                    i0 = 0x41a00000;
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) * Float.intBitsToFloat(i0));
                    i0 = 0x3f000000;
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) + Float.intBitsToFloat(i0));
                    iA3 = (int) Float.intBitsToFloat(iA3);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mDefaultEdgeSize = iA3;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize = iA3;
                    iA3 = ((api.android.view.ViewConfiguration) arg2).getScaledTouchSlop();
                    ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop = iA3;
                    iA3 = ((api.android.view.ViewConfiguration) arg2).getScaledMaximumFlingVelocity();
                    iA3 = Float.floatToRawIntBits((float) iA3);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity = Float.intBitsToFloat(iA3);
                    iA2 = ((api.android.view.ViewConfiguration) arg2).getScaledMinimumFlingVelocity();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity = Float.intBitsToFloat(iA2);
                    arg2 = api.android.widget.OverScroller.$allocate();
                    arg3 = api.androidx.customview.widget.ViewDragHelper.sInterpolator;
                    ((api.android.widget.OverScroller) arg2).$init(arg1, arg3);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mScroller = arg2;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Callback may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Parent view may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** checkNewEdgeDrag(FFII)Z */
    public static int checkNewEdgeDrag(Object self, float arg1, float arg2, int arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i0 = ((int[]) o0)[arg3];
                    i0 = i0 & arg4;
                    i1 = 0;
                    o1 = null;
                    if (i0 != arg4) { block = 13; continue; }
                case 1:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mTrackingEdges;
                    i0 = i0 & arg4;
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked;
                    i0 = ((int[]) o0)[arg3];
                    i0 = i0 & arg4;
                    if (i0 == arg4) { block = 13; continue; }
                case 3:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    i0 = ((int[]) o0)[arg3];
                    i0 = i0 & arg4;
                    if (i0 == arg4) { block = 13; continue; }
                case 4:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    i2 = Float.floatToRawIntBits((float) i0);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i2 > 0) { block = 7; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    i0 = 0x3f000000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits2 >= 0) { block = 10; continue; }
                case 8:
                    oA2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    bits2 = ((api.androidx.customview.widget.ViewDragHelper$Callback) oA2).onEdgeLock(arg4);
                    if (bits2 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked;
                    bits2 = ((int[]) oA1)[arg3];
                    bits2 = bits2 | arg4;
                    ((int[]) oA1)[arg3] = bits2;
                    return i1;
                case 10:
                    oA2 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    bits2 = ((int[]) oA2)[arg3];
                    bits2 = bits2 & arg4;
                    if (bits2 != 0) { block = 13; continue; }
                case 11:
                    bits2 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 13; continue; }
                case 12:
                    i1 = 1;
                case 13:
                    return i1;
            }
        }
    }

    /** checkTouchSlop(Landroid/view/View;FF)Z */
    public static int checkTouchSlop(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o1).getViewHorizontalDragRange(arg1);
                    i2 = 1;
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    block = 5; continue;
                case 4:
                    i1 = i0;
                case 5:
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o3).getViewVerticalDragRange(arg1);
                    if (iA1 <= 0) { block = 7; continue; }
                case 6:
                    iA1 = i2;
                    block = 8; continue;
                case 7:
                    iA1 = i0;
                case 8:
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    if (iA1 == 0) { block = 13; continue; }
                case 10:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    iA1 = iA1 * iA1;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(iA1));
                    if (iA1 <= 0) { block = 12; continue; }
                case 11:
                    i0 = i2;
                case 12:
                    return i0;
                case 13:
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    bits2 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (iA1 <= 0) { block = 16; continue; }
                case 15:
                    i0 = i2;
                case 16:
                    return i0;
                case 17:
                    if (iA1 == 0) { block = 20; continue; }
                case 18:
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits3)));
                    bits2 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (iA1 <= 0) { block = 20; continue; }
                case 19:
                    i0 = i2;
                case 20:
                    return i0;
            }
        }
    }

    /** clampMag(FFF)F */
    public static float clampMag(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    i1 = 0;
                    o1 = null;
                    if (bits2 >= 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits3));
                    if (bits2 <= 0) { block = 7; continue; }
                case 3:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (bits1 <= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    bits3 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits3));
                case 6:
                    return Float.intBitsToFloat(bits3);
                case 7:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** clampMag(III)I */
    public static int clampMag$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Math.abs(arg1);
                    if (i0 >= arg2) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    if (i0 <= arg3) { block = 7; continue; }
                case 3:
                    if (arg1 <= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg3 = -arg3;
                case 6:
                    return arg3;
                case 7:
                    return arg1;
            }
        }
    }

    /** clearMotionHistory()V */
    public static void clearMotionHistory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
                    api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i1 = 0;
                    o1 = null;
                    api.java.util.Arrays.fill$2(o0, i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    api.java.util.Arrays.fill$2(o0, i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked;
                    api.java.util.Arrays.fill$2(o0, i1);
                    ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown = i1;
                    return;
            }
        }
    }

    /** clearMotionHistory(I)V */
    public static void clearMotionHistory$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).isPointerDown(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    i1 = 0;
                    o1 = null;
                    ((float[]) o0)[arg1] = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
                    ((float[]) o0)[arg1] = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    ((float[]) o0)[arg1] = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    ((float[]) o0)[arg1] = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[arg1] = i1;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    ((int[]) o0)[arg1] = i1;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked;
                    ((int[]) o0)[arg1] = i1;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown;
                    i1 = 1;
                    arg1 = i1 << arg1;
                    arg1 = ~arg1;
                    arg1 = arg1 & i0;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown = arg1;
                case 4:
                    return;
            }
        }
    }

    /** computeAxisDuration(III)I */
    public static int computeAxisDuration(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    i0 = ((api.android.view.View) o0).getWidth();
                    i1 = i0 / 2;
                    i2 = api.java.lang.Math.abs(arg1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2)));
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).distanceInfluenceForSnapDuration(Float.intBitsToFloat(i2)));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    arg2 = api.java.lang.Math.abs(arg2);
                    if (arg2 <= 0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits((float) arg2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    arg2 = 0x447a0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
                    arg1 = arg1 * 4;
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.Math.abs(arg1);
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) arg3);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i0));
                    arg2 = 0x43800000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                case 5:
                    arg2 = 600;
                    arg1 = api.java.lang.Math.min(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** computeSettleDuration(Landroid/view/View;IIII)I */
    public static int computeSettleDuration(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity);
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity);
                    i1 = (int) Float.intBitsToFloat(i1);
                    arg4 = ((api.androidx.customview.widget.ViewDragHelper) self).clampMag(arg4, i0, i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity);
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity);
                    i1 = (int) Float.intBitsToFloat(i1);
                    arg5 = ((api.androidx.customview.widget.ViewDragHelper) self).clampMag(arg5, i0, i1);
                    i0 = api.java.lang.Math.abs(arg2);
                    i1 = api.java.lang.Math.abs(arg3);
                    i2 = api.java.lang.Math.abs(arg4);
                    i3 = api.java.lang.Math.abs(arg5);
                    i4 = i2 + i3;
                    i5 = i0 + i1;
                    if (arg4 == 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits((float) i4);
                case 2:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits((float) i5);
                    block = 2; continue;
                case 4:
                    if (arg5 == 0) { block = 7; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits((float) i4);
                case 6:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    block = 8; continue;
                case 7:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i5);
                    block = 6; continue;
                case 8:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o2).getViewHorizontalDragRange(arg1);
                    arg2 = ((api.androidx.customview.widget.ViewDragHelper) self).computeAxisDuration(arg2, arg4, i2);
                    oA4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper$Callback) oA4).getViewVerticalDragRange(arg1);
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).computeAxisDuration(arg3, arg5, iA1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(arg2);
                    return iA1;
            }
        }
    }

    /** create(Landroid/view/ViewGroup;FLandroidx/customview/widget/ViewDragHelper$Callback;)Landroidx/customview/widget/ViewDragHelper; */
    public static Object create(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0, iA2 = 0;
        arg1 = api.androidx.customview.widget.ViewDragHelper.create(arg1, arg3);
        iA2 = ((api.androidx.customview.widget.ViewDragHelper) arg1).mTouchSlop;
        iA2 = Float.floatToRawIntBits((float) iA2);
        i0 = 0x3f800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits1));
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(iA2);
        ((api.androidx.customview.widget.ViewDragHelper) arg1).mTouchSlop = bits1;
        return arg1;
    }

    /** create(Landroid/view/ViewGroup;Landroidx/customview/widget/ViewDragHelper$Callback;)Landroidx/customview/widget/ViewDragHelper; */
    public static Object create$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.customview.widget.ViewDragHelper.$allocate();
        o1 = ((api.android.view.View) arg1).getContext();
        ((api.androidx.customview.widget.ViewDragHelper) o0).$init(o1, arg1, arg2);
        return o0;
    }

    /** dispatchViewReleased(FF)V */
    public static void dispatchViewReleased(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mReleaseInProgress = i0;
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o1).onViewReleased(o2, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mReleaseInProgress = bits1;
                    bits2 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (bits2 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(bits1);
                case 2:
                    return;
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

    /** dragTo(IIII)V */
    public static void dragTo(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i0 = ((api.android.view.View) o0).getLeft();
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i1 = ((api.android.view.View) o1).getTop();
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o2).clampViewPositionHorizontal(o3, arg1, arg3);
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i3 = arg1 - i0;
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(o2, i3);
                case 2:
                    i6 = arg1;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    arg2 = ((api.androidx.customview.widget.ViewDragHelper$Callback) oA1).clampViewPositionVertical(o2, arg2, arg4);
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i2 = arg2 - i1;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(oA1, i2);
                case 4:
                    i7 = arg2;
                    if (arg3 != 0) { block = 6; continue; }
                case 5:
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    i8 = i6 - i0;
                    i9 = i7 - i1;
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o4).onViewPositionChanged(o5, i6, i7, i8, i9);
                case 7:
                    return;
            }
        }
    }

    /** ensureMotionHistorySizeForId(I)V */
    public static void ensureMotionHistorySizeForId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i1 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 > arg1) { block = 5; continue; }
                case 2:
                    arg1 = arg1 + 1;
                    o1 = new float[arg1];
                    o2 = new float[arg1];
                    o3 = new float[arg1];
                    o4 = new float[arg1];
                    o5 = new int[arg1];
                    o6 = new int[arg1];
                    oA1 = new int[arg1];
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i8 = 0;
                    o8 = null;
                    api.java.lang.System.arraycopy(o0, i8, o1, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, o2, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, o3, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, o4, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, o5, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, o6, i8, i7);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    api.java.lang.System.arraycopy(o0, i8, oA1, i8, i7);
                case 4:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX = o1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY = o2;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX = o3;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY = o4;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched = o5;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress = o6;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsLocked = oA1;
                case 5:
                    return;
            }
        }
    }

    /** forceSettleCapturedViewAt(IIII)Z */
    public static int forceSettleCapturedViewAt(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i2 = ((api.android.view.View) o0).getLeft();
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i3 = ((api.android.view.View) o0).getTop();
                    arg1 = arg1 - i2;
                    arg2 = arg2 - i3;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    ((api.android.widget.OverScroller) oA1).abortAnimation();
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(arg1);
                    return arg1;
                case 3:
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    o4 = self;
                    i6 = arg1;
                    i7 = arg2;
                    i8 = arg3;
                    i9 = arg4;
                    i6 = ((api.androidx.customview.widget.ViewDragHelper) o4).computeSettleDuration(o5, i6, i7, i8, i9);
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i4 = arg1;
                    i5 = arg2;
                    ((api.android.widget.OverScroller) o1).startScroll(i2, i3, i4, i5, i6);
                    arg1 = 2;
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** getEdgesTouched(II)I */
    public static int getEdgesTouched(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    i0 = ((api.android.view.View) o0).getLeft();
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize;
                    i0 = i0 + i1;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    i1 = ((api.android.view.View) o1).getTop();
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize;
                    i1 = i1 + i2;
                    if (arg2 >= i1) { block = 5; continue; }
                case 4:
                    i0 = i0 | 4;
                case 5:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    i1 = ((api.android.view.View) o1).getRight();
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize;
                    i1 = i1 - i2;
                    if (arg1 <= i1) { block = 7; continue; }
                case 6:
                    i0 = i0 | 2;
                case 7:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    arg1 = ((api.android.view.View) oA1).getBottom();
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize;
                    arg1 = arg1 - i1;
                    if (arg2 <= arg1) { block = 9; continue; }
                case 8:
                    i0 = i0 | 8;
                case 9:
                    return i0;
            }
        }
    }

    /** isValidPointerForActionMove(I)Z */
    public static int isValidPointerForActionMove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).isPointerDown(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Ignoring pointerId=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "ViewDragHelper";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, oA1);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** releaseViewForPointerUp()V */
    public static void releaseViewForPointerUp(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
        i1 = 1000;
        i2 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity);
        ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i1, Float.intBitsToFloat(i2));
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
        i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
        i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity(i1));
        i1 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity);
        i2 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity);
        i0 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).clampMag(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
        o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
        i2 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
        i1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o1).getYVelocity(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity);
        i3 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMaxVelocity);
        i1 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).clampMag(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
        ((api.androidx.customview.widget.ViewDragHelper) self).dispatchViewReleased(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        return;
    }

    /** reportNewEdgeDrags(FFI)V */
    public static void reportNewEdgeDrags(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).checkNewEdgeDrag(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3, i0);
                    i1 = 4;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).checkNewEdgeDrag(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1), arg3, i1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 | 4;
                case 2:
                    i1 = 2;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).checkNewEdgeDrag(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3, i1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 | 2;
                case 4:
                    i1 = 8;
                    bits1 = ((api.androidx.customview.widget.ViewDragHelper) self).checkNewEdgeDrag(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1), arg3, i1);
                    if (bits1 == 0) { block = 6; continue; }
                case 5:
                    i0 = i0 | 8;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeDragsInProgress;
                    bits2 = ((int[]) oA1)[arg3];
                    bits2 = bits2 | i0;
                    ((int[]) oA1)[arg3] = bits2;
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) oA1).onEdgeDragStarted(i0, arg3);
                case 8:
                    return;
            }
        }
    }

    /** saveInitialMotion(FFI)V */
    public static void saveInitialMotion(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        ((api.androidx.customview.widget.ViewDragHelper) self).ensureMotionHistorySizeForId(arg3);
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
        o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
        ((float[]) o1)[arg3] = Float.intBitsToFloat(bits1);
        ((float[]) o0)[arg3] = Float.intBitsToFloat(bits1);
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
        o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
        ((float[]) o1)[arg3] = Float.intBitsToFloat(bits2);
        ((float[]) o0)[arg3] = Float.intBitsToFloat(bits2);
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits2 = (int) Float.intBitsToFloat(bits2);
        bits1 = ((api.androidx.customview.widget.ViewDragHelper) self).getEdgesTouched(bits1, bits2);
        ((int[]) o0)[arg3] = bits1;
        bits1 = ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown;
        bits2 = 1;
        bits2 = bits2 << arg3;
        bits1 = bits1 | bits2;
        ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown = bits1;
        return;
    }

    /** saveLastMotion(Landroid/view/MotionEvent;)V */
    public static void saveLastMotion(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    i2 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) self).isValidPointerForActionMove(i2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i1));
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i1));
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    ((float[]) o5)[i2] = Float.intBitsToFloat(i3);
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i4);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** abort()V */
    public static void abort(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).getCurrX();
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i1 = ((api.android.widget.OverScroller) o1).getCurrY();
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    ((api.android.widget.OverScroller) o2).abortAnimation();
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i5 = ((api.android.widget.OverScroller) o2).getCurrX();
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i6 = ((api.android.widget.OverScroller) o2).getCurrY();
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i7 = i5 - i0;
                    i8 = i6 - i1;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o3).onViewPositionChanged(o4, i5, i6, i7, i8);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(i0);
                    return;
            }
        }
    }

    /** canScroll(Landroid/view/View;ZIIII)Z */
    public static int canScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i3 = ((api.android.view.View) arg1).getScrollX();
                    i4 = ((api.android.view.View) arg1).getScrollY();
                    i5 = ((api.android.view.ViewGroup) o1).getChildCount();
                    i5 = i5 - i2;
                case 2:
                    if (i5 < 0) { block = 10; continue; }
                case 3:
                    o7 = ((api.android.view.ViewGroup) o1).getChildAt(i5);
                    i6 = arg5 + i3;
                    i8 = ((api.android.view.View) o7).getLeft();
                    if (i6 < i8) { block = 9; continue; }
                case 4:
                    i8 = ((api.android.view.View) o7).getRight();
                    if (i6 >= i8) { block = 9; continue; }
                case 5:
                    i8 = arg6 + i4;
                    i9 = ((api.android.view.View) o7).getTop();
                    if (i8 < i9) { block = 9; continue; }
                case 6:
                    i9 = ((api.android.view.View) o7).getBottom();
                    if (i8 >= i9) { block = 9; continue; }
                case 7:
                    i9 = ((api.android.view.View) o7).getLeft();
                    i11 = i6 - i9;
                    i6 = ((api.android.view.View) o7).getTop();
                    i12 = i8 - i6;
                    i8 = 1;
                    o6 = self;
                    i9 = arg3;
                    i10 = arg4;
                    i6 = ((api.androidx.customview.widget.ViewDragHelper) o6).canScroll(o7, i8, i9, i10, i11, i12);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    i5 = i5 + -1;
                    block = 2; continue;
                case 10:
                    if (arg2 == 0) { block = 14; continue; }
                case 11:
                    i1 = arg3;
                    i1 = -i1;
                    i1 = ((api.android.view.View) arg1).canScrollHorizontally(i1);
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    i1 = arg4;
                    i1 = -i1;
                    i0 = ((api.android.view.View) arg1).canScrollVertically(i1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = 0;
                    o2 = null;
                case 15:
                    return i2;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId = i0;
                    ((api.androidx.customview.widget.ViewDragHelper) self).clearMotionHistory();
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** captureChildView(Landroid/view/View;I)V */
    public static void captureChildView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView = arg1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId = arg2;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o0).onViewCaptured(arg1, arg2);
                    iA1 = 1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(iA1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "captureChildView: parameter must be a descendant of the ViewDragHelper\'s tracked parent view (";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** checkTouchSlop(I)Z */
    public static int checkTouchSlop$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) self).checkTouchSlop(arg1, i2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    return arg1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** checkTouchSlop(II)Z */
    public static int checkTouchSlop$3(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).isPointerDown(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = arg1 & 1;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    i3 = 2;
                    arg1 = arg1 & i3;
                    if (arg1 != i3) { block = 7; continue; }
                case 6:
                    arg1 = i2;
                    block = 8; continue;
                case 7:
                    arg1 = i1;
                case 8:
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[arg2]);
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[arg2]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[arg2]);
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
                    arg2 = Float.floatToRawIntBits(((float[]) o5)[arg2]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(arg2));
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    if (arg1 == 0) { block = 13; continue; }
                case 10:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    arg1 = arg1 * arg1;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(arg1));
                    if (arg1 <= 0) { block = 12; continue; }
                case 11:
                    i1 = i2;
                case 12:
                    return i1;
                case 13:
                    if (i0 == 0) { block = 17; continue; }
                case 14:
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    arg2 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 <= 0) { block = 16; continue; }
                case 15:
                    i1 = i2;
                case 16:
                    return i1;
                case 17:
                    if (arg1 == 0) { block = 20; continue; }
                case 18:
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    arg2 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 <= 0) { block = 20; continue; }
                case 19:
                    i1 = i2;
                case 20:
                    return i1;
            }
        }
    }

    /** continueSettling(Z)Z */
    public static int continueSettling(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    if (i0 != i2) { block = 16; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).computeScrollOffset();
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i3 = ((api.android.widget.OverScroller) o3).getCurrX();
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i10 = ((api.android.widget.OverScroller) o4).getCurrY();
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i4 = ((api.android.view.View) o4).getLeft();
                    i8 = i3 - i4;
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i4 = ((api.android.view.View) o4).getTop();
                    i9 = i10 - i4;
                    if (i8 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(o4, i8);
                case 3:
                    if (i9 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(o4, i9);
                case 5:
                    if (i8 != 0) { block = 7; continue; }
                case 6:
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i6 = i3;
                    i7 = i10;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o4).onViewPositionChanged(o5, i6, i7, i8, i9);
                case 8:
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i4 = ((api.android.widget.OverScroller) o4).getFinalX();
                    if (i3 != i4) { block = 12; continue; }
                case 10:
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    i3 = ((api.android.widget.OverScroller) o3).getFinalY();
                    if (i10 != i3) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    ((api.android.widget.OverScroller) o0).abortAnimation();
                    block = 13; continue;
                case 12:
                    if (i0 != 0) { block = 16; continue; }
                case 13:
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mSetIdleRunnable;
                    ((api.android.view.View) oA1).post(o0);
                    block = 16; continue;
                case 15:
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(i1);
                case 16:
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (arg1 != i2) { block = 18; continue; }
                case 17:
                    i1 = 1;
                case 18:
                    return i1;
            }
        }
    }

    /** findTopChildUnder(II)Landroid/view/View; */
    public static Object findTopChildUnder(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o2).getOrderedChildIndex(i0);
                    o1 = ((api.android.view.ViewGroup) o1).getChildAt(i2);
                    i2 = ((api.android.view.View) o1).getLeft();
                    if (arg1 < i2) { block = 7; continue; }
                case 3:
                    i2 = ((api.android.view.View) o1).getRight();
                    if (arg1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.android.view.View) o1).getTop();
                    if (arg2 < i2) { block = 7; continue; }
                case 5:
                    i2 = ((api.android.view.View) o1).getBottom();
                    if (arg2 >= i2) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** flingCapturedView(IIII)V */
    public static void flingCapturedView(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mReleaseInProgress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mScroller;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i2 = ((api.android.view.View) o0).getLeft();
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i3 = ((api.android.view.View) o0).getTop();
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity(i4));
                    i4 = (int) Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    i5 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity(i5));
                    i5 = (int) Float.intBitsToFloat(i0);
                    i6 = arg1;
                    i7 = arg3;
                    i8 = arg2;
                    i9 = arg4;
                    ((api.android.widget.OverScroller) o1).fling(i2, i3, i4, i5, i6, i7, i8, i9);
                    arg1 = 2;
                    ((api.androidx.customview.widget.ViewDragHelper) self).setDragState(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Cannot flingCapturedView outside of a call to Callback#onViewReleased";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** getActivePointerId()I */
    public static int getActivePointerId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
        return i0;
    }

    /** getCapturedView()Landroid/view/View; */
    public static Object getCapturedView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
        return o0;
    }

    /** getDefaultEdgeSize()I */
    public static int getDefaultEdgeSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDefaultEdgeSize;
        return i0;
    }

    /** getEdgeSize()I */
    public static int getEdgeSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize;
        return i0;
    }

    /** getMinVelocity()F */
    public static float getMinVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity);
        return Float.intBitsToFloat(i0);
    }

    /** getTouchSlop()I */
    public static int getTouchSlop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mTouchSlop;
        return i0;
    }

    /** getViewDragState()I */
    public static int getViewDragState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
        return i0;
    }

    /** isCapturedViewUnder(II)Z */
    public static int isCapturedViewUnder(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
        arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).isViewUnder(o0, arg1, arg2);
        return arg1;
    }

    /** isEdgeTouched(I)Z */
    public static int isEdgeTouched(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) self).isEdgeTouched(arg1, i2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    return arg1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** isEdgeTouched(II)Z */
    public static int isEdgeTouched$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).isPointerDown(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    arg2 = ((int[]) o0)[arg2];
                    arg1 = arg1 & arg2;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** isPointerDown(I)Z */
    public static int isPointerDown(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mPointersDown;
                    i1 = 1;
                    arg1 = i1 << arg1;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isViewUnder(Landroid/view/View;II)Z */
    public static int isViewUnder(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.android.view.View) arg1).getLeft();
                    if (arg2 < i1) { block = 7; continue; }
                case 3:
                    i1 = ((api.android.view.View) arg1).getRight();
                    if (arg2 >= i1) { block = 7; continue; }
                case 4:
                    arg2 = ((api.android.view.View) arg1).getTop();
                    if (arg3 < arg2) { block = 7; continue; }
                case 5:
                    iA1 = ((api.android.view.View) arg1).getBottom();
                    if (arg3 >= iA1) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** processTouchEvent(Landroid/view/MotionEvent;)V */
    public static void processTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                case 2:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker = o2;
                case 4:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o2).addMovement(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 50; continue; }
                case 5:
                    i3 = 1;
                    if (i0 == i3) { block = 47; continue; }
                case 6:
                    i4 = 2;
                    if (i0 == i4) { block = 32; continue; }
                case 7:
                    i4 = 3;
                    if (i0 == i4) { block = 29; continue; }
                case 8:
                    i4 = 5;
                    if (i0 == i4) { block = 24; continue; }
                case 9:
                    i4 = 6;
                    if (i0 == i4) { block = 11; continue; }
                case 10:
                    block = 52; continue;
                case 11:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (i1 != i3) { block = 23; continue; }
                case 12:
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    if (i0 != i1) { block = 23; continue; }
                case 13:
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerCount();
                case 14:
                    if (i2 >= i1) { block = 22; continue; }
                case 15:
                    i3 = ((api.android.view.MotionEvent) arg1).getPointerId(i2);
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    if (i3 != i4) { block = 17; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i2));
                    i5 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i2));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i5 = (int) Float.intBitsToFloat(i5);
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).findTopChildUnder(i4, i5);
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    if (o4 != o5) { block = 21; continue; }
                case 18:
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) self).tryCaptureViewForDrag(o5, i3);
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i1 = -1;
                    if (iA1 != i1) { block = 23; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i2 = i2 + 1;
                    block = 14; continue;
                case 22:
                    ((api.androidx.customview.widget.ViewDragHelper) self).releaseViewForPointerUp();
                case 23:
                    ((api.androidx.customview.widget.ViewDragHelper) self).clearMotionHistory(i0);
                    block = 52; continue;
                case 24:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i1));
                    ((api.androidx.customview.widget.ViewDragHelper) self).saveInitialMotion(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1), i0);
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (i1 != 0) { block = 27; continue; }
                case 25:
                    i1 = (int) Float.intBitsToFloat(i2);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).findTopChildUnder(i1, iA1);
                    ((api.androidx.customview.widget.ViewDragHelper) self).tryCaptureViewForDrag(arg1, i0);
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    iA1 = ((int[]) arg1)[i0];
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mTrackingEdges;
                    i2 = iA1 & i1;
                    if (i2 == 0) { block = 52; continue; }
                case 26:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    iA1 = iA1 & i1;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o2).onEdgeTouched(iA1, i0);
                    block = 52; continue;
                case 27:
                    i1 = (int) Float.intBitsToFloat(i2);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).isCapturedViewUnder(i1, iA1);
                    if (iA1 == 0) { block = 52; continue; }
                case 28:
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    ((api.androidx.customview.widget.ViewDragHelper) self).tryCaptureViewForDrag(arg1, i0);
                    block = 52; continue;
                case 29:
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (iA1 != i3) { block = 31; continue; }
                case 30:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).dispatchViewReleased(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA1));
                case 31:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                    block = 52; continue;
                case 32:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (i0 != i3) { block = 36; continue; }
                case 33:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).isValidPointerForActionMove(i0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 52; continue;
                case 35:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionX;
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mLastMotionY;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i2 = ((api.android.view.View) o2).getLeft();
                    i2 = i2 + i1;
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i3 = ((api.android.view.View) o3).getTop();
                    i3 = i3 + i0;
                    ((api.androidx.customview.widget.ViewDragHelper) self).dragTo(i2, i3, i1, i0);
                    ((api.androidx.customview.widget.ViewDragHelper) self).saveLastMotion(arg1);
                    block = 52; continue;
                case 36:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerCount();
                case 37:
                    if (i2 >= i0) { block = 46; continue; }
                case 38:
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i2);
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) self).isValidPointerForActionMove(i1);
                    if (i4 != 0) { block = 40; continue; }
                case 39:
                    block = 45; continue;
                case 40:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i2));
                    i5 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i2));
                    o6 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionX;
                    i6 = Float.floatToRawIntBits(((float[]) o6)[i1]);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i6));
                    o7 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialMotionY;
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i1]);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i7));
                    ((api.androidx.customview.widget.ViewDragHelper) self).reportNewEdgeDrags(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i1);
                    i8 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (i8 != i3) { block = 42; continue; }
                case 41:
                    block = 46; continue;
                case 42:
                    i4 = (int) Float.intBitsToFloat(i4);
                    i5 = (int) Float.intBitsToFloat(i5);
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) self).findTopChildUnder(i4, i5);
                    i5 = ((api.androidx.customview.widget.ViewDragHelper) self).checkTouchSlop(o4, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i5 == 0) { block = 45; continue; }
                case 43:
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).tryCaptureViewForDrag(o4, i1);
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    i2 = i2 + 1;
                    block = 37; continue;
                case 46:
                    ((api.androidx.customview.widget.ViewDragHelper) self).saveLastMotion(arg1);
                    block = 52; continue;
                case 47:
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (iA1 != i3) { block = 49; continue; }
                case 48:
                    ((api.androidx.customview.widget.ViewDragHelper) self).releaseViewForPointerUp();
                case 49:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                    block = 52; continue;
                case 50:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i2);
                    i2 = (int) Float.intBitsToFloat(i0);
                    i3 = (int) Float.intBitsToFloat(i1);
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).findTopChildUnder(i2, i3);
                    ((api.androidx.customview.widget.ViewDragHelper) self).saveInitialMotion(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), iA1);
                    ((api.androidx.customview.widget.ViewDragHelper) self).tryCaptureViewForDrag(o2, iA1);
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mInitialEdgesTouched;
                    i0 = ((int[]) o0)[iA1];
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mTrackingEdges;
                    i2 = i0 & i1;
                    if (i2 == 0) { block = 52; continue; }
                case 51:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    i0 = i0 & i1;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o2).onEdgeTouched(i0, iA1);
                case 52:
                    return;
            }
        }
    }

    /** setDragState(I)V */
    public static void setDragState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mParentView;
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mSetIdleRunnable;
                    ((api.android.view.View) o0).removeCallbacks(o1);
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mDragState = arg1;
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o0).onViewDragStateChanged(arg1);
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView = oA1;
                case 3:
                    return;
            }
        }
    }

    /** setEdgeSize(I)V */
    public static void setEdgeSize(Object self, int arg1) throws Throwable {
        ((api.androidx.customview.widget.ViewDragHelper) self).mEdgeSize = arg1;
        return;
    }

    /** setEdgeTrackingEnabled(I)V */
    public static void setEdgeTrackingEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.customview.widget.ViewDragHelper) self).mTrackingEdges = arg1;
        return;
    }

    /** setMinVelocity(F)V */
    public static void setMinVelocity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.customview.widget.ViewDragHelper) self).mMinVelocity = Float.intBitsToFloat(bits1);
        return;
    }

    /** settleCapturedViewAt(II)Z */
    public static int settleCapturedViewAt(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mReleaseInProgress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) self).mVelocityTracker;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    i1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o1).getYVelocity(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) self).forceSettleCapturedViewAt(arg1, arg2, i0, i1);
                    return arg1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** shouldInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int shouldInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i3 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                case 2:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) o0).mVelocityTracker;
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.customview.widget.ViewDragHelper) o0).mVelocityTracker = o4;
                case 4:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) o0).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o4).addMovement(o1);
                    i4 = 2;
                    i6 = 1;
                    if (i2 == 0) { block = 45; continue; }
                case 5:
                    if (i2 == i6) { block = 44; continue; }
                case 6:
                    if (i2 == i4) { block = 18; continue; }
                case 7:
                    i7 = 3;
                    if (i2 == i7) { block = 44; continue; }
                case 8:
                    i7 = 5;
                    if (i2 == i7) { block = 12; continue; }
                case 9:
                    i4 = 6;
                    if (i2 == i4) { block = 11; continue; }
                case 10:
                    i5 = 0;
                    o5 = null;
                    block = 50; continue;
                case 11:
                    i1 = ((api.android.view.MotionEvent) o1).getPointerId(i3);
                    ((api.androidx.customview.widget.ViewDragHelper) o0).clearMotionHistory(i1);
                    block = 10; continue;
                case 12:
                    i2 = ((api.android.view.MotionEvent) o1).getPointerId(i3);
                    i7 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getX(i3));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getY(i3));
                    ((api.androidx.customview.widget.ViewDragHelper) o0).saveInitialMotion(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1), i2);
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mDragState;
                    if (i3 != 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialEdgesTouched;
                    i1 = ((int[]) o1)[i2];
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mTrackingEdges;
                    i4 = i1 & i3;
                    if (i4 == 0) { block = 10; continue; }
                case 14:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i1 = i1 & i3;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o4).onEdgeTouched(i1, i2);
                    block = 10; continue;
                case 15:
                    if (i3 != i4) { block = 10; continue; }
                case 16:
                    i3 = (int) Float.intBitsToFloat(i7);
                    i1 = (int) Float.intBitsToFloat(i1);
                    o1 = ((api.androidx.customview.widget.ViewDragHelper) o0).findTopChildUnder(i3, i1);
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCapturedView;
                    if (o1 != o3) { block = 10; continue; }
                case 17:
                    ((api.androidx.customview.widget.ViewDragHelper) o0).tryCaptureViewForDrag(o1, i2);
                    block = 10; continue;
                case 18:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialMotionX;
                    if (o2 == null) { block = 10; continue; }
                case 19:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialMotionY;
                    if (o2 != null) { block = 21; continue; }
                case 20:
                    block = 10; continue;
                case 21:
                    i2 = ((api.android.view.MotionEvent) arg1).getPointerCount();
                    i3 = 0;
                    o3 = null;
                case 22:
                    if (i3 >= i2) { block = 43; continue; }
                case 23:
                    i4 = ((api.android.view.MotionEvent) o1).getPointerId(i3);
                    i7 = ((api.androidx.customview.widget.ViewDragHelper) o0).isValidPointerForActionMove(i4);
                    if (i7 != 0) { block = 25; continue; }
                case 24:
                    block = 42; continue;
                case 25:
                    i7 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getX(i3));
                    i8 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o1).getY(i3));
                    o9 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialMotionX;
                    i9 = Float.floatToRawIntBits(((float[]) o9)[i4]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i9));
                    o10 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialMotionY;
                    i10 = Float.floatToRawIntBits(((float[]) o10)[i4]);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i10));
                    i7 = (int) Float.intBitsToFloat(i7);
                    i8 = (int) Float.intBitsToFloat(i8);
                    o7 = ((api.androidx.customview.widget.ViewDragHelper) o0).findTopChildUnder(i7, i8);
                    if (o7 == null) { block = 28; continue; }
                case 26:
                    i8 = ((api.androidx.customview.widget.ViewDragHelper) o0).checkTouchSlop(o7, Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i8 == 0) { block = 28; continue; }
                case 27:
                    i8 = i6;
                    block = 29; continue;
                case 28:
                    i8 = 0;
                    o8 = null;
                case 29:
                    if (i8 == 0) { block = 37; continue; }
                case 30:
                    i11 = ((api.android.view.View) o7).getLeft();
                    i12 = (int) Float.intBitsToFloat(i9);
                    i13 = i11 + i12;
                    o14 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i12 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o14).clampViewPositionHorizontal(o7, i13, i12);
                    i13 = ((api.android.view.View) o7).getTop();
                    i14 = (int) Float.intBitsToFloat(i10);
                    i15 = i13 + i14;
                    o5 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i5 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o5).clampViewPositionVertical(o7, i15, i14);
                    o14 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i14 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o14).getViewHorizontalDragRange(o7);
                    o15 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i15 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o15).getViewVerticalDragRange(o7);
                    if (i14 == 0) { block = 33; continue; }
                case 31:
                    if (i14 <= 0) { block = 37; continue; }
                case 32:
                    if (i12 != i11) { block = 37; continue; }
                case 33:
                    if (i15 == 0) { block = 43; continue; }
                case 34:
                    if (i15 <= 0) { block = 37; continue; }
                case 35:
                    if (i5 != i13) { block = 37; continue; }
                case 36:
                    block = 43; continue;
                case 37:
                    ((api.androidx.customview.widget.ViewDragHelper) o0).reportNewEdgeDrags(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), i4);
                    i5 = ((api.androidx.customview.widget.ViewDragHelper) o0).mDragState;
                    if (i5 != i6) { block = 39; continue; }
                case 38:
                    block = 43; continue;
                case 39:
                    if (i8 == 0) { block = 42; continue; }
                case 40:
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) o0).tryCaptureViewForDrag(o7, i4);
                    if (i4 == 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i3 = i3 + 1;
                    block = 22; continue;
                case 43:
                    ((api.androidx.customview.widget.ViewDragHelper) self).saveLastMotion(arg1);
                    block = 10; continue;
                case 44:
                    ((api.androidx.customview.widget.ViewDragHelper) self).cancel();
                    block = 10; continue;
                case 45:
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i5 = 0;
                    o5 = null;
                    i1 = ((api.android.view.MotionEvent) o1).getPointerId(i5);
                    ((api.androidx.customview.widget.ViewDragHelper) o0).saveInitialMotion(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i1);
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = (int) Float.intBitsToFloat(i3);
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) o0).findTopChildUnder(i2, i3);
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCapturedView;
                    if (o2 != o3) { block = 48; continue; }
                case 46:
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mDragState;
                    if (i3 != i4) { block = 48; continue; }
                case 47:
                    ((api.androidx.customview.widget.ViewDragHelper) o0).tryCaptureViewForDrag(o2, i1);
                case 48:
                    o2 = ((api.androidx.customview.widget.ViewDragHelper) o0).mInitialEdgesTouched;
                    i2 = ((int[]) o2)[i1];
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o0).mTrackingEdges;
                    i4 = i2 & i3;
                    if (i4 == 0) { block = 50; continue; }
                case 49:
                    o4 = ((api.androidx.customview.widget.ViewDragHelper) o0).mCallback;
                    i2 = i2 & i3;
                    ((api.androidx.customview.widget.ViewDragHelper$Callback) o4).onEdgeTouched(i2, i1);
                case 50:
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o0).mDragState;
                    if (i1 != i6) { block = 52; continue; }
                case 51:
                    i5 = i6;
                case 52:
                    return i5;
            }
        }
    }

    /** smoothSlideViewTo(Landroid/view/View;II)Z */
    public static int smoothSlideViewTo(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView = arg1;
                    iA1 = -1;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId = iA1;
                    iA1 = 0;
                    arg1 = null;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) self).forceSettleCapturedViewAt(arg2, arg3, iA1, iA1);
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.customview.widget.ViewDragHelper) self).mDragState;
                    if (arg2 != 0) { block = 4; continue; }
                case 2:
                    oA2 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView = oA2;
                case 4:
                    return iA1;
            }
        }
    }

    /** tryCaptureViewForDrag(Landroid/view/View;I)Z */
    public static int tryCaptureViewForDrag(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCapturedView;
                    i1 = 1;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId;
                    if (i0 != arg2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.customview.widget.ViewDragHelper) self).mCallback;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper$Callback) o0).tryCaptureView(arg1, arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.customview.widget.ViewDragHelper) self).mActivePointerId = arg2;
                    ((api.androidx.customview.widget.ViewDragHelper) self).captureChildView(arg1, arg2);
                    return i1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
