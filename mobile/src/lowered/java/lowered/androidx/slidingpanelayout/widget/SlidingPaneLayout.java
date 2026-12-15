package lowered.androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java (androidx.slidingpanelayout.widget.SlidingPaneLayout) */
public final class SlidingPaneLayout {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.slidingpanelayout.widget.SlidingPaneLayout";
    public static final int LOCK_MODE_LOCKED = 3;
    public static final int LOCK_MODE_LOCKED_CLOSED = 2;
    public static final int LOCK_MODE_LOCKED_OPEN = 1;
    public static final int LOCK_MODE_UNLOCKED = 0;
    public static final int MIN_FLING_VELOCITY = 400;
    public static final String TAG = "SlidingPaneLayout";
    public static boolean sEdgeSizeUsingSystemGestureInsets;
    public boolean mCanSlide;
    public int mCoveredFadeColor;
    public boolean mDisplayListReflectionLoaded;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object mDragHelper;
    public boolean mFirstLayout;
    /** Landroidx/window/layout/FoldingFeature; */
    public Object mFoldingFeature;
    /** Landroidx/slidingpanelayout/widget/FoldingFeatureObserver; */
    public Object mFoldingFeatureObserver;
    /** Ljava/lang/reflect/Method; */
    public Object mGetDisplayList;
    public float mInitialMotionX;
    public float mInitialMotionY;
    public boolean mIsUnableToDrag;
    public int mLockMode;
    /** Landroidx/slidingpanelayout/widget/FoldingFeatureObserver$OnFoldingFeatureChangeListener; */
    public Object mOnFoldingFeatureChangeListener;
    /** Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener; */
    public Object mPanelSlideListener;
    /** Ljava/util/List; */
    public Object mPanelSlideListeners;
    public int mParallaxBy;
    public float mParallaxOffset;
    /** Ljava/util/ArrayList; */
    public Object mPostedRunnables;
    public boolean mPreservedOpenState;
    /** Ljava/lang/reflect/Field; */
    public Object mRecreateDisplayList;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowDrawableLeft;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowDrawableRight;
    public float mSlideOffset;
    public int mSlideRange;
    /** Landroid/view/View; */
    public Object mSlideableView;
    public int mSliderFadeColor;
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.slidingpanelayout.widget.SlidingPaneLayout.sEdgeSizeUsingSystemGestureInsets = i0;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        iA2 = 0;
        arg2 = null;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSliderFadeColor = iA2;
        arg3 = 0x3f800000;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset = Float.intBitsToFloat(arg3);
        oA3 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) oA3).$init();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners = oA3;
        arg3 = 1;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout = arg3;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mTmpRect = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPostedRunnables = o0;
        o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$1.$allocate();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$1) o0).$init(self);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mOnFoldingFeatureChangeListener = o0;
        o0 = ((api.android.content.Context) arg1).getResources();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
        ((api.android.view.View) self).setWillNotDraw(iA2);
        arg2 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate.$allocate();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) arg2).$init(self);
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg2);
        api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, arg3);
        arg2 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback.$allocate();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) arg2).$init(self);
        arg3 = 0x3f000000;
        arg2 = api.androidx.customview.widget.ViewDragHelper.create(self, Float.intBitsToFloat(arg3), arg2);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper = arg2;
        arg3 = 0x43c80000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg3));
        ((api.androidx.customview.widget.ViewDragHelper) arg2).setMinVelocity(Float.intBitsToFloat(i0));
        arg2 = api.androidx.window.layout.WindowInfoTracker.getOrCreate(arg1);
        arg1 = api.androidx.core.content.ContextCompat.getMainExecutor(arg1);
        oA3 = api.androidx.slidingpanelayout.widget.FoldingFeatureObserver.$allocate();
        ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) oA3).$init(arg2, arg1);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setFoldingFeatureObserver(oA3);
        return;
    }

    /** closePane(I)Z */
    public static int closePane(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i1;
                case 2:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = 0x3f800000;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).smoothSlideTo(Float.intBitsToFloat(i0), arg1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return i1;
                case 6:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i1;
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity; */
    public static Object getActivityOrNull(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    return arg1;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 0; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getFoldBoundsInView(Landroidx/window/layout/FoldingFeature;Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object getFoldBoundsInView(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.android.view.View) arg2).getLocationInWindow(o0);
                    o1 = api.android.graphics.Rect.$allocate();
                    i2 = 0;
                    o2 = null;
                    i3 = ((int[]) o0)[i2];
                    i4 = 1;
                    i5 = ((int[]) o0)[i4];
                    i6 = ((api.android.view.View) arg2).getWidth();
                    i6 = i6 + i3;
                    i7 = ((int[]) o0)[i4];
                    iA1 = ((api.android.view.View) arg2).getWidth();
                    i7 = i7 + iA1;
                    ((api.android.graphics.Rect) o1).$init(i3, i5, i6, i7);
                    arg2 = api.android.graphics.Rect.$allocate();
                    arg1 = ((api.androidx.window.layout.DisplayFeature) arg1).getBounds();
                    ((api.android.graphics.Rect) arg2).$init(arg1);
                    iA0 = ((api.android.graphics.Rect) arg2).intersect(o1);
                    i1 = ((api.android.graphics.Rect) arg2).width();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.graphics.Rect) arg2).height();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    iA0 = ((int[]) o0)[i2];
                    iA0 = -iA0;
                    i0 = ((int[]) o0)[i4];
                    i0 = -i0;
                    ((api.android.graphics.Rect) arg2).offset(iA0, i0);
                    return arg2;
            }
        }
    }

    /** getMinimumWidth(Landroid/view/View;)I */
    public static int getMinimumWidth(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    iA0 = api.androidx.core.view.ViewCompat.getMinimumWidth(arg1);
                    return iA0;
                case 2:
                    iA0 = api.androidx.core.view.ViewCompat.getMinimumWidth(arg1);
                    return iA0;
            }
        }
    }

    /** getSystemGestureInsets()Landroidx/core/graphics/Insets; */
    public static Object getSystemGestureInsets(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.sEdgeSizeUsingSystemGestureInsets;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat.getRootWindowInsets(self);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemGestureInsets();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** measureChildHeight(Landroid/view/View;II)I */
    public static int measureChildHeight(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).weight);
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    iA0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    iA0 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, arg3, iA0);
                    block = 4; continue;
                case 3:
                    iA0 = ((api.android.view.View) arg1).getMeasuredHeight();
                    arg2 = 0x40000000;
                    iA0 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA0, arg2);
                case 4:
                    return iA0;
            }
        }
    }

    /** openPane(I)Z */
    public static int openPane(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i1;
                case 2:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).smoothSlideTo(Float.intBitsToFloat(i0), arg1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 6:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i1;
                    return i1;
            }
        }
    }

    /** parallaxOtherViews(F)V */
    public static void parallaxOtherViews(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 8; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o4 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i4 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxOffset);
                    i5 = 0x3f800000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    i6 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxBy;
                    i7 = Float.floatToRawIntBits((float) i6);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i4 = (int) Float.intBitsToFloat(i4);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxOffset = Float.intBitsToFloat(bits1);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(bits1));
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i5 = (int) Float.intBitsToFloat(i5);
                    i4 = i4 - i5;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i4 = -i4;
                case 6:
                    ((api.android.view.View) o3).offsetLeftAndRight(i4);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** setFoldingFeatureObserver(Landroidx/slidingpanelayout/widget/FoldingFeatureObserver;)V */
    public static void setFoldingFeatureObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeatureObserver = arg1;
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mOnFoldingFeatureChangeListener;
        ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) arg1).setOnFoldingFeatureChangeListener(o0);
        return;
    }

    /** splitViewPositions()Ljava/util/ArrayList; */
    public static Object splitViewPositions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeature;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.androidx.window.layout.FoldingFeature) o0).isSeparating();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeature;
                    o0 = ((api.androidx.window.layout.DisplayFeature) o0).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).left;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeature;
                    o0 = ((api.androidx.window.layout.DisplayFeature) o0).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).top;
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeature;
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.getFoldBoundsInView(o0, self);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o1 = api.android.graphics.Rect.$allocate();
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.graphics.Rect) o0).left;
                    i4 = api.java.lang.Math.max(i4, i5);
                    i5 = ((api.android.view.View) self).getHeight();
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i6;
                    ((api.android.graphics.Rect) o1).$init(i2, i3, i4, i5);
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    o3 = api.android.graphics.Rect.$allocate();
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i0 = api.java.lang.Math.min(i2, i0);
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i5 = ((api.android.view.View) self).getHeight();
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i6;
                    ((api.android.graphics.Rect) o3).$init(i0, i4, i2, i5);
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = new api.android.graphics.Rect[] {(api.android.graphics.Rect) o1, (api.android.graphics.Rect) o3};
                    o1 = api.java.util.Arrays.asList(o1);
                    ((api.java.util.ArrayList) o0).$init(o1);
                    return o0;
                case 9:
                    return o1;
            }
        }
    }

    /** viewIsOpaque(Landroid/view/View;)Z */
    public static int viewIsOpaque(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.View) arg1).isOpaque();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** addPanelSlideListener(Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;)V */
    public static void addPanelSlideListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker.$allocate();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker) o0).$init(arg1);
                    ((api.android.view.ViewGroup) self).$parent$addView(o0, arg2, arg3);
                    return;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** canScroll(Landroid/view/View;ZIII)Z */
    public static int canScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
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
                    i6 = arg4 + i3;
                    i8 = ((api.android.view.View) o7).getLeft();
                    if (i6 < i8) { block = 9; continue; }
                case 4:
                    i8 = ((api.android.view.View) o7).getRight();
                    if (i6 >= i8) { block = 9; continue; }
                case 5:
                    i8 = arg5 + i4;
                    i9 = ((api.android.view.View) o7).getTop();
                    if (i8 < i9) { block = 9; continue; }
                case 6:
                    i9 = ((api.android.view.View) o7).getBottom();
                    if (i8 >= i9) { block = 9; continue; }
                case 7:
                    i9 = ((api.android.view.View) o7).getLeft();
                    i10 = i6 - i9;
                    i6 = ((api.android.view.View) o7).getTop();
                    i11 = i8 - i6;
                    i8 = 1;
                    o6 = self;
                    i9 = arg3;
                    i6 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o6).canScroll(o7, i8, i9, i10, i11);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    i5 = i5 + -1;
                    block = 2; continue;
                case 10:
                    if (arg2 == 0) { block = 16; continue; }
                case 11:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    i1 = arg3;
                    block = 14; continue;
                case 13:
                    i1 = arg3;
                    i1 = -i1;
                case 14:
                    i0 = ((api.android.view.View) arg1).canScrollHorizontally(i1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i2 = 0;
                    o2 = null;
                case 17:
                    return i2;
            }
        }
    }

    /** canSlide()Z */
    public static int canSlide(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
        return i0;
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (iA1 == 0) { block = 3; continue; }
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

    /** close()V */
    public static void close(Object self) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).closePane();
        return;
    }

    /** closePane()Z */
    public static int closePane$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).closePane(i0);
        return i0;
    }

    /** computeScroll()V */
    public static void computeScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i1 = 1;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).continueSettling(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).abort();
                    return;
                case 3:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 4:
                    return;
            }
        }
    }

    /** dispatchOnPanelClosed(Landroid/view/View;)V */
    public static void dispatchOnPanelClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.class);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener) o1).onPanelClosed(arg1);
                    block = 1; continue;
                case 3:
                    iA1 = 32;
                    ((api.android.view.View) self).sendAccessibilityEvent(iA1);
                    return;
            }
        }
    }

    /** dispatchOnPanelOpened(Landroid/view/View;)V */
    public static void dispatchOnPanelOpened(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.class);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener) o1).onPanelOpened(arg1);
                    block = 1; continue;
                case 3:
                    iA1 = 32;
                    ((api.android.view.View) self).sendAccessibilityEvent(iA1);
                    return;
            }
        }
    }

    /** dispatchOnPanelSlide(Landroid/view/View;)V */
    public static void dispatchOnPanelSlide(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener.class);
                    i2 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener) o1).onPanelSlide(arg1, Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mShadowDrawableRight;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mShadowDrawableLeft;
                case 3:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 1;
                    if (i1 <= i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (o1 == null) { block = 13; continue; }
                case 7:
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i2 = ((api.android.view.View) o1).getTop();
                    i3 = ((api.android.view.View) o1).getBottom();
                    i4 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    i5 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    i1 = ((api.android.view.View) o1).getRight();
                    i4 = i4 + i1;
                    block = 12; continue;
                case 11:
                    i1 = ((api.android.view.View) o1).getLeft();
                    i4 = i1 - i4;
                    i6 = i4;
                    i4 = i1;
                    i1 = i6;
                case 12:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i2, i4, i3);
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 13:
                    return;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isOpen();
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i1 = 1;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).setEdgeTrackingEnabled(i1);
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).getSystemGestureInsets();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) o1).getDefaultEdgeSize();
                    i0 = ((api.androidx.core.graphics.Insets) o0).left;
                    i0 = api.java.lang.Math.max(i2, i0);
                    ((api.androidx.customview.widget.ViewDragHelper) o1).setEdgeSize(i0);
                    block = 5; continue;
                case 3:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i1 = 2;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).setEdgeTrackingEnabled(i1);
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).getSystemGestureInsets();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) o1).getDefaultEdgeSize();
                    i0 = ((api.androidx.core.graphics.Insets) o0).right;
                    i0 = api.java.lang.Math.max(i2, i0);
                    ((api.androidx.customview.widget.ViewDragHelper) o1).setEdgeSize(i0);
                case 5:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    i2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i2 == 0) { block = 12; continue; }
                case 6:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).slideable;
                    if (i0 != 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    if (o0 == null) { block = 12; continue; }
                case 8:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mTmpRect;
                    ((api.android.graphics.Canvas) arg1).getClipBounds(o0);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mTmpRect;
                    i2 = ((api.android.graphics.Rect) o0).left;
                    o3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i3 = ((api.android.view.View) o3).getRight();
                    i2 = api.java.lang.Math.max(i2, i3);
                    ((api.android.graphics.Rect) o0).left = i2;
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mTmpRect;
                    i2 = ((api.android.graphics.Rect) o0).right;
                    o3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i3 = ((api.android.view.View) o3).getLeft();
                    i2 = api.java.lang.Math.min(i2, i3);
                    ((api.android.graphics.Rect) o0).right = i2;
                case 11:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mTmpRect;
                    ((api.android.graphics.Canvas) arg1).clipRect$2(o0);
                case 12:
                    iA2 = ((api.android.view.ViewGroup) self).$parent$drawChild(arg1, arg2, arg3);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                    return iA2;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).$init();
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.$allocate();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).$init$2(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** getCoveredFadeColor()I */
    public static int getCoveredFadeColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCoveredFadeColor;
        return i0;
    }

    /** getLockMode()I */
    public static int getLockMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mLockMode;
        return i0;
    }

    /** getParallaxDistance()I */
    public static int getParallaxDistance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxBy;
        return i0;
    }

    /** getSliderFadeColor()I */
    public static int getSliderFadeColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSliderFadeColor;
        return i0;
    }

    /** invalidateChildRegion(Landroid/view/View;)V */
    public static void invalidateChildRegion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o0).dimPaint;
        api.androidx.core.view.ViewCompat.setLayerPaint(arg1, o0);
        return;
    }

    /** isDimmed(Landroid/view/View;)Z */
    public static int isDimmed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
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
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) arg1).dimWhenOffset;
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset);
                    i1 = 0;
                    o1 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isLayoutRtlSupport()Z */
    public static int isLayoutRtlSupport(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isSlideable()Z */
    public static int isSlideable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    i0 = 1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout = i0;
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeatureObserver;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.getActivityOrNull(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeatureObserver;
                    ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) o1).registerLayoutStateChangeCallback(o0);
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    i0 = 1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout = i0;
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFoldingFeatureObserver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) o0).unregisterLayoutStateChangeCallback();
                case 2:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPostedRunnables;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPostedRunnables;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable.class);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DisableLayerRunnable) o2).run();
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPostedRunnables;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    i2 = 1;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 <= i2) { block = 5; continue; }
                case 3:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i5 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i5 = (int) Float.intBitsToFloat(i5);
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o3).isViewUnder(o1, i4, i5);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i1;
                case 5:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i1 == 0) { block = 28; continue; }
                case 6:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mIsUnableToDrag;
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 28; continue;
                case 9:
                    i1 = 3;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i1) { block = 27; continue; }
                case 10:
                    if (i0 != i2) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    if (i0 == 0) { block = 18; continue; }
                case 13:
                    i1 = 2;
                    if (i0 == i1) { block = 15; continue; }
                case 14:
                    block = 21; continue;
                case 15:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i4 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i4 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionY);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    o4 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) o4).getTouchSlop();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i4 <= 0) { block = 21; continue; }
                case 16:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 21; continue; }
                case 17:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) arg1).cancel();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mIsUnableToDrag = i2;
                    return i3;
                case 18:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mIsUnableToDrag = i3;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionY = Float.intBitsToFloat(i1);
                    o4 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    o5 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o4).isViewUnder(o5, i0, i1);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isDimmed(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    i0 = i2;
                    block = 22; continue;
                case 21:
                    i0 = i3;
                case 22:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o1).shouldInterceptTouchEvent(arg1);
                    if (iA1 != 0) { block = 26; continue; }
                case 23:
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i2 = i3;
                case 26:
                    return i2;
                case 27:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) arg1).cancel();
                    return i3;
                case 28:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).cancel();
                    iA1 = ((api.android.view.ViewGroup) self).$parent$onInterceptTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    i2 = arg4 - arg2;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    block = 3; continue;
                case 2:
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    block = 6; continue;
                case 5:
                    i4 = ((api.android.view.View) self).getPaddingRight();
                case 6:
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i6 = ((api.android.view.ViewGroup) self).getChildCount();
                    i7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFirstLayout;
                    if (i7 == 0) { block = 12; continue; }
                case 7:
                    i7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mCanSlide;
                    if (i7 == 0) { block = 10; continue; }
                case 8:
                    i7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mPreservedOpenState;
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i7 = 0;
                    o7 = null;
                    block = 11; continue;
                case 10:
                    i7 = 0x3f800000;
                case 11:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideOffset = Float.intBitsToFloat(i7);
                case 12:
                    i9 = i3;
                    i10 = 0;
                    o10 = null;
                case 13:
                    if (i10 >= i6) { block = 38; continue; }
                case 14:
                    o11 = ((api.android.view.ViewGroup) o0).getChildAt(i10);
                    i12 = ((api.android.view.View) o11).getVisibility();
                    i13 = 8;
                    if (i12 != i13) { block = 16; continue; }
                case 15:
                    i8 = i9;
                    i9 = 0x3f800000;
                    block = 37; continue;
                case 16:
                    o12 = ((api.android.view.View) o11).getLayoutParams();
                    o12 = bridge.Runtime.cast(o12, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i13 = ((api.android.view.View) o11).getMeasuredWidth();
                    i14 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o12).slideable;
                    if (i14 == 0) { block = 24; continue; }
                case 17:
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).leftMargin;
                    i15 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).rightMargin;
                    i14 = i14 + i15;
                    i15 = i2 - i4;
                    i16 = api.java.lang.Math.min(i3, i15);
                    i16 = i16 - i9;
                    i14 = i16 - i14;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideRange = i14;
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).rightMargin;
                    block = 20; continue;
                case 19:
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).leftMargin;
                case 20:
                    i16 = i9 + i7;
                    i16 = i16 + i14;
                    i17 = i13 / 2;
                    i8 = i16 + i17;
                    if (i8 <= i15) { block = 22; continue; }
                case 21:
                    i8 = 1;
                    block = 23; continue;
                case 22:
                    i8 = 0;
                    o8 = null;
                case 23:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o12).dimWhenOffset = i8;
                    i8 = Float.floatToRawIntBits((float) i14);
                    i12 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideOffset);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i12));
                    i8 = (int) Float.intBitsToFloat(i8);
                    i7 = i7 + i8;
                    i9 = i9 + i7;
                    i7 = Float.floatToRawIntBits((float) i8);
                    i8 = Float.floatToRawIntBits((float) i14);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i8));
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideOffset = Float.intBitsToFloat(i7);
                    i8 = i9;
                    i7 = 0;
                    o7 = null;
                    i9 = 0x3f800000;
                    block = 28; continue;
                case 24:
                    i7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mCanSlide;
                    if (i7 == 0) { block = 27; continue; }
                case 25:
                    i7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mParallaxBy;
                    if (i7 == 0) { block = 27; continue; }
                case 26:
                    i8 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideOffset);
                    i9 = 0x3f800000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits((float) i7);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i7));
                    i7 = (int) Float.intBitsToFloat(i8);
                    i8 = i3;
                    block = 28; continue;
                case 27:
                    i9 = 0x3f800000;
                    i8 = i3;
                    i7 = 0;
                    o7 = null;
                case 28:
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    i12 = i2 - i8;
                    i12 = i12 + i7;
                    i7 = i12 - i13;
                    block = 31; continue;
                case 30:
                    i7 = i8 - i7;
                    i12 = i7 + i13;
                case 31:
                    i13 = ((api.android.view.View) o11).getMeasuredHeight();
                    i13 = i13 + i5;
                    ((api.android.view.View) o11).layout(i7, i5, i12, i13);
                    o7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFoldingFeature;
                    if (o7 == null) { block = 35; continue; }
                case 32:
                    o7 = ((api.androidx.window.layout.FoldingFeature) o7).getOrientation();
                    o12 = api.androidx.window.layout.FoldingFeature$Orientation.VERTICAL;
                    if (o7 != o12) { block = 35; continue; }
                case 33:
                    o7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFoldingFeature;
                    i7 = ((api.androidx.window.layout.FoldingFeature) o7).isSeparating();
                    if (i7 == 0) { block = 35; continue; }
                case 34:
                    o7 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFoldingFeature;
                    o7 = ((api.androidx.window.layout.DisplayFeature) o7).getBounds();
                    i7 = ((api.android.graphics.Rect) o7).width();
                    block = 36; continue;
                case 35:
                    i7 = 0;
                    o7 = null;
                case 36:
                    i11 = ((api.android.view.View) o11).getWidth();
                    i7 = api.java.lang.Math.abs(i7);
                    i11 = i11 + i7;
                    i3 = i3 + i11;
                case 37:
                    i10 = i10 + 1;
                    i9 = i8;
                    block = 13; continue;
                case 38:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFirstLayout;
                    if (i1 == 0) { block = 43; continue; }
                case 39:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mCanSlide;
                    if (i1 == 0) { block = 42; continue; }
                case 40:
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mParallaxBy;
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    i1 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideOffset);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).parallaxOtherViews(Float.intBitsToFloat(i1));
                case 42:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideableView;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).updateObscuredViewsVisibility(o1);
                case 43:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mFirstLayout = i1;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg2;
                    i2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i3 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i4 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i5 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i6 = -2147483648;
                    i7 = 0x40000000;
                    i8 = 0;
                    o8 = null;
                    if (i4 == i6) { block = 5; continue; }
                case 1:
                    if (i4 == i7) { block = 4; continue; }
                case 2:
                    i5 = i8;
                case 3:
                    i9 = i5;
                    block = 6; continue;
                case 4:
                    i9 = ((api.android.view.View) self).getPaddingTop();
                    i5 = i5 - i9;
                    i9 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i9;
                    block = 3; continue;
                case 5:
                    i9 = ((api.android.view.View) self).getPaddingTop();
                    i5 = i5 - i9;
                    i9 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i9;
                    i9 = i5;
                    i5 = i8;
                case 6:
                    i10 = ((api.android.view.View) self).getPaddingLeft();
                    i10 = i3 - i10;
                    i11 = ((api.android.view.View) self).getPaddingRight();
                    i10 = i10 - i11;
                    i10 = api.java.lang.Math.max(i10, i8);
                    i11 = ((api.android.view.ViewGroup) self).getChildCount();
                    i12 = 2;
                    if (i11 <= i12) { block = 8; continue; }
                case 7:
                    o12 = "SlidingPaneLayout";
                    o13 = "onMeasure: More than two child views are not supported.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o12, o13);
                case 8:
                    i12 = 0;
                    o12 = null;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideableView = o12;
                    i13 = i8;
                    i14 = i13;
                    i16 = i10;
                    i15 = 0;
                    o15 = null;
                case 9:
                    i6 = 8;
                    if (i13 >= i11) { block = 37; continue; }
                case 10:
                    o7 = ((api.android.view.ViewGroup) o0).getChildAt(i13);
                    o17 = ((api.android.view.View) o7).getLayoutParams();
                    o12 = o17;
                    o12 = bridge.Runtime.cast(o12, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i17 = i3;
                    i3 = ((api.android.view.View) o7).getVisibility();
                    if (i3 != i6) { block = 12; continue; }
                case 11:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o12).dimWhenOffset = i8;
                    block = 36; continue;
                case 12:
                    i3 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o12).weight);
                    i6 = 0;
                    o6 = null;
                    i18 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6));
                    if (i18 <= 0) { block = 15; continue; }
                case 13:
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i3));
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).width;
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 36; continue;
                case 15:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).leftMargin;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).rightMargin;
                    i3 = i3 + i6;
                    i3 = i10 - i3;
                    i3 = api.java.lang.Math.max(i3, i8);
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).width;
                    i8 = -2;
                    if (i6 != i8) { block = 20; continue; }
                case 16:
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    i6 = i2;
                    block = 19; continue;
                case 18:
                    i6 = -2147483648;
                case 19:
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i6);
                    block = 23; continue;
                case 20:
                    i8 = -1;
                    if (i6 != i8) { block = 22; continue; }
                case 21:
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i2);
                    block = 23; continue;
                case 22:
                    i3 = 0x40000000;
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i6, i3);
                    i3 = i6;
                case 23:
                    i6 = ((api.android.view.View) self).getPaddingTop();
                    i8 = ((api.android.view.View) self).getPaddingBottom();
                    i6 = i6 + i8;
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o12).height;
                    i6 = api.android.view.ViewGroup.getChildMeasureSpec(i1, i6, i8);
                    ((api.android.view.View) o7).measure(i3, i6);
                    i3 = ((api.android.view.View) o7).getMeasuredWidth();
                    i6 = ((api.android.view.View) o7).getMeasuredHeight();
                    if (i6 <= i5) { block = 26; continue; }
                case 24:
                    i8 = -2147483648;
                    if (i4 != i8) { block = 27; continue; }
                case 25:
                    i5 = api.java.lang.Math.min(i6, i9);
                case 26:
                    i8 = i16;
                    block = 29; continue;
                case 27:
                    if (i4 != 0) { block = 26; continue; }
                case 28:
                    i5 = i6;
                    block = 26; continue;
                case 29:
                    i16 = i8 - i3;
                    if (i13 != 0) { block = 31; continue; }
                case 30:
                    block = 36; continue;
                case 31:
                    if (i16 >= 0) { block = 33; continue; }
                case 32:
                    i3 = 1;
                    block = 34; continue;
                case 33:
                    i3 = 0;
                    o3 = null;
                case 34:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o12).slideable = i3;
                    i14 = i14 | i3;
                    if (i3 == 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideableView = o7;
                case 36:
                    i13 = i13 + 1;
                    i3 = i17;
                    i7 = 0x40000000;
                    i8 = 0;
                    o8 = null;
                    block = 9; continue;
                case 37:
                    i17 = i3;
                    i8 = i16;
                    if (i14 != 0) { block = 39; continue; }
                case 38:
                    i2 = 0;
                    o2 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i2));
                    if (i3 <= 0) { block = 60; continue; }
                case 39:
                    i2 = 0;
                    o2 = null;
                case 40:
                    if (i2 >= i11) { block = 60; continue; }
                case 41:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    i7 = ((api.android.view.View) o3).getVisibility();
                    if (i7 != i6) { block = 43; continue; }
                case 42:
                    i16 = 0;
                    o16 = null;
                    block = 59; continue;
                case 43:
                    o7 = ((api.android.view.View) o3).getLayoutParams();
                    o7 = bridge.Runtime.cast(o7, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i12 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).width;
                    if (i12 != 0) { block = 46; continue; }
                case 44:
                    i12 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o7).weight);
                    i13 = 0;
                    o13 = null;
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13));
                    if (i12 <= 0) { block = 46; continue; }
                case 45:
                    i12 = 0;
                    o12 = null;
                    block = 47; continue;
                case 46:
                    i12 = ((api.android.view.View) o3).getMeasuredWidth();
                case 47:
                    if (i14 == 0) { block = 49; continue; }
                case 48:
                    i13 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).rightMargin;
                    i13 = i13 + i7;
                    i7 = i10 - i13;
                    i13 = 0x40000000;
                    i16 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i13);
                    i6 = i16;
                    i13 = 0;
                    o13 = null;
                    i16 = 0;
                    o16 = null;
                    block = 52; continue;
                case 49:
                    i13 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o7).weight);
                    i16 = 0;
                    o16 = null;
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i16));
                    if (i13 <= 0) { block = 51; continue; }
                case 50:
                    i13 = 0;
                    o13 = null;
                    i6 = api.java.lang.Math.max(i13, i8);
                    i7 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o7).weight);
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i6));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i15));
                    i6 = (int) Float.intBitsToFloat(i7);
                    i7 = i12 + i6;
                    i6 = 0x40000000;
                    i18 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i6);
                    i6 = i18;
                    block = 52; continue;
                case 51:
                    i13 = 0;
                    o13 = null;
                    i7 = i12;
                    i6 = i13;
                case 52:
                    i18 = ((api.android.view.View) self).getPaddingTop();
                    i19 = ((api.android.view.View) self).getPaddingBottom();
                    i13 = i18 + i19;
                    i13 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.measureChildHeight(o3, i1, i13);
                    if (i12 == i7) { block = 59; continue; }
                case 53:
                    ((api.android.view.View) o3).measure(i6, i13);
                    i3 = ((api.android.view.View) o3).getMeasuredHeight();
                    if (i3 <= i5) { block = 59; continue; }
                case 54:
                    i6 = -2147483648;
                    if (i4 != i6) { block = 57; continue; }
                case 55:
                    i3 = api.java.lang.Math.min(i3, i9);
                case 56:
                    i5 = i3;
                    block = 59; continue;
                case 57:
                    if (i4 != 0) { block = 59; continue; }
                case 58:
                    block = 56; continue;
                case 59:
                    i2 = i2 + 1;
                    i6 = 8;
                    block = 40; continue;
                case 60:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).splitViewPositions();
                    if (o1 == null) { block = 75; continue; }
                case 61:
                    if (i14 != 0) { block = 75; continue; }
                case 62:
                    i8 = 0;
                    o8 = null;
                case 63:
                    if (i8 >= i11) { block = 75; continue; }
                case 64:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i8);
                    i3 = ((api.android.view.View) o2).getVisibility();
                    i4 = 8;
                    if (i3 != i4) { block = 66; continue; }
                case 65:
                    i12 = 0x40000000;
                    i13 = -2147483648;
                    block = 72; continue;
                case 66:
                    o3 = ((api.java.util.ArrayList) o1).get(i8);
                    o3 = bridge.Runtime.cast(o3, api.android.graphics.Rect.class);
                    o6 = ((api.android.view.View) o2).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).leftMargin;
                    i9 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).rightMargin;
                    i7 = i7 + i9;
                    i9 = ((api.android.view.View) o2).getMeasuredHeight();
                    i12 = 0x40000000;
                    i9 = api.android.view.View$MeasureSpec.makeMeasureSpec(i9, i12);
                    i12 = ((api.android.graphics.Rect) o3).width();
                    i13 = -2147483648;
                    i12 = api.android.view.View$MeasureSpec.makeMeasureSpec(i12, i13);
                    ((api.android.view.View) o2).measure(i12, i9);
                    i12 = ((api.android.view.View) o2).getMeasuredWidthAndState();
                    i15 = 0x1000000;
                    i12 = i12 & i15;
                    i15 = 1;
                    if (i12 == i15) { block = 69; continue; }
                case 67:
                    i12 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.getMinimumWidth(o2);
                    if (i12 == 0) { block = 70; continue; }
                case 68:
                    i12 = ((api.android.graphics.Rect) o3).width();
                    i15 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.getMinimumWidth(o2);
                    if (i12 >= i15) { block = 70; continue; }
                case 69:
                    i12 = 0x40000000;
                    block = 71; continue;
                case 70:
                    i3 = ((api.android.graphics.Rect) o3).width();
                    i12 = 0x40000000;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i12);
                    ((api.android.view.View) o2).measure(i3, i9);
                    block = 72; continue;
                case 71:
                    i3 = i10 - i7;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i12);
                    ((api.android.view.View) o2).measure(i3, i9);
                    if (i8 != 0) { block = 73; continue; }
                case 72:
                    i3 = 1;
                    block = 74; continue;
                case 73:
                    i3 = 1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) o6).slideable = i3;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mSlideableView = o2;
                    i14 = i3;
                case 74:
                    i8 = i8 + 1;
                    block = 63; continue;
                case 75:
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i5 = i5 + i1;
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 + i1;
                    i1 = i17;
                    ((api.android.view.View) o0).setMeasuredDimension(i1, i5);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mCanSlide = i14;
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mDragHelper;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o1).getViewDragState();
                    if (i1 == 0) { block = 78; continue; }
                case 76:
                    if (i14 != 0) { block = 78; continue; }
                case 77:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o1).abort();
                case 78:
                    return;
            }
        }
    }

    /** onPanelDragged(I)V */
    public static void onPanelDragged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset = Float.intBitsToFloat(arg1);
                    return;
                case 2:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    o2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i2 = ((api.android.view.View) o2).getWidth();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.android.view.View) self).getWidth();
                    i3 = i3 - arg1;
                    arg1 = i3 - i2;
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    block = 7; continue;
                case 6:
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                case 7:
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    block = 10; continue;
                case 9:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                case 10:
                    i2 = i2 + i0;
                    arg1 = arg1 - i2;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideRange;
                    i0 = Float.floatToRawIntBits((float) i0);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideOffset = Float.intBitsToFloat(arg1);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxBy;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).parallaxOtherViews(Float.intBitsToFloat(arg1));
                case 12:
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).dispatchOnPanelSlide(oA1);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) arg1).isOpen;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).openPane();
                    block = 5; continue;
                case 4:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).closePane();
                case 5:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) arg1).isOpen;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = i0;
                    iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) arg1).mLockMode;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setLockMode(iA1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    o1 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState.$allocate();
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) o1).$init(o0);
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isSlideable();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isOpen();
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState;
                case 3:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) o1).isOpen = i0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mLockMode;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState) o1).mLockMode = i0;
                    return o1;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mFirstLayout = arg1;
                case 2:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).processTouchEvent(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isDimmed(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i2 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionY);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i3));
                    o4 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) o4).getTouchSlop();
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i4 = i4 * i4;
                    i3 = Float.floatToRawIntBits((float) i4);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 >= 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    o3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o2).isViewUnder(o3, i0, iA1);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).closePane(iA1);
                    block = 10; continue;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mInitialMotionY = Float.intBitsToFloat(iA1);
                case 10:
                    return i1;
            }
        }
    }

    /** open()V */
    public static void open(Object self) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).openPane();
        return;
    }

    /** openPane()Z */
    public static int openPane$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).openPane(i0);
        return i0;
    }

    /** removePanelSlideListener(Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;)V */
    public static void removePanelSlideListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListeners;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** removeView(Landroid/view/View;)V */
    public static void removeView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i0 = (o0 instanceof api.androidx.slidingpanelayout.widget.SlidingPaneLayout$TouchBlocker ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.android.view.ViewGroup) self).$parent$removeView(arg1);
                    return;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$removeView(arg1);
                    return;
            }
        }
    }

    /** requestChildFocus(Landroid/view/View;Landroid/view/View;)V */
    public static void requestChildFocus(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$requestChildFocus(arg1, arg2);
                    iA2 = ((api.android.view.View) self).isInTouchMode();
                    if (iA2 != 0) { block = 6; continue; }
                case 1:
                    iA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    if (iA2 != 0) { block = 6; continue; }
                case 2:
                    arg2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPreservedOpenState = iA1;
                case 6:
                    return;
            }
        }
    }

    /** setAllChildrenVisible()V */
    public static void setAllChildrenVisible(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).getVisibility();
                    i5 = 4;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o3).setVisibility(i1);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setCoveredFadeColor(I)V */
    public static void setCoveredFadeColor(Object self, int arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCoveredFadeColor = arg1;
        return;
    }

    /** setLockMode(I)V */
    public static void setLockMode(Object self, int arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mLockMode = arg1;
        return;
    }

    /** setPanelSlideListener(Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;)V */
    public static void setPanelSlideListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).removePanelSlideListener(o0);
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).addPanelSlideListener(arg1);
                case 4:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mPanelSlideListener = arg1;
                    return;
            }
        }
    }

    /** setParallaxDistance(I)V */
    public static void setParallaxDistance(Object self, int arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mParallaxBy = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setShadowDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setShadowDrawable(Object self, Object arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setShadowDrawableLeft(arg1);
        return;
    }

    /** setShadowDrawableLeft(Landroid/graphics/drawable/Drawable;)V */
    public static void setShadowDrawableLeft(Object self, Object arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mShadowDrawableLeft = arg1;
        return;
    }

    /** setShadowDrawableRight(Landroid/graphics/drawable/Drawable;)V */
    public static void setShadowDrawableRight(Object self, Object arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mShadowDrawableRight = arg1;
        return;
    }

    /** setShadowResource(I)V */
    public static void setShadowResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getDrawable(arg1);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setShadowDrawableLeft(oA1);
        return;
    }

    /** setShadowResourceLeft(I)V */
    public static void setShadowResourceLeft(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setShadowDrawableLeft(oA1);
        return;
    }

    /** setShadowResourceRight(I)V */
    public static void setShadowResourceRight(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setShadowDrawableRight(oA1);
        return;
    }

    /** setSliderFadeColor(I)V */
    public static void setSliderFadeColor(Object self, int arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSliderFadeColor = arg1;
        return;
    }

    /** smoothSlideClosed()V */
    public static void smoothSlideClosed(Object self) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).closePane();
        return;
    }

    /** smoothSlideOpen()V */
    public static void smoothSlideOpen(Object self) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).openPane();
        return;
    }

    /** smoothSlideTo(FI)Z */
    public static int smoothSlideTo(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mCanSlide;
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    arg2 = arg2 + i1;
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    i2 = ((api.android.view.View) self).getWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideRange;
                    i3 = Float.floatToRawIntBits((float) i3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i3));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) i1);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(arg2));
                    bits1 = (int) Float.intBitsToFloat(i2);
                    block = 5; continue;
                case 4:
                    arg2 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    arg2 = arg2 + i1;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideRange;
                    i1 = Float.floatToRawIntBits((float) i1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(bits1));
                    bits1 = (int) Float.intBitsToFloat(arg2);
                case 5:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mDragHelper;
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).mSlideableView;
                    i2 = ((api.android.view.View) o1).getTop();
                    bits1 = ((api.androidx.customview.widget.ViewDragHelper) oA2).smoothSlideViewTo(o1, bits1, i2);
                    if (bits1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).setAllChildrenVisible();
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    bits1 = 1;
                    return bits1;
                case 7:
                    return i0;
            }
        }
    }

    /** updateObscuredViewsVisibility(Landroid/view/View;)V */
    public static void updateObscuredViewsVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) self).isLayoutRtlSupport();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    block = 6; continue;
                case 5:
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 - i4;
                case 6:
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i5 = ((api.android.view.View) self).getHeight();
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 - i6;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i7 = api.androidx.slidingpanelayout.widget.SlidingPaneLayout.viewIsOpaque(arg1);
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    i7 = ((api.android.view.View) arg1).getLeft();
                    i8 = ((api.android.view.View) arg1).getRight();
                    i9 = ((api.android.view.View) arg1).getTop();
                    i10 = ((api.android.view.View) arg1).getBottom();
                    block = 10; continue;
                case 9:
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                case 10:
                    i11 = ((api.android.view.ViewGroup) self).getChildCount();
                    i12 = 0;
                    o12 = null;
                case 11:
                    o13 = self;
                    if (i12 >= i11) { block = 30; continue; }
                case 12:
                    o14 = ((api.android.view.ViewGroup) o13).getChildAt(i12);
                    if (o14 != o0) { block = 14; continue; }
                case 13:
                    block = 30; continue;
                case 14:
                    i15 = ((api.android.view.View) o14).getVisibility();
                    i6 = 8;
                    if (i15 != i6) { block = 16; continue; }
                case 15:
                    i16 = i1;
                    block = 29; continue;
                case 16:
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i6 = i3;
                    block = 19; continue;
                case 18:
                    i6 = i2;
                case 19:
                    i15 = ((api.android.view.View) o14).getLeft();
                    i6 = api.java.lang.Math.max(i6, i15);
                    i15 = ((api.android.view.View) o14).getTop();
                    i15 = api.java.lang.Math.max(i4, i15);
                    i16 = i1;
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    i0 = i2;
                    block = 22; continue;
                case 21:
                    i0 = i3;
                case 22:
                    i1 = ((api.android.view.View) o14).getRight();
                    i0 = api.java.lang.Math.min(i0, i1);
                    i1 = ((api.android.view.View) o14).getBottom();
                    i1 = api.java.lang.Math.min(i5, i1);
                    if (i6 < i7) { block = 27; continue; }
                case 23:
                    if (i15 < i9) { block = 27; continue; }
                case 24:
                    if (i0 > i8) { block = 27; continue; }
                case 25:
                    if (i1 > i10) { block = 27; continue; }
                case 26:
                    i0 = 4;
                    block = 28; continue;
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    ((api.android.view.View) o14).setVisibility(i0);
                case 29:
                    i12 = i12 + 1;
                    o0 = arg1;
                    i1 = i16;
                    block = 11; continue;
                case 30:
                    return;
            }
        }
    }
}
