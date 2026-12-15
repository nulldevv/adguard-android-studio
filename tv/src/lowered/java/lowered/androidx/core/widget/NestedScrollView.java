package lowered.androidx.core.widget;

/** NestedScrollView.java (androidx.core.widget.NestedScrollView) */
public final class NestedScrollView {
    /** Landroidx/core/widget/NestedScrollView$AccessibilityDelegate; */
    public static Object ACCESSIBILITY_DELEGATE;
    public static final int ANIMATED_SCROLL_GAP = 250;
    public static final float DECELERATION_RATE = 0x0.0p+0f;
    public static final int DEFAULT_SMOOTH_SCROLL_DURATION = 250;
    public static final float FLING_DESTRETCH_FACTOR = 0x1.0000000000000p+2f;
    public static final float INFLEXION = 0x1.6666660000000p-2f;
    public static final int INVALID_POINTER = -1;
    public static final float MAX_SCROLL_FACTOR = 0x1.0000000000000p-1f;
    /** [I */
    public static int[] SCROLLVIEW_STYLEABLE;
    public static final float SCROLL_FRICTION = 0x1.eb851e0000000p-7f;
    public static final String TAG = "NestedScrollView";
    public int mActivePointerId;
    /** Landroidx/core/view/NestedScrollingChildHelper; */
    public Object mChildHelper;
    /** Landroid/view/View; */
    public Object mChildToScrollTo;
    /** Landroidx/core/view/DifferentialMotionFlingController; */
    public Object mDifferentialMotionFlingController;
    /** Landroidx/core/widget/NestedScrollView$DifferentialMotionFlingTargetImpl; */
    public Object mDifferentialMotionFlingTarget;
    /** Landroid/widget/EdgeEffect; */
    public Object mEdgeGlowBottom;
    /** Landroid/widget/EdgeEffect; */
    public Object mEdgeGlowTop;
    public boolean mFillViewport;
    public boolean mIsBeingDragged;
    public boolean mIsLaidOut;
    public boolean mIsLayoutDirty;
    public int mLastMotionY;
    public long mLastScroll;
    public int mLastScrollerY;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public int mNestedYOffset;
    /** Landroidx/core/widget/NestedScrollView$OnScrollChangeListener; */
    public Object mOnScrollChangeListener;
    /** Landroidx/core/view/NestedScrollingParentHelper; */
    public Object mParentHelper;
    public float mPhysicalCoeff;
    /** Landroidx/core/widget/NestedScrollView$SavedState; */
    public Object mSavedState;
    /** [I */
    public int[] mScrollConsumed;
    /** [I */
    public int[] mScrollOffset;
    /** Landroid/widget/OverScroller; */
    public Object mScroller;
    public boolean mSmoothScrollingEnabled;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    public int mTouchSlop;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;
    public float mVerticalScrollFactor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = 4605200834963974390L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l0)));
        l2 = 4606281698874543309L;
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l2)));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        api.androidx.core.widget.NestedScrollView.DECELERATION_RATE = Float.intBitsToFloat(i0);
        o0 = api.androidx.core.widget.NestedScrollView$AccessibilityDelegate.$allocate();
        ((api.androidx.core.widget.NestedScrollView$AccessibilityDelegate) o0).$init();
        api.androidx.core.widget.NestedScrollView.ACCESSIBILITY_DELEGATE = o0;
        i0 = 0x101017a;
        o0 = new int[] {i0};
        api.androidx.core.widget.NestedScrollView.SCROLLVIEW_STYLEABLE = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.R$attr.nestedScrollViewStyle;
        ((api.androidx.core.widget.NestedScrollView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.core.widget.NestedScrollView) self).mTempRect = o0;
        i0 = 1;
        ((api.androidx.core.widget.NestedScrollView) self).mIsLayoutDirty = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.widget.NestedScrollView) self).mIsLaidOut = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.core.widget.NestedScrollView) self).mChildToScrollTo = o2;
        ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i1;
        ((api.androidx.core.widget.NestedScrollView) self).mSmoothScrollingEnabled = i0;
        i2 = -1;
        ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = i2;
        i2 = 2;
        o3 = new int[i2];
        ((api.androidx.core.widget.NestedScrollView) self).mScrollOffset = o3;
        o2 = new int[i2];
        ((api.androidx.core.widget.NestedScrollView) self).mScrollConsumed = o2;
        o2 = api.androidx.core.widget.NestedScrollView$DifferentialMotionFlingTargetImpl.$allocate();
        ((api.androidx.core.widget.NestedScrollView$DifferentialMotionFlingTargetImpl) o2).$init(self);
        ((api.androidx.core.widget.NestedScrollView) self).mDifferentialMotionFlingTarget = o2;
        o3 = api.androidx.core.view.DifferentialMotionFlingController.$allocate();
        o4 = ((api.android.view.View) self).getContext();
        ((api.androidx.core.view.DifferentialMotionFlingController) o3).$init(o4, o2);
        ((api.androidx.core.widget.NestedScrollView) self).mDifferentialMotionFlingController = o3;
        o2 = api.androidx.core.widget.EdgeEffectCompat.create(arg1, arg2);
        ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop = o2;
        o2 = api.androidx.core.widget.EdgeEffectCompat.create(arg1, arg2);
        ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom = o2;
        o2 = ((api.android.content.Context) arg1).getResources();
        o2 = ((api.android.content.res.Resources) o2).getDisplayMetrics();
        i2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o2).density);
        i3 = 0x43200000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
        i3 = 0x43c10b3d;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
        i3 = 0x3f570a3d;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
        ((api.androidx.core.widget.NestedScrollView) self).mPhysicalCoeff = Float.intBitsToFloat(i2);
        ((api.androidx.core.widget.NestedScrollView) self).initScrollView();
        o2 = api.androidx.core.widget.NestedScrollView.SCROLLVIEW_STYLEABLE;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2, arg3, i1);
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i1);
        ((api.androidx.core.widget.NestedScrollView) self).setFillViewport(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        arg1 = api.androidx.core.view.NestedScrollingParentHelper.$allocate();
        ((api.androidx.core.view.NestedScrollingParentHelper) arg1).$init(self);
        ((api.androidx.core.widget.NestedScrollView) self).mParentHelper = arg1;
        arg1 = api.androidx.core.view.NestedScrollingChildHelper.$allocate();
        ((api.androidx.core.view.NestedScrollingChildHelper) arg1).$init(self);
        ((api.androidx.core.widget.NestedScrollView) self).mChildHelper = arg1;
        ((api.androidx.core.widget.NestedScrollView) self).setNestedScrollingEnabled(i0);
        arg1 = api.androidx.core.widget.NestedScrollView.ACCESSIBILITY_DELEGATE;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
        return;
    }

    /** abortAnimatedScroll()V */
    public static void abortAnimatedScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
        ((api.android.widget.OverScroller) o0).abortAnimation();
        i0 = 1;
        ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(i0);
        return;
    }

    /** access$000(Landroidx/core/widget/NestedScrollView;)Landroid/widget/OverScroller; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.widget.NestedScrollView) arg1).mScroller;
        return arg1;
    }

    /** canOverScroll()Z */
    public static int canOverScroll(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getOverScrollMode();
                    i1 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }

    /** canScroll()Z */
    public static int canScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.widget.FrameLayout$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getHeight();
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o2).topMargin;
                    i0 = i0 + i3;
                    i2 = ((api.android.widget.FrameLayout$LayoutParams) o2).bottomMargin;
                    i0 = i0 + i2;
                    i2 = ((api.android.view.View) self).getHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    if (i0 <= i2) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** clamp(III)I */
    public static int clamp(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= arg3) { block = 6; continue; }
                case 1:
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = arg2 + arg1;
                    if (i0 <= arg3) { block = 5; continue; }
                case 4:
                    arg3 = arg3 - arg2;
                    return arg3;
                case 5:
                    return arg1;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
            }
        }
    }

    /** doScrollY(I)V */
    public static void doScrollY(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mSmoothScrollingEnabled;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.widget.NestedScrollView) self).smoothScrollBy(i1, arg1);
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) self).scrollBy(i1, arg1);
                case 4:
                    return;
            }
        }
    }

    /** edgeEffectFling(I)Z */
    public static int edgeEffectFling(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).shouldAbsorb(o0, arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg1);
                    block = 8; continue;
                case 3:
                    arg1 = -arg1;
                    ((api.androidx.core.widget.NestedScrollView) self).fling(arg1);
                    block = 8; continue;
                case 4:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    arg1 = -arg1;
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).shouldAbsorb(o0, arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.core.widget.NestedScrollView) self).fling(arg1);
                case 8:
                    arg1 = 1;
                    block = 10; continue;
                case 9:
                    arg1 = 0;
                    oA1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** endTouchDrag()V */
    public static void endTouchDrag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = -1;
        ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i0;
        ((api.androidx.core.widget.NestedScrollView) self).recycleVelocityTracker();
        ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(i0);
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
        ((api.android.widget.EdgeEffect) o0).onRelease();
        return;
    }

    /** findFocusableViewInBounds(ZII)Landroid/view/View; */
    public static Object findFocusableViewInBounds(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = ((api.android.view.View) self).getFocusables(i0);
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    if (i4 >= i1) { block = 25; continue; }
                case 2:
                    o6 = ((api.java.util.List) o0).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.android.view.View.class);
                    i7 = ((api.android.view.View) o6).getTop();
                    i8 = ((api.android.view.View) o6).getBottom();
                    if (arg2 >= i8) { block = 24; continue; }
                case 3:
                    if (i7 >= arg3) { block = 24; continue; }
                case 4:
                    i9 = 1;
                    if (arg2 >= i7) { block = 7; continue; }
                case 5:
                    if (i8 >= arg3) { block = 7; continue; }
                case 6:
                    i10 = i9;
                    block = 8; continue;
                case 7:
                    i10 = i3;
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = o6;
                    i5 = i10;
                    block = 24; continue;
                case 10:
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    i11 = ((api.android.view.View) o2).getTop();
                    if (i7 < i11) { block = 14; continue; }
                case 12:
                    if (arg1 != 0) { block = 15; continue; }
                case 13:
                    i7 = ((api.android.view.View) o2).getBottom();
                    if (i8 <= i7) { block = 15; continue; }
                case 14:
                    i7 = i9;
                    block = 16; continue;
                case 15:
                    i7 = i3;
                case 16:
                    if (i5 == 0) { block = 20; continue; }
                case 17:
                    if (i10 == 0) { block = 24; continue; }
                case 18:
                    if (i7 == 0) { block = 24; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    if (i10 == 0) { block = 22; continue; }
                case 21:
                    o2 = o6;
                    i5 = i9;
                    block = 24; continue;
                case 22:
                    if (i7 == 0) { block = 24; continue; }
                case 23:
                    o2 = o6;
                case 24:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 25:
                    return o2;
            }
        }
    }

    /** getSplineFlingDistance(I)F */
    public static float getSplineFlingDistance(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        arg1 = api.java.lang.Math.abs(arg1);
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = 0x3eb33333;
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).mPhysicalCoeff);
        i1 = 0x3c75c28f;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg1));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l2)));
        arg1 = Float.floatToRawIntBits(api.androidx.core.widget.NestedScrollView.DECELERATION_RATE);
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg1));
        l6 = 4607182418800017408L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
        i0 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).mPhysicalCoeff);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg1));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l2));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.exp(Double.longBitsToDouble(l6)));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        arg1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(arg1);
    }

    /** inChild(II)Z */
    public static int inChild(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getScrollY();
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getTop();
                    i3 = i3 - i0;
                    if (arg2 < i3) { block = 6; continue; }
                case 2:
                    i3 = ((api.android.view.View) o2).getBottom();
                    i3 = i3 - i0;
                    if (arg2 >= i3) { block = 6; continue; }
                case 3:
                    arg2 = ((api.android.view.View) o2).getLeft();
                    if (arg1 < arg2) { block = 6; continue; }
                case 4:
                    arg2 = ((api.android.view.View) o2).getRight();
                    if (arg1 >= arg2) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** initOrResetVelocityTracker()V */
    public static void initOrResetVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker = o0;
                    block = 3; continue;
                case 2:
                    ((api.android.view.VelocityTracker) o0).clear();
                case 3:
                    return;
            }
        }
    }

    /** initScrollView()V */
    public static void initScrollView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.android.widget.OverScroller.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.widget.OverScroller) o0).$init(o1);
        ((api.androidx.core.widget.NestedScrollView) self).mScroller = o0;
        i0 = 1;
        ((api.android.view.View) self).setFocusable(i0);
        i0 = 0x40000;
        ((api.android.view.ViewGroup) self).setDescendantFocusability(i0);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) self).setWillNotDraw(i0);
        o0 = ((api.android.view.View) self).getContext();
        o0 = api.android.view.ViewConfiguration.get(o0);
        i1 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
        ((api.androidx.core.widget.NestedScrollView) self).mTouchSlop = i1;
        i1 = ((api.android.view.ViewConfiguration) o0).getScaledMinimumFlingVelocity();
        ((api.androidx.core.widget.NestedScrollView) self).mMinimumVelocity = i1;
        i0 = ((api.android.view.ViewConfiguration) o0).getScaledMaximumFlingVelocity();
        ((api.androidx.core.widget.NestedScrollView) self).mMaximumVelocity = i0;
        return;
    }

    /** initVelocityTrackerIfNotExists()V */
    public static void initVelocityTrackerIfNotExists(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** initializeTouchDrag(II)V */
    public static void initializeTouchDrag(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = arg1;
        ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = arg2;
        arg1 = 2;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.core.widget.NestedScrollView) self).startNestedScroll(arg1, arg2);
        return;
    }

    /** isOffScreen(Landroid/view/View;)Z */
    public static int isOffScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        i1 = ((api.android.view.View) self).getHeight();
        iA1 = ((api.androidx.core.widget.NestedScrollView) self).isWithinDeltaOfScreen(arg1, i0, i1);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** isViewDescendantOf(Landroid/view/View;Landroid/view/View;)Z */
    public static int isViewDescendantOf(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA0 = api.androidx.core.widget.NestedScrollView.isViewDescendantOf(arg1, arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** isWithinDeltaOfScreen(Landroid/view/View;II)Z */
    public static int isWithinDeltaOfScreen(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.View) arg1).getDrawingRect(o0);
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(arg1, o0);
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = iA1 + arg2;
                    i0 = ((api.android.view.View) self).getScrollY();
                    if (iA1 < i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    iA1 = iA1 - arg2;
                    arg2 = ((api.android.view.View) self).getScrollY();
                    arg2 = arg2 + arg3;
                    if (iA1 > arg2) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** onNestedScrollInternal(II[I)V */
    public static void onNestedScrollInternal(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getScrollY();
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) self).scrollBy(i1, arg1);
                    i1 = ((api.android.view.View) self).getScrollY();
                    i4 = i1 - i0;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    i1 = ((int[]) arg3)[i0];
                    i1 = i1 + i4;
                    ((int[]) arg3)[i0] = i1;
                case 2:
                    i6 = arg1 - i4;
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i8 = arg2;
                    o9 = arg3;
                    ((api.androidx.core.view.NestedScrollingChildHelper) o2).dispatchNestedScroll(i3, i4, i5, i6, o7, i8, o9);
                    return;
            }
        }
    }

    /** onSecondaryPointerUp(Landroid/view/MotionEvent;)V */
    public static void onSecondaryPointerUp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    i2 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    if (i1 != i2) { block = 6; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = i1;
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = iA1;
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.VelocityTracker) arg1).clear();
                case 6:
                    return;
            }
        }
    }

    /** recycleVelocityTracker()V */
    public static void recycleVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** releaseVerticalGlow(IF)I */
    public static int releaseVerticalGlow(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i0));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(arg1), Float.intBitsToFloat(bits2)));
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                case 3:
                    i1 = arg1;
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i2 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(arg1), Float.intBitsToFloat(i2)));
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    bits2 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(oA2));
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 != 0) { block = 3; continue; }
                case 6:
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) oA2).onRelease();
                    block = 3; continue;
                case 7:
                    arg1 = ((api.android.view.View) self).getHeight();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg1));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) self).invalidate();
                case 9:
                    return arg1;
            }
        }
    }

    /** runAnimatedScroll(Z)V */
    public static void runAnimatedScroll(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 2;
                    ((api.androidx.core.widget.NestedScrollView) self).startNestedScroll(arg1, i0);
                    block = 3; continue;
                case 2:
                    ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(i0);
                case 3:
                    arg1 = ((api.android.view.View) self).getScrollY();
                    ((api.androidx.core.widget.NestedScrollView) self).mLastScrollerY = arg1;
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                    return;
            }
        }
    }

    /** scrollAndFocus(III)Z */
    public static int scrollAndFocus(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o3 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getHeight();
                    i1 = ((api.android.view.View) self).getScrollY();
                    i0 = i0 + i1;
                    i2 = 33;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (arg1 != i2) { block = 2; continue; }
                case 1:
                    i2 = i4;
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    o5 = ((api.androidx.core.widget.NestedScrollView) self).findFocusableViewInBounds(i2, arg2, arg3);
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    o5 = self;
                case 5:
                    if (arg2 < i1) { block = 8; continue; }
                case 6:
                    if (arg3 > i0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = arg2 - i1;
                    block = 11; continue;
                case 10:
                    arg2 = arg3 - i0;
                case 11:
                    ((api.androidx.core.widget.NestedScrollView) self).scrollBy(arg2, i3, i4, i4);
                    i3 = i4;
                case 12:
                    oA2 = ((api.android.view.View) self).findFocus();
                    if (o5 == oA2) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) o5).requestFocus(arg1);
                case 14:
                    return i3;
            }
        }
    }

    /** scrollBy(IIIZ)I */
    public static int scrollBy(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    i11 = arg2;
                    i12 = arg3;
                    i13 = 1;
                    if (i12 != i13) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    ((api.androidx.core.widget.NestedScrollView) o10).startNestedScroll(i0, i12);
                case 2:
                    o3 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    o4 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollOffset;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i2 = arg1;
                    i5 = arg3;
                    i0 = ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    i14 = 0;
                    o14 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    i0 = ((int[]) o0)[i13];
                    i0 = arg1 - i0;
                    o1 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollOffset;
                    i1 = ((int[]) o1)[i13];
                    i15 = i0;
                    i16 = i1;
                    block = 5; continue;
                case 4:
                    i15 = arg1;
                    i16 = i14;
                case 5:
                    i17 = ((api.android.view.View) self).getScrollY();
                    i9 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).canOverScroll();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    if (arg4 != 0) { block = 8; continue; }
                case 7:
                    i18 = i13;
                    block = 9; continue;
                case 8:
                    i18 = i14;
                case 9:
                    i8 = 0;
                    o8 = null;
                    i19 = 1;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    i2 = i15;
                    i4 = i17;
                    i6 = i9;
                    i20 = i9;
                    i9 = i19;
                    i0 = ((api.androidx.core.widget.NestedScrollView) o0).overScrollByCompat(i1, i2, i3, i4, i5, i6, i7, i8, i9);
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i0 = ((api.androidx.core.widget.NestedScrollView) o10).hasNestedScrollingParent(i12);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i8 = i13;
                    block = 13; continue;
                case 12:
                    i8 = i14;
                case 13:
                    i0 = ((api.android.view.View) self).getScrollY();
                    i2 = i0 - i17;
                    i4 = i15 - i2;
                    o7 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    ((int[]) o7)[i13] = i14;
                    i3 = 0;
                    o3 = null;
                    o5 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollOffset;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i6 = arg3;
                    ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollOffset;
                    i0 = ((int[]) o0)[i13];
                    i16 = i16 + i0;
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    i0 = ((int[]) o0)[i13];
                    i15 = i15 - i0;
                    i0 = i17 + i15;
                    if (i0 >= 0) { block = 17; continue; }
                case 14:
                    if (i18 == 0) { block = 21; continue; }
                case 15:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    i1 = -i15;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits((float) i11);
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 21; continue; }
                case 16:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    block = 21; continue;
                case 17:
                    i1 = i20;
                    if (i0 <= i1) { block = 21; continue; }
                case 18:
                    if (i18 == 0) { block = 21; continue; }
                case 19:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    i1 = Float.floatToRawIntBits((float) i15);
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits((float) i11);
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i3 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                case 21:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 28; continue; }
                case 22:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    if (i8 == 0) { block = 29; continue; }
                case 25:
                    if (i12 != 0) { block = 29; continue; }
                case 26:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mVelocityTracker;
                    if (o0 == null) { block = 29; continue; }
                case 27:
                    ((api.android.view.VelocityTracker) o0).clear();
                    block = 29; continue;
                case 28:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 29:
                    if (i12 != i13) { block = 31; continue; }
                case 30:
                    ((api.androidx.core.widget.NestedScrollView) o10).stopNestedScroll(i12);
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                case 31:
                    return i16;
            }
        }
    }

    /** scrollToChild(Landroid/view/View;)V */
    public static void scrollToChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.View) arg1).getDrawingRect(o0);
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(arg1, o0);
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).computeScrollDeltaToGetChildRectOnScreen(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).scrollBy(i0, iA1);
                case 2:
                    return;
            }
        }
    }

    /** scrollToChildRect(Landroid/graphics/Rect;Z)Z */
    public static int scrollToChildRect(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).computeScrollDeltaToGetChildRectOnScreen(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).scrollBy(i0, iA1);
                    block = 7; continue;
                case 6:
                    ((api.androidx.core.widget.NestedScrollView) self).smoothScrollBy(i0, iA1);
                case 7:
                    return i1;
            }
        }
    }

    /** shouldAbsorb(Landroid/widget/EdgeEffect;I)Z */
    public static int shouldAbsorb(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(arg1));
                    i1 = ((api.android.view.View) self).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    arg2 = -arg2;
                    arg2 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).getSplineFlingDistance(arg2));
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA1));
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** smoothScrollBy(IIIZ)V */
    public static void smoothScrollBy(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = api.android.view.animation.AnimationUtils.currentAnimationTimeMillis();
                    l2 = ((api.androidx.core.widget.NestedScrollView) self).mLastScroll;
                    l0 = l0 - l2;
                    l2 = 250L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getHeight();
                    i2 = ((api.android.widget.FrameLayout$LayoutParams) o1).topMargin;
                    i0 = i0 + i2;
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i4 = ((api.android.view.View) self).getScrollY();
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.max(arg1, i0);
                    arg2 = arg2 + i4;
                    arg2 = api.java.lang.Math.min(arg2, i0);
                    arg1 = api.java.lang.Math.max(arg1, arg2);
                    i6 = arg1 - i4;
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i3 = ((api.android.view.View) self).getScrollX();
                    i5 = 0;
                    o5 = null;
                    i7 = arg3;
                    ((api.android.widget.OverScroller) o2).startScroll(i3, i4, i5, i6, i7);
                    ((api.androidx.core.widget.NestedScrollView) self).runAnimatedScroll(arg4);
                    block = 7; continue;
                case 4:
                    oA3 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    arg3 = ((api.android.widget.OverScroller) oA3).isFinished();
                    if (arg3 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.widget.NestedScrollView) self).abortAnimatedScroll();
                case 6:
                    ((api.android.view.View) self).scrollBy(arg1, arg2);
                case 7:
                    lA1 = api.android.view.animation.AnimationUtils.currentAnimationTimeMillis();
                    ((api.androidx.core.widget.NestedScrollView) self).mLastScroll = lA1;
                    return;
            }
        }
    }

    /** stopGlowAnimations(Landroid/view/MotionEvent;)Z */
    public static int stopGlowAnimations(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i0 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o0));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i2 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = ((api.android.view.View) self).getWidth();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o3 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i3 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o3));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i3));
                    i3 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA1));
                    api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    block = 6; continue;
                case 5:
                    i2 = i0;
                case 6:
                    return i2;
            }
        }
    }

    /** addView(Landroid/view/View;)V */
    public static void addView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ScrollView can host only one direct child";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addView(Landroid/view/View;I)V */
    public static void addView$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "ScrollView can host only one direct child";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "ScrollView can host only one direct child";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addView$4(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "ScrollView can host only one direct child";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** arrowScroll(I)Z */
    public static int arrowScroll(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).findFocus();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = api.android.view.FocusFinder.getInstance();
                    o1 = ((api.android.view.FocusFinder) o1).findNextFocus(self, o0, arg1);
                    i2 = ((api.androidx.core.widget.NestedScrollView) self).getMaxScrollAmount();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i5 = ((api.android.view.View) self).getHeight();
                    i5 = ((api.androidx.core.widget.NestedScrollView) self).isWithinDeltaOfScreen(o1, i2, i5);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.View) o1).getDrawingRect(o2);
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(o1, o2);
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i2 = ((api.androidx.core.widget.NestedScrollView) self).computeScrollDeltaToGetChildRectOnScreen(o2);
                    ((api.androidx.core.widget.NestedScrollView) self).scrollBy(i2, i3, i4, i4);
                    ((api.android.view.View) o1).requestFocus(arg1);
                    block = 17; continue;
                case 5:
                    i1 = 33;
                    i5 = 130;
                    if (arg1 != i1) { block = 8; continue; }
                case 6:
                    i1 = ((api.android.view.View) self).getScrollY();
                    if (i1 >= i2) { block = 8; continue; }
                case 7:
                    i2 = ((api.android.view.View) self).getScrollY();
                    block = 11; continue;
                case 8:
                    if (arg1 != i5) { block = 11; continue; }
                case 9:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 <= 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o6 = ((api.android.view.View) o1).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.android.widget.FrameLayout$LayoutParams.class);
                    i1 = ((api.android.view.View) o1).getBottom();
                    i6 = ((api.android.widget.FrameLayout$LayoutParams) o6).bottomMargin;
                    i1 = i1 + i6;
                    i6 = ((api.android.view.View) self).getScrollY();
                    i7 = ((api.android.view.View) self).getHeight();
                    i6 = i6 + i7;
                    i7 = ((api.android.view.View) self).getPaddingBottom();
                    i6 = i6 - i7;
                    i1 = i1 - i6;
                    i2 = api.java.lang.Math.min(i1, i2);
                case 11:
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    return i3;
                case 13:
                    if (arg1 != i5) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = -i2;
                case 16:
                    ((api.androidx.core.widget.NestedScrollView) self).scrollBy(i2, i3, i4, i4);
                case 17:
                    if (o0 == null) { block = 21; continue; }
                case 18:
                    arg1 = ((api.android.view.View) o0).isFocused();
                    if (arg1 == 0) { block = 21; continue; }
                case 19:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).isOffScreen(o0);
                    if (arg1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.android.view.ViewGroup) self).getDescendantFocusability();
                    i0 = 0x20000;
                    ((api.android.view.ViewGroup) self).setDescendantFocusability(i0);
                    ((api.android.view.View) self).requestFocus();
                    ((api.android.view.ViewGroup) self).setDescendantFocusability(arg1);
                case 21:
                    return i4;
            }
        }
    }

    /** computeHorizontalScrollExtent()I */
    public static int computeHorizontalScrollExtent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$computeHorizontalScrollExtent();
        return i0;
    }

    /** computeHorizontalScrollOffset()I */
    public static int computeHorizontalScrollOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$computeHorizontalScrollOffset();
        return i0;
    }

    /** computeHorizontalScrollRange()I */
    public static int computeHorizontalScrollRange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$computeHorizontalScrollRange();
        return i0;
    }

    /** computeScroll()V */
    public static void computeScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    ((api.android.widget.OverScroller) o0).computeScrollOffset();
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).getCurrY();
                    i1 = ((api.androidx.core.widget.NestedScrollView) o10).mLastScrollerY;
                    i1 = i0 - i1;
                    i6 = ((api.androidx.core.widget.NestedScrollView) o10).consumeFlingInVerticalStretch(i1);
                    ((api.androidx.core.widget.NestedScrollView) o10).mLastScrollerY = i0;
                    o3 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    i11 = 1;
                    i12 = 0;
                    o12 = null;
                    ((int[]) o3)[i11] = i12;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i1 = 0;
                    o1 = null;
                    o0 = self;
                    i2 = i6;
                    ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    i0 = ((int[]) o0)[i11];
                    i13 = i6 - i0;
                    i14 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    if (i13 == 0) { block = 4; continue; }
                case 3:
                    i15 = ((api.android.view.View) self).getScrollY();
                    i3 = ((api.android.view.View) self).getScrollX();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    i2 = i13;
                    i4 = i15;
                    i6 = i14;
                    ((api.androidx.core.widget.NestedScrollView) o0).overScrollByCompat(i1, i2, i3, i4, i5, i6, i7, i8, i9);
                    i0 = ((api.android.view.View) self).getScrollY();
                    i2 = i0 - i15;
                    i13 = i13 - i2;
                    o7 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    ((int[]) o7)[i11] = i12;
                    o5 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollOffset;
                    i6 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i4 = i13;
                    ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScrollConsumed;
                    i0 = ((int[]) o0)[i11];
                    i13 = i13 - i0;
                case 4:
                    if (i13 == 0) { block = 14; continue; }
                case 5:
                    i0 = ((api.android.view.View) self).getOverScrollMode();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    if (i0 != i11) { block = 13; continue; }
                case 7:
                    if (i14 <= 0) { block = 13; continue; }
                case 8:
                    if (i13 >= 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowTop;
                    o1 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                    block = 13; continue;
                case 11:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mEdgeGlowBottom;
                    o1 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    i1 = Float.floatToRawIntBits(((api.android.widget.OverScroller) o1).getCurrVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                case 13:
                    ((api.androidx.core.widget.NestedScrollView) self).abortAnimatedScroll();
                case 14:
                    o0 = ((api.androidx.core.widget.NestedScrollView) o10).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                    block = 17; continue;
                case 16:
                    ((api.androidx.core.widget.NestedScrollView) o10).stopNestedScroll(i11);
                case 17:
                    return;
            }
        }
    }

    /** computeScrollDeltaToGetChildRectOnScreen(Landroid/graphics/Rect;)I */
    public static int computeScrollDeltaToGetChildRectOnScreen(Object self, Object arg1) throws Throwable {
        Object o1 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getScrollY();
                    i3 = i2 + i0;
                    i4 = ((api.android.view.View) self).getVerticalFadingEdgeLength();
                    i5 = ((api.android.graphics.Rect) arg1).top;
                    if (i5 <= 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + i4;
                case 4:
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o6 = ((api.android.view.View) o5).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.android.widget.FrameLayout$LayoutParams.class);
                    i7 = ((api.android.graphics.Rect) arg1).bottom;
                    i8 = ((api.android.view.View) o5).getHeight();
                    i9 = ((api.android.widget.FrameLayout$LayoutParams) o6).topMargin;
                    i8 = i8 + i9;
                    i9 = ((api.android.widget.FrameLayout$LayoutParams) o6).bottomMargin;
                    i8 = i8 + i9;
                    if (i7 >= i8) { block = 6; continue; }
                case 5:
                    i4 = i3 - i4;
                    block = 7; continue;
                case 6:
                    i4 = i3;
                case 7:
                    i7 = ((api.android.graphics.Rect) arg1).bottom;
                    if (i7 <= i4) { block = 13; continue; }
                case 8:
                    i8 = ((api.android.graphics.Rect) arg1).top;
                    if (i8 <= i2) { block = 13; continue; }
                case 9:
                    i1 = ((api.android.graphics.Rect) arg1).height();
                    if (i1 <= i0) { block = 11; continue; }
                case 10:
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    iA1 = iA1 - i2;
                    block = 12; continue;
                case 11:
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = iA1 - i4;
                case 12:
                    i0 = ((api.android.view.View) o5).getBottom();
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o6).bottomMargin;
                    i0 = i0 + i1;
                    i0 = i0 - i3;
                    i1 = api.java.lang.Math.min(iA1, i0);
                    block = 19; continue;
                case 13:
                    i3 = ((api.android.graphics.Rect) arg1).top;
                    if (i3 >= i2) { block = 19; continue; }
                case 14:
                    if (i7 >= i4) { block = 19; continue; }
                case 15:
                    i3 = ((api.android.graphics.Rect) arg1).height();
                    if (i3 <= i0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    i4 = i4 - iA1;
                    i1 = i1 - i4;
                    block = 18; continue;
                case 17:
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    i2 = i2 - iA1;
                    i1 = i1 - i2;
                case 18:
                    iA1 = ((api.android.view.View) self).getScrollY();
                    iA1 = -iA1;
                    i1 = api.java.lang.Math.max(i1, iA1);
                case 19:
                    return i1;
            }
        }
    }

    /** computeVerticalScrollExtent()I */
    public static int computeVerticalScrollExtent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$computeVerticalScrollExtent();
        return i0;
    }

    /** computeVerticalScrollOffset()I */
    public static int computeVerticalScrollOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = ((api.android.view.View) self).$parent$computeVerticalScrollOffset();
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** computeVerticalScrollRange()I */
    public static int computeVerticalScrollRange(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 - i2;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.android.widget.FrameLayout$LayoutParams.class);
                    i2 = ((api.android.view.View) o2).getBottom();
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o3).bottomMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.View) self).getScrollY();
                    i1 = i2 - i1;
                    i0 = api.java.lang.Math.max(i0, i1);
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    i2 = i2 - i3;
                    block = 6; continue;
                case 4:
                    if (i3 <= i0) { block = 6; continue; }
                case 5:
                    i3 = i3 - i0;
                    i2 = i2 + i3;
                case 6:
                    return i2;
            }
        }
    }

    /** consumeFlingInVerticalStretch(I)I */
    public static int consumeFlingInVerticalStretch(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getHeight();
                    i1 = 0x3f000000;
                    i2 = 0;
                    o2 = null;
                    i3 = 0x40800000;
                    if (arg1 <= 0) { block = 5; continue; }
                case 1:
                    o4 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i4 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o4));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i2));
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    i2 = -arg1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o3, Float.intBitsToFloat(i2), Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    if (i0 == arg1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o1).finish();
                case 4:
                    arg1 = arg1 - i0;
                    return arg1;
                case 5:
                    if (arg1 >= 0) { block = 10; continue; }
                case 6:
                    o4 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i4 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.getDistance(o4));
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    i2 = Float.floatToRawIntBits((float) arg1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i1 = Float.floatToRawIntBits(api.androidx.core.widget.EdgeEffectCompat.onPullDistance(o3, Float.intBitsToFloat(i2), Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    if (i0 == arg1) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o1).finish();
                case 9:
                    arg1 = arg1 - i0;
                case 10:
                    return arg1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$dispatchKeyEvent(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).executeKeyEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** dispatchNestedFling(FFZ)Z */
    public static int dispatchNestedFling(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3);
        return bits1;
    }

    /** dispatchNestedPreFling(FF)Z */
    public static int dispatchNestedPreFling(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return bits1;
    }

    /** dispatchNestedPreScroll(II[I[I)Z */
    public static int dispatchNestedPreScroll(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedPreScroll(II[I[II)Z */
    public static int dispatchNestedPreScroll$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II[I)V */
    public static void dispatchNestedScroll(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        o7 = arg7;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
        return;
    }

    /** dispatchNestedScroll(IIII[I)Z */
    public static int dispatchNestedScroll$2(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II)Z */
    public static int dispatchNestedScroll$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6);
        return arg1;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    i0 = ((api.android.view.View) self).getScrollY();
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 9; continue; }
                case 1:
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getHeight();
                    i5 = api.java.lang.Math.min(i2, i0);
                    i6 = api.androidx.core.widget.NestedScrollView$Api21Impl.getClipToPadding(self);
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i7 = ((api.android.view.View) self).getPaddingRight();
                    i6 = i6 + i7;
                    i3 = i3 - i6;
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    block = 4; continue;
                case 3:
                    i6 = i2;
                case 4:
                    i7 = api.androidx.core.widget.NestedScrollView$Api21Impl.getClipToPadding(self);
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    i7 = ((api.android.view.View) self).getPaddingTop();
                    i8 = ((api.android.view.View) self).getPaddingBottom();
                    i7 = i7 + i8;
                    i4 = i4 - i7;
                    i7 = ((api.android.view.View) self).getPaddingTop();
                    i5 = i5 + i7;
                case 6:
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5));
                    o5 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    ((api.android.widget.EdgeEffect) o5).setSize(i3, i4);
                    o3 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowTop;
                    i3 = ((api.android.widget.EdgeEffect) o3).draw(arg1);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 8:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                case 9:
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    if (i1 != 0) { block = 17; continue; }
                case 10:
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getHeight();
                    i5 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i0 = api.java.lang.Math.max(i5, i0);
                    i0 = i0 + i4;
                    i5 = api.androidx.core.widget.NestedScrollView$Api21Impl.getClipToPadding(self);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 + i5;
                    i3 = i3 - i2;
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                case 12:
                    i5 = api.androidx.core.widget.NestedScrollView$Api21Impl.getClipToPadding(self);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 + i6;
                    i4 = i4 - i5;
                    i5 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 - i5;
                case 14:
                    i2 = i2 - i3;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i3);
                    i2 = 0;
                    o2 = null;
                    i5 = 0x43340000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    ((api.android.widget.EdgeEffect) o0).setSize(i3, i4);
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mEdgeGlowBottom;
                    i0 = ((api.android.widget.EdgeEffect) o0).draw(arg1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 16:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                case 17:
                    return;
            }
        }
    }

    /** executeKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int executeKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.graphics.Rect) o0).setEmpty();
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).canScroll();
                    i1 = 0;
                    o1 = null;
                    i2 = 130;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).isFocused();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    iA1 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i0 = 4;
                    if (iA1 == i0) { block = 9; continue; }
                case 3:
                    arg1 = ((api.android.view.View) self).findFocus();
                    if (arg1 != self) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    o0 = api.android.view.FocusFinder.getInstance();
                    arg1 = ((api.android.view.FocusFinder) o0).findNextFocus(self, arg1, i2);
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    if (arg1 == self) { block = 9; continue; }
                case 7:
                    iA1 = ((api.android.view.View) arg1).requestFocus(i2);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                case 9:
                    return i1;
                case 10:
                    i0 = ((api.android.view.KeyEvent) arg1).getAction();
                    if (i0 != 0) { block = 32; continue; }
                case 11:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i3 = 19;
                    i4 = 33;
                    if (i0 == i3) { block = 29; continue; }
                case 12:
                    i3 = 20;
                    if (i0 == i3) { block = 26; continue; }
                case 13:
                    i3 = 62;
                    if (i0 == i3) { block = 23; continue; }
                case 14:
                    iA1 = 92;
                    if (i0 == iA1) { block = 22; continue; }
                case 15:
                    iA1 = 93;
                    if (i0 == iA1) { block = 21; continue; }
                case 16:
                    iA1 = 122;
                    if (i0 == iA1) { block = 20; continue; }
                case 17:
                    iA1 = 123;
                    if (i0 == iA1) { block = 19; continue; }
                case 18:
                    block = 32; continue;
                case 19:
                    ((api.androidx.core.widget.NestedScrollView) self).pageScroll(i2);
                    block = 32; continue;
                case 20:
                    ((api.androidx.core.widget.NestedScrollView) self).pageScroll(i4);
                    block = 32; continue;
                case 21:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).fullScroll(i2);
                    block = 32; continue;
                case 22:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).fullScroll(i4);
                    block = 32; continue;
                case 23:
                    iA1 = ((api.android.view.KeyEvent) arg1).isShiftPressed();
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    i2 = i4;
                case 25:
                    ((api.androidx.core.widget.NestedScrollView) self).pageScroll(i2);
                    block = 32; continue;
                case 26:
                    iA1 = ((api.android.view.KeyEvent) arg1).isAltPressed();
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).fullScroll(i2);
                    block = 32; continue;
                case 28:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).arrowScroll(i2);
                    block = 32; continue;
                case 29:
                    iA1 = ((api.android.view.KeyEvent) arg1).isAltPressed();
                    if (iA1 == 0) { block = 31; continue; }
                case 30:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).fullScroll(i4);
                    block = 32; continue;
                case 31:
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).arrowScroll(i4);
                case 32:
                    return i1;
            }
        }
    }

    /** fling(I)V */
    public static void fling(Object self, int arg1) throws Throwable {
        Object o1 = null, o4 = null, o6 = null, o7 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i2 = ((api.android.view.View) self).getScrollX();
                    i3 = ((api.android.view.View) self).getScrollY();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = -2147483648;
                    i9 = 0x7fffffff;
                    i5 = arg1;
                    ((api.android.widget.OverScroller) o1).fling(i2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
                    arg1 = 1;
                    ((api.androidx.core.widget.NestedScrollView) self).runAnimatedScroll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** fullScroll(I)Z */
    public static int fullScroll(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 130;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i3 = ((api.android.view.View) self).getHeight();
                    o4 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.graphics.Rect) o4).top = i1;
                    ((api.android.graphics.Rect) o4).bottom = i3;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i0 = i0 - i2;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    o2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i0 = ((api.android.view.View) o0).getBottom();
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i1;
                    ((api.android.graphics.Rect) o2).bottom = i0;
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i1 = ((api.android.graphics.Rect) o0).bottom;
                    i1 = i1 - i3;
                    ((api.android.graphics.Rect) o0).top = i1;
                case 6:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i1 = ((api.android.graphics.Rect) o0).top;
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).scrollAndFocus(arg1, i1, i0);
                    return arg1;
            }
        }
    }

    /** getBottomFadingEdgeStrength()F */
    public static float getBottomFadingEdgeStrength(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i2 = ((api.android.view.View) self).getVerticalFadingEdgeLength();
                    i3 = ((api.android.view.View) self).getHeight();
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 - i4;
                    i0 = ((api.android.view.View) o0).getBottom();
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                    i1 = ((api.android.view.View) self).getScrollY();
                    i0 = i0 - i1;
                    i0 = i0 - i3;
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = 0x3f800000;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getMaxScrollAmount()I */
    public static int getMaxScrollAmount(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).getHeight();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 0x3f000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** getNestedScrollAxes()I */
    public static int getNestedScrollAxes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mParentHelper;
        i0 = ((api.androidx.core.view.NestedScrollingParentHelper) o0).getNestedScrollAxes();
        return i0;
    }

    /** getScrollRange()I */
    public static int getScrollRange(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.widget.FrameLayout$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getHeight();
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o2).topMargin;
                    i0 = i0 + i3;
                    i2 = ((api.android.widget.FrameLayout$LayoutParams) o2).bottomMargin;
                    i0 = i0 + i2;
                    i2 = ((api.android.view.View) self).getHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    i0 = i0 - i2;
                    i1 = api.java.lang.Math.max(i1, i0);
                case 2:
                    return i1;
            }
        }
    }

    /** getTopFadingEdgeStrength()F */
    public static float getTopFadingEdgeStrength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = ((api.android.view.View) self).getVerticalFadingEdgeLength();
                    i1 = ((api.android.view.View) self).getScrollY();
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i1);
                case 4:
                    i0 = 0x3f800000;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getVerticalScrollFactorCompat()F */
    public static float getVerticalScrollFactorCompat(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).mVerticalScrollFactor);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = ((api.android.content.Context) o1).getTheme();
                    i3 = 0x101004d;
                    i4 = 1;
                    i2 = ((api.android.content.res.Resources$Theme) o2).resolveAttribute(i3, o0, i4);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    i0 = Float.floatToRawIntBits(((api.android.util.TypedValue) o0).getDimension(o1));
                    ((api.androidx.core.widget.NestedScrollView) self).mVerticalScrollFactor = Float.intBitsToFloat(i0);
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Expected theme to define listPreferredItemHeight.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).mVerticalScrollFactor);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** hasNestedScrollingParent()Z */
    public static int hasNestedScrollingParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.core.widget.NestedScrollView) self).hasNestedScrollingParent(i0);
        return i0;
    }

    /** hasNestedScrollingParent(I)Z */
    public static int hasNestedScrollingParent$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).hasNestedScrollingParent(arg1);
        return arg1;
    }

    /** isFillViewport()Z */
    public static int isFillViewport(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.widget.NestedScrollView) self).mFillViewport;
        return i0;
    }

    /** isNestedScrollingEnabled()Z */
    public static int isNestedScrollingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).isNestedScrollingEnabled();
        return i0;
    }

    /** isSmoothScrollingEnabled()Z */
    public static int isSmoothScrollingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.widget.NestedScrollView) self).mSmoothScrollingEnabled;
        return i0;
    }

    /** measureChild(Landroid/view/View;II)V */
    public static void measureChild(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0;
        oA3 = ((api.android.view.View) arg1).getLayoutParams();
        i0 = ((api.android.view.View) self).getPaddingLeft();
        i1 = ((api.android.view.View) self).getPaddingRight();
        i0 = i0 + i1;
        arg3 = ((api.android.view.ViewGroup$LayoutParams) oA3).width;
        arg2 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, i0, arg3);
        arg3 = 0;
        oA3 = null;
        arg3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, arg3);
        ((api.android.view.View) arg1).measure(arg2, arg3);
        return;
    }

    /** measureChildWithMargins(Landroid/view/View;IIII)V */
    public static void measureChildWithMargins(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA4 = null;
        int i0 = 0;
        oA4 = ((api.android.view.View) arg1).getLayoutParams();
        oA4 = bridge.Runtime.cast(oA4, api.android.view.ViewGroup$MarginLayoutParams.class);
        arg5 = ((api.android.view.View) self).getPaddingLeft();
        i0 = ((api.android.view.View) self).getPaddingRight();
        arg5 = arg5 + i0;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) oA4).leftMargin;
        arg5 = arg5 + i0;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) oA4).rightMargin;
        arg5 = arg5 + i0;
        arg5 = arg5 + arg3;
        arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) oA4).width;
        arg2 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, arg5, arg3);
        arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) oA4).topMargin;
        arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) oA4).bottomMargin;
        arg3 = arg3 + arg4;
        arg4 = 0;
        oA4 = null;
        arg3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, arg4);
        ((api.android.view.View) arg1).measure(arg2, arg3);
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).mIsLaidOut = i0;
        return;
    }

    /** onGenericMotionEvent(Landroid/view/MotionEvent;)Z */
    public static int onGenericMotionEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 11; continue; }
                case 1:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (i0 != 0) { block = 11; continue; }
                case 2:
                    i0 = 2;
                    i1 = api.androidx.core.view.MotionEventCompat.isFromSource(arg1, i0);
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 9;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i0));
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = (int) Float.intBitsToFloat(i4);
                    block = 7; continue;
                case 4:
                    i1 = 0x400000;
                    i1 = api.androidx.core.view.MotionEventCompat.isFromSource(arg1, i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 26;
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i1));
                    i5 = ((api.android.view.View) self).getWidth();
                    i0 = i5 / 2;
                    i6 = i4;
                    i4 = i0;
                    i0 = i1;
                    i1 = i6;
                    block = 7; continue;
                case 6:
                    i0 = i2;
                    i4 = i0;
                    i1 = i3;
                case 7:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 11; continue; }
                case 8:
                    i2 = Float.floatToRawIntBits(((api.androidx.core.widget.NestedScrollView) self).getVerticalScrollFactorCompat());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = 8194;
                    i2 = api.androidx.core.view.MotionEventCompat.isFromSource(arg1, i2);
                    i1 = -i1;
                    i3 = 1;
                    ((api.androidx.core.widget.NestedScrollView) self).scrollBy(i1, i4, i3, i2);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mDifferentialMotionFlingController;
                    ((api.androidx.core.view.DifferentialMotionFlingController) o1).onMotionEvent(arg1, i0);
                case 10:
                    return i3;
                case 11:
                    return i2;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i1 = 1;
                    i2 = 2;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    i3 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = i0 & 255;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 21; continue; }
                case 4:
                    i4 = -1;
                    if (i0 == i1) { block = 18; continue; }
                case 5:
                    if (i0 == i2) { block = 10; continue; }
                case 6:
                    i1 = 3;
                    if (i0 == i1) { block = 18; continue; }
                case 7:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    block = 32; continue;
                case 9:
                    ((api.androidx.core.widget.NestedScrollView) self).onSecondaryPointerUp(arg1);
                    block = 32; continue;
                case 10:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    if (i0 != i4) { block = 12; continue; }
                case 11:
                    block = 32; continue;
                case 12:
                    i5 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    if (i5 != i4) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Invalid pointerId=";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    o0 = " in onInterceptTouchEvent";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "NestedScrollView";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, arg1);
                    block = 32; continue;
                case 14:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i5));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i4 = ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY;
                    i4 = i0 - i4;
                    i4 = api.java.lang.Math.abs(i4);
                    i5 = ((api.androidx.core.widget.NestedScrollView) self).mTouchSlop;
                    if (i4 <= i5) { block = 32; continue; }
                case 15:
                    i4 = ((api.androidx.core.widget.NestedScrollView) self).getNestedScrollAxes();
                    i2 = i2 & i4;
                    if (i2 != 0) { block = 32; continue; }
                case 16:
                    ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i1;
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = i0;
                    ((api.androidx.core.widget.NestedScrollView) self).initVelocityTrackerIfNotExists();
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                    ((api.androidx.core.widget.NestedScrollView) self).mNestedYOffset = i3;
                    arg1 = ((api.android.view.View) self).getParent();
                    if (arg1 == null) { block = 32; continue; }
                case 17:
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i1);
                    block = 32; continue;
                case 18:
                    ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i3;
                    ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = i4;
                    ((api.androidx.core.widget.NestedScrollView) self).recycleVelocityTracker();
                    o4 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i5 = ((api.android.view.View) self).getScrollX();
                    i6 = ((api.android.view.View) self).getScrollY();
                    i9 = 0;
                    o9 = null;
                    i10 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    iA1 = ((api.android.widget.OverScroller) o4).springBack(i5, i6, i7, i8, i9, i10);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 20:
                    ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(i3);
                    block = 32; continue;
                case 21:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i4 = ((api.androidx.core.widget.NestedScrollView) self).inChild(i4, i0);
                    if (i4 != 0) { block = 27; continue; }
                case 22:
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).stopGlowAnimations(arg1);
                    if (iA1 != 0) { block = 26; continue; }
                case 23:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    iA1 = ((api.android.widget.OverScroller) arg1).isFinished();
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i1 = i3;
                case 26:
                    ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i1;
                    ((api.androidx.core.widget.NestedScrollView) self).recycleVelocityTracker();
                    block = 32; continue;
                case 27:
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = i0;
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerId(i3);
                    ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = i0;
                    ((api.androidx.core.widget.NestedScrollView) self).initOrResetVelocityTracker();
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    ((api.android.widget.OverScroller) o0).computeScrollOffset();
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).stopGlowAnimations(arg1);
                    if (iA1 != 0) { block = 31; continue; }
                case 28:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    iA1 = ((api.android.widget.OverScroller) arg1).isFinished();
                    if (iA1 != 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i1 = i3;
                case 31:
                    ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i1;
                    ((api.androidx.core.widget.NestedScrollView) self).startNestedScroll(i2, i3);
                case 32:
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    return iA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.core.widget.NestedScrollView) self).mIsLayoutDirty = arg1;
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mChildToScrollTo;
                    if (oA2 == null) { block = 3; continue; }
                case 1:
                    arg2 = api.androidx.core.widget.NestedScrollView.isViewDescendantOf(oA2, self);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mChildToScrollTo;
                    ((api.androidx.core.widget.NestedScrollView) self).scrollToChild(oA2);
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.core.widget.NestedScrollView) self).mChildToScrollTo = oA2;
                    arg4 = ((api.androidx.core.widget.NestedScrollView) self).mIsLaidOut;
                    if (arg4 != 0) { block = 10; continue; }
                case 4:
                    oA4 = ((api.androidx.core.widget.NestedScrollView) self).mSavedState;
                    if (oA4 == null) { block = 6; continue; }
                case 5:
                    arg4 = ((api.android.view.View) self).getScrollX();
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mSavedState;
                    i0 = ((api.androidx.core.widget.NestedScrollView$SavedState) o0).scrollPosition;
                    ((api.androidx.core.widget.NestedScrollView) self).scrollTo(arg4, i0);
                    ((api.androidx.core.widget.NestedScrollView) self).mSavedState = oA2;
                case 6:
                    arg2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg2 <= 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    oA2 = ((api.android.view.View) oA1).getLayoutParams();
                    oA2 = bridge.Runtime.cast(oA2, api.android.widget.FrameLayout$LayoutParams.class);
                    arg1 = ((api.android.view.View) oA1).getMeasuredHeight();
                    arg4 = ((api.android.widget.FrameLayout$LayoutParams) oA2).topMargin;
                    arg1 = arg1 + arg4;
                    arg2 = ((api.android.widget.FrameLayout$LayoutParams) oA2).bottomMargin;
                    arg1 = arg1 + arg2;
                case 8:
                    arg5 = arg5 - arg3;
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    arg5 = arg5 - arg2;
                    arg2 = ((api.android.view.View) self).getPaddingBottom();
                    arg5 = arg5 - arg2;
                    arg2 = ((api.android.view.View) self).getScrollY();
                    arg1 = api.androidx.core.widget.NestedScrollView.clamp(arg2, arg5, arg1);
                    if (arg1 == arg2) { block = 10; continue; }
                case 9:
                    arg2 = ((api.android.view.View) self).getScrollX();
                    ((api.androidx.core.widget.NestedScrollView) self).scrollTo(arg2, arg1);
                case 10:
                    arg1 = ((api.android.view.View) self).getScrollX();
                    arg2 = ((api.android.view.View) self).getScrollY();
                    ((api.androidx.core.widget.NestedScrollView) self).scrollTo(arg1, arg2);
                    arg1 = 1;
                    ((api.androidx.core.widget.NestedScrollView) self).mIsLaidOut = arg1;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mFillViewport;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (arg2 <= 0) { block = 7; continue; }
                case 5:
                    arg2 = 0;
                    oA2 = null;
                    oA2 = ((api.android.view.ViewGroup) self).getChildAt(arg2);
                    o0 = ((api.android.view.View) oA2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
                    i1 = ((api.android.view.View) oA2).getMeasuredHeight();
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o0).topMargin;
                    i2 = i2 - i3;
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o0).bottomMargin;
                    i2 = i2 - i3;
                    if (i1 >= i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 + i3;
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o0).leftMargin;
                    i1 = i1 + i3;
                    i3 = ((api.android.widget.FrameLayout$LayoutParams) o0).rightMargin;
                    i1 = i1 + i3;
                    i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).width;
                    arg1 = api.android.view.ViewGroup.getChildMeasureSpec(arg1, i1, i0);
                    i0 = 0x40000000;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i0);
                    ((api.android.view.View) oA2).measure(arg1, i0);
                case 7:
                    return;
            }
        }
    }

    /** onNestedFling(Landroid/view/View;FFZ)Z */
    public static int onNestedFling(Object self, Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    bits2 = 1;
                    ((api.androidx.core.widget.NestedScrollView) self).dispatchNestedFling(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits3), bits2);
                    iA1 = (int) Float.intBitsToFloat(bits3);
                    ((api.androidx.core.widget.NestedScrollView) self).fling(iA1);
                    return bits2;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onNestedPreFling(Landroid/view/View;FF)Z */
    public static int onNestedPreFling(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        iA1 = ((api.androidx.core.widget.NestedScrollView) self).dispatchNestedPreFling(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
        return iA1;
    }

    /** onNestedPreScroll(Landroid/view/View;II[I)V */
    public static void onNestedPreScroll(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        o4 = arg4;
        ((api.androidx.core.widget.NestedScrollView) o0).onNestedPreScroll(o1, i2, i3, o4, i5);
        return;
    }

    /** onNestedPreScroll(Landroid/view/View;II[II)V */
    public static void onNestedPreScroll$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        o0 = self;
        i1 = arg2;
        i2 = arg3;
        o3 = arg4;
        i5 = arg5;
        ((api.androidx.core.widget.NestedScrollView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIII)V */
    public static void onNestedScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.core.widget.NestedScrollView) self).onNestedScrollInternal(arg5, iA1, oA2);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII)V */
    public static void onNestedScroll$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.widget.NestedScrollView) self).onNestedScrollInternal(arg5, arg6, arg1);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        ((api.androidx.core.widget.NestedScrollView) self).onNestedScrollInternal(arg5, arg6, arg7);
        return;
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;I)V */
    public static void onNestedScrollAccepted(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).onNestedScrollAccepted(arg1, arg2, arg3, i0);
        return;
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;II)V */
    public static void onNestedScrollAccepted$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mParentHelper;
        ((api.androidx.core.view.NestedScrollingParentHelper) o0).onNestedScrollAccepted(arg1, arg2, arg3, arg4);
        iA1 = 2;
        ((api.androidx.core.widget.NestedScrollView) self).startNestedScroll(iA1, arg4);
        return;
    }

    /** onOverScrolled(IIZZ)V */
    public static void onOverScrolled(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$scrollTo(arg1, arg2);
        return;
    }

    /** onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z */
    public static int onRequestFocusInDescendants(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 130;
                    block = 4; continue;
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 33;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    o0 = api.android.view.FocusFinder.getInstance();
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.view.FocusFinder) o0).findNextFocus(self, o1, arg1);
                    block = 7; continue;
                case 6:
                    o0 = api.android.view.FocusFinder.getInstance();
                    o0 = ((api.android.view.FocusFinder) o0).findNextFocusFromRect(self, arg2, arg1);
                case 7:
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    i2 = ((api.androidx.core.widget.NestedScrollView) self).isOffScreen(o0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    arg1 = ((api.android.view.View) o0).requestFocus(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.widget.NestedScrollView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.widget.NestedScrollView$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    ((api.androidx.core.widget.NestedScrollView) self).mSavedState = arg1;
                    ((api.androidx.core.widget.NestedScrollView) self).requestLayout();
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.androidx.core.widget.NestedScrollView$SavedState.$allocate();
        ((api.androidx.core.widget.NestedScrollView$SavedState) o1).$init(o0);
        i0 = ((api.android.view.View) self).getScrollY();
        ((api.androidx.core.widget.NestedScrollView$SavedState) o1).scrollPosition = i0;
        return o1;
    }

    /** onScrollChanged(IIII)V */
    public static void onScrollChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onScrollChanged(arg1, arg2, arg3, arg4);
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mOnScrollChangeListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = self;
                    i2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    ((api.androidx.core.widget.NestedScrollView$OnScrollChangeListener) o0).onScrollChange(o1, i2, i3, i4, i5);
                case 2:
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
                    oA1 = ((api.android.view.View) self).findFocus();
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    if (self != oA1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    arg2 = ((api.androidx.core.widget.NestedScrollView) self).isWithinDeltaOfScreen(oA1, arg2, arg4);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.View) oA1).getDrawingRect(oA2);
                    oA2 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(oA1, oA2);
                    oA1 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).computeScrollDeltaToGetChildRectOnScreen(oA1);
                    ((api.androidx.core.widget.NestedScrollView) self).doScrollY(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;I)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.core.widget.NestedScrollView) self).onStartNestedScroll(arg1, arg2, arg3, i0);
        return iA1;
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = arg3 & 2;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onStopNestedScroll(Landroid/view/View;)V */
    public static void onStopNestedScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).onStopNestedScroll(arg1, i0);
        return;
    }

    /** onStopNestedScroll(Landroid/view/View;I)V */
    public static void onStopNestedScroll$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mParentHelper;
        ((api.androidx.core.view.NestedScrollingParentHelper) o0).onStopNestedScroll(arg1, arg2);
        ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(arg2);
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.widget.NestedScrollView) self).initVelocityTrackerIfNotExists();
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.widget.NestedScrollView) self).mNestedYOffset = i1;
                case 2:
                    o2 = api.android.view.MotionEvent.obtain(arg1);
                    i3 = ((api.androidx.core.widget.NestedScrollView) self).mNestedYOffset;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.view.MotionEvent) o2).offsetLocation(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    i3 = 1;
                    if (i0 == 0) { block = 34; continue; }
                case 3:
                    if (i0 == i3) { block = 27; continue; }
                case 4:
                    i4 = 2;
                    if (i0 == i4) { block = 16; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    block = 42; continue;
                case 9:
                    ((api.androidx.core.widget.NestedScrollView) self).onSecondaryPointerUp(arg1);
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = iA1;
                    block = 42; continue;
                case 10:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = i1;
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId = iA1;
                    block = 42; continue;
                case 11:
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (iA1 == 0) { block = 15; continue; }
                case 12:
                    iA1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (iA1 <= 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i5 = ((api.android.view.View) self).getScrollX();
                    i6 = ((api.android.view.View) self).getScrollY();
                    i9 = 0;
                    o9 = null;
                    i10 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    iA1 = ((api.android.widget.OverScroller) o4).springBack(i5, i6, i7, i8, i9, i10);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 15:
                    ((api.androidx.core.widget.NestedScrollView) self).endTouchDrag();
                    block = 42; continue;
                case 16:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    i4 = -1;
                    if (i0 != i4) { block = 18; continue; }
                case 17:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Invalid pointerId=";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    o0 = " in onTouchEvent";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "NestedScrollView";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, arg1);
                    block = 42; continue;
                case 18:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i5 = ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY;
                    i5 = i5 - i4;
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).releaseVerticalGlow(i5, Float.intBitsToFloat(i6));
                    i5 = i5 - i6;
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (i6 != 0) { block = 25; continue; }
                case 19:
                    i6 = api.java.lang.Math.abs(i5);
                    i7 = ((api.androidx.core.widget.NestedScrollView) self).mTouchSlop;
                    if (i6 <= i7) { block = 25; continue; }
                case 20:
                    o6 = ((api.android.view.View) self).getParent();
                    if (o6 == null) { block = 22; continue; }
                case 21:
                    ((api.android.view.ViewParent) o6).requestDisallowInterceptTouchEvent(i3);
                case 22:
                    ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged = i3;
                    if (i5 <= 0) { block = 24; continue; }
                case 23:
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).mTouchSlop;
                    i5 = i5 - i6;
                    block = 25; continue;
                case 24:
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).mTouchSlop;
                    i5 = i5 + i6;
                case 25:
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (i6 == 0) { block = 42; continue; }
                case 26:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.core.widget.NestedScrollView) self).scrollBy(i5, iA1, i1, i1);
                    i4 = i4 - iA1;
                    ((api.androidx.core.widget.NestedScrollView) self).mLastMotionY = i4;
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mNestedYOffset;
                    i0 = i0 + iA1;
                    ((api.androidx.core.widget.NestedScrollView) self).mNestedYOffset = i0;
                    block = 42; continue;
                case 27:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mMaximumVelocity;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 1000;
                    ((api.android.view.VelocityTracker) arg1).computeCurrentVelocity(i1, Float.intBitsToFloat(i0));
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mActivePointerId;
                    iA1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) arg1).getYVelocity(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    i0 = api.java.lang.Math.abs(iA1);
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).mMinimumVelocity;
                    if (i0 < i1) { block = 31; continue; }
                case 28:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).edgeEffectFling(iA1);
                    if (i0 != 0) { block = 33; continue; }
                case 29:
                    iA1 = -iA1;
                    i0 = Float.floatToRawIntBits((float) iA1);
                    i1 = ((api.androidx.core.widget.NestedScrollView) self).dispatchNestedPreFling(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                    if (i1 != 0) { block = 33; continue; }
                case 30:
                    ((api.androidx.core.widget.NestedScrollView) self).dispatchNestedFling(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0), i3);
                    ((api.androidx.core.widget.NestedScrollView) self).fling(iA1);
                    block = 33; continue;
                case 31:
                    o5 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i6 = ((api.android.view.View) self).getScrollX();
                    i7 = ((api.android.view.View) self).getScrollY();
                    i10 = 0;
                    o10 = null;
                    i11 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    iA1 = ((api.android.widget.OverScroller) o5).springBack(i6, i7, i8, i9, i10, i11);
                    if (iA1 == 0) { block = 33; continue; }
                case 32:
                    ((api.android.view.View) self).postInvalidateOnAnimation();
                case 33:
                    ((api.androidx.core.widget.NestedScrollView) self).endTouchDrag();
                    block = 42; continue;
                case 34:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 != 0) { block = 36; continue; }
                case 35:
                    return i1;
                case 36:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mIsBeingDragged;
                    if (i0 == 0) { block = 39; continue; }
                case 37:
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 39; continue; }
                case 38:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i3);
                case 39:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mScroller;
                    i0 = ((api.android.widget.OverScroller) o0).isFinished();
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    ((api.androidx.core.widget.NestedScrollView) self).abortAnimatedScroll();
                case 41:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    ((api.androidx.core.widget.NestedScrollView) self).initializeTouchDrag(i0, iA1);
                case 42:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).mVelocityTracker;
                    if (arg1 == null) { block = 44; continue; }
                case 43:
                    ((api.android.view.VelocityTracker) arg1).addMovement(o2);
                case 44:
                    ((api.android.view.MotionEvent) o2).recycle();
                    return i3;
            }
        }
    }

    /** overScrollByCompat(IIIIIIIIZ)Z */
    public static int overScrollByCompat(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o4 = null, o7 = null, o8 = null, o10 = null, o11 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.android.view.View) self).getOverScrollMode();
                    i2 = ((api.androidx.core.widget.NestedScrollView) self).computeHorizontalScrollRange();
                    i3 = ((api.androidx.core.widget.NestedScrollView) self).computeHorizontalScrollExtent();
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    i2 = i5;
                    block = 3; continue;
                case 2:
                    i2 = i4;
                case 3:
                    i3 = ((api.androidx.core.widget.NestedScrollView) self).computeVerticalScrollRange();
                    i6 = ((api.androidx.core.widget.NestedScrollView) self).computeVerticalScrollExtent();
                    if (i3 <= i6) { block = 5; continue; }
                case 4:
                    i3 = i5;
                    block = 6; continue;
                case 5:
                    i3 = i4;
                case 6:
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    if (i1 != i5) { block = 10; continue; }
                case 8:
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = i4;
                    block = 12; continue;
                case 11:
                    i2 = i5;
                case 12:
                    if (i1 == 0) { block = 17; continue; }
                case 13:
                    if (i1 != i5) { block = 16; continue; }
                case 14:
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = i4;
                    block = 18; continue;
                case 17:
                    i1 = i5;
                case 18:
                    i3 = arg3 + arg1;
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    i2 = i4;
                    block = 21; continue;
                case 20:
                    i2 = arg7;
                case 21:
                    i6 = arg4 + arg2;
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    i1 = i4;
                    block = 24; continue;
                case 23:
                    i1 = arg8;
                case 24:
                    i7 = -i2;
                    i2 = i2 + arg5;
                    i8 = -i1;
                    i1 = i1 + arg6;
                    if (i3 <= i2) { block = 26; continue; }
                case 25:
                    i3 = i2;
                    i2 = i5;
                    block = 29; continue;
                case 26:
                    if (i3 >= i7) { block = 28; continue; }
                case 27:
                    i2 = i5;
                    i3 = i7;
                    block = 29; continue;
                case 28:
                    i2 = i4;
                case 29:
                    if (i6 <= i1) { block = 31; continue; }
                case 30:
                    i6 = i1;
                    i1 = i5;
                    block = 34; continue;
                case 31:
                    if (i6 >= i8) { block = 33; continue; }
                case 32:
                    i1 = i5;
                    i6 = i8;
                    block = 34; continue;
                case 33:
                    i1 = i4;
                case 34:
                    if (i1 == 0) { block = 37; continue; }
                case 35:
                    i7 = ((api.androidx.core.widget.NestedScrollView) self).hasNestedScrollingParent(i5);
                    if (i7 != 0) { block = 37; continue; }
                case 36:
                    o7 = ((api.androidx.core.widget.NestedScrollView) o0).mScroller;
                    i8 = 0;
                    o8 = null;
                    i9 = ((api.androidx.core.widget.NestedScrollView) self).getScrollRange();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    oA1 = o7;
                    arg2 = i3;
                    arg3 = i6;
                    arg4 = i10;
                    arg5 = i11;
                    arg6 = i8;
                    arg7 = i9;
                    ((api.android.widget.OverScroller) oA1).springBack(arg2, arg3, arg4, arg5, arg6, arg7);
                case 37:
                    ((api.androidx.core.widget.NestedScrollView) self).onOverScrolled(i3, i6, i2, i1);
                    if (i2 != 0) { block = 39; continue; }
                case 38:
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    i4 = i5;
                case 40:
                    return i4;
            }
        }
    }

    /** pageScroll(I)Z */
    public static int pageScroll(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 130;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i3 = ((api.android.view.View) self).getHeight();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i1 = ((api.android.view.View) self).getScrollY();
                    i1 = i1 + i3;
                    ((api.android.graphics.Rect) o0).top = i1;
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 <= 0) { block = 9; continue; }
                case 5:
                    i0 = i0 - i2;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getBottom();
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i1;
                    o1 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i2 = i2 + i3;
                    if (i2 <= i0) { block = 9; continue; }
                case 6:
                    i0 = i0 - i3;
                    ((api.android.graphics.Rect) o1).top = i0;
                    block = 9; continue;
                case 7:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i2 = ((api.android.view.View) self).getScrollY();
                    i2 = i2 - i3;
                    ((api.android.graphics.Rect) o0).top = i2;
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i2 = ((api.android.graphics.Rect) o0).top;
                    if (i2 >= 0) { block = 9; continue; }
                case 8:
                    ((api.android.graphics.Rect) o0).top = i1;
                case 9:
                    o0 = ((api.androidx.core.widget.NestedScrollView) self).mTempRect;
                    i1 = ((api.android.graphics.Rect) o0).top;
                    i3 = i3 + i1;
                    ((api.android.graphics.Rect) o0).bottom = i3;
                    arg1 = ((api.androidx.core.widget.NestedScrollView) self).scrollAndFocus(arg1, i1, i3);
                    return arg1;
            }
        }
    }

    /** requestChildFocus(Landroid/view/View;Landroid/view/View;)V */
    public static void requestChildFocus(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mIsLayoutDirty;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.widget.NestedScrollView) self).scrollToChild(arg2);
                    block = 3; continue;
                case 2:
                    ((api.androidx.core.widget.NestedScrollView) self).mChildToScrollTo = arg2;
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$requestChildFocus(arg1, arg2);
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getLeft();
        i1 = ((api.android.view.View) arg1).getScrollX();
        i0 = i0 - i1;
        i1 = ((api.android.view.View) arg1).getTop();
        iA1 = ((api.android.view.View) arg1).getScrollY();
        i1 = i1 - iA1;
        ((api.android.graphics.Rect) arg2).offset(i0, i1);
        iA1 = ((api.androidx.core.widget.NestedScrollView) self).scrollToChildRect(arg2, arg3);
        return iA1;
    }

    /** requestDisallowInterceptTouchEvent(Z)V */
    public static void requestDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.widget.NestedScrollView) self).recycleVelocityTracker();
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$requestDisallowInterceptTouchEvent(arg1);
                    return;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.widget.NestedScrollView) self).mIsLayoutDirty = i0;
        ((api.android.view.View) self).$parent$requestLayout();
        return;
    }

    /** scrollTo(II)V */
    public static void scrollTo(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout$LayoutParams.class);
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) o0).getWidth();
                    i4 = ((api.android.widget.FrameLayout$LayoutParams) o1).leftMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.widget.FrameLayout$LayoutParams) o1).rightMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.view.View) self).getHeight();
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i4 = i4 - i5;
                    i5 = ((api.android.view.View) self).getPaddingBottom();
                    i4 = i4 - i5;
                    i0 = ((api.android.view.View) o0).getHeight();
                    i5 = ((api.android.widget.FrameLayout$LayoutParams) o1).topMargin;
                    i0 = i0 + i5;
                    i1 = ((api.android.widget.FrameLayout$LayoutParams) o1).bottomMargin;
                    i0 = i0 + i1;
                    arg1 = api.androidx.core.widget.NestedScrollView.clamp(arg1, i2, i3);
                    arg2 = api.androidx.core.widget.NestedScrollView.clamp(arg2, i4, i0);
                    i0 = ((api.android.view.View) self).getScrollX();
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getScrollY();
                    if (arg2 == i0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).$parent$scrollTo(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setFillViewport(Z)V */
    public static void setFillViewport(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.widget.NestedScrollView) self).mFillViewport;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.widget.NestedScrollView) self).mFillViewport = arg1;
                    ((api.androidx.core.widget.NestedScrollView) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setNestedScrollingEnabled(Z)V */
    public static void setNestedScrollingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).setNestedScrollingEnabled(arg1);
        return;
    }

    /** setOnScrollChangeListener(Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;)V */
    public static void setOnScrollChangeListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.widget.NestedScrollView) self).mOnScrollChangeListener = arg1;
        return;
    }

    /** setSmoothScrollingEnabled(Z)V */
    public static void setSmoothScrollingEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.core.widget.NestedScrollView) self).mSmoothScrollingEnabled = arg1;
        return;
    }

    /** shouldDelayChildPressedState()Z */
    public static int shouldDelayChildPressedState(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** smoothScrollBy(II)V */
    public static void smoothScrollBy$2(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 250;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollBy(arg1, arg2, i0, i1);
        return;
    }

    /** smoothScrollBy(III)V */
    public static void smoothScrollBy$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollBy(arg1, arg2, arg3, i0);
        return;
    }

    /** smoothScrollTo(II)V */
    public static void smoothScrollTo(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 250;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollTo(arg1, arg2, i0, i1);
        return;
    }

    /** smoothScrollTo(III)V */
    public static void smoothScrollTo$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollTo(arg1, arg2, arg3, i0);
        return;
    }

    /** smoothScrollTo(IIIZ)V */
    public static void smoothScrollTo$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).getScrollX();
        arg1 = arg1 - i0;
        i0 = ((api.android.view.View) self).getScrollY();
        arg2 = arg2 - i0;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollBy(arg1, arg2, arg3, arg4);
        return;
    }

    /** smoothScrollTo(IIZ)V */
    public static void smoothScrollTo$4(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = 250;
        ((api.androidx.core.widget.NestedScrollView) self).smoothScrollTo(arg1, arg2, i0, arg3);
        return;
    }

    /** startNestedScroll(I)Z */
    public static int startNestedScroll(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.core.widget.NestedScrollView) self).startNestedScroll(arg1, i0);
        return arg1;
    }

    /** startNestedScroll(II)Z */
    public static int startNestedScroll$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).startNestedScroll(arg1, arg2);
        return arg1;
    }

    /** stopNestedScroll()V */
    public static void stopNestedScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.widget.NestedScrollView) self).stopNestedScroll(i0);
        return;
    }

    /** stopNestedScroll(I)V */
    public static void stopNestedScroll$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.widget.NestedScrollView) self).mChildHelper;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).stopNestedScroll(arg1);
        return;
    }
}
