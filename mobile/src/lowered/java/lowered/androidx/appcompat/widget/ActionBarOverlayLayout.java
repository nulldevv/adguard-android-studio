package lowered.androidx.appcompat.widget;

/** ActionBarOverlayLayout.java (androidx.appcompat.widget.ActionBarOverlayLayout) */
public final class ActionBarOverlayLayout {
    public static final int ACTION_BAR_ANIMATE_DELAY = 600;
    /** [I */
    public static int[] ATTRS;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public static Object NON_EMPTY_SYSTEM_WINDOW_INSETS;
    public static final String TAG = "ActionBarOverlayLayout";
    /** Landroid/graphics/Rect; */
    public static Object ZERO_INSETS;
    public int mActionBarHeight;
    /** Landroidx/appcompat/widget/ActionBarContainer; */
    public Object mActionBarTop;
    /** Landroidx/appcompat/widget/ActionBarOverlayLayout$ActionBarVisibilityCallback; */
    public Object mActionBarVisibilityCallback;
    /** Ljava/lang/Runnable; */
    public Object mAddActionBarHideOffset;
    public boolean mAnimatingForFling;
    /** Landroid/graphics/Rect; */
    public Object mBaseContentInsets;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mBaseInnerInsets;
    /** Landroid/graphics/Rect; */
    public Object mBaseInnerInsetsRect;
    /** Landroidx/appcompat/widget/ContentFrameLayout; */
    public Object mContent;
    /** Landroid/graphics/Rect; */
    public Object mContentInsets;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object mCurrentActionBarTopAnimator;
    /** Landroidx/appcompat/widget/DecorToolbar; */
    public Object mDecorToolbar;
    /** Landroid/widget/OverScroller; */
    public Object mFlingEstimator;
    public boolean mHasNonEmbeddedTabs;
    public boolean mHideOnContentScroll;
    public int mHideOnContentScrollReference;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mInnerInsets;
    /** Landroid/graphics/Rect; */
    public Object mInnerInsetsRect;
    /** Landroid/graphics/Rect; */
    public Object mLastBaseContentInsets;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mLastBaseInnerInsets;
    /** Landroid/graphics/Rect; */
    public Object mLastBaseInnerInsetsRect;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mLastInnerInsets;
    /** Landroid/graphics/Rect; */
    public Object mLastInnerInsetsRect;
    public int mLastSystemUiVisibility;
    /** Landroidx/appcompat/widget/ActionBarOverlayLayout$NoSystemUiLayoutFlagView; */
    public Object mNoSystemUiLayoutFlagView;
    public boolean mOverlayMode;
    /** Landroidx/core/view/NestedScrollingParentHelper; */
    public Object mParentHelper;
    /** Ljava/lang/Runnable; */
    public Object mRemoveActionBarHideOffset;
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;
    /** Landroid/animation/AnimatorListenerAdapter; */
    public Object mTopAnimatorListener;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mWindowContentOverlay;
    public int mWindowVisibility;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = api.androidx.appcompat.R$attr.actionBarSize;
        i1 = 0x1010059;
        o0 = new int[] {i0, i1};
        api.androidx.appcompat.widget.ActionBarOverlayLayout.ATTRS = o0;
        o0 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).$init();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o1 = api.androidx.core.graphics.Insets.of(i1, i2, i1, i2);
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setSystemWindowInsets(o1);
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).build();
        api.androidx.appcompat.widget.ActionBarOverlayLayout.NON_EMPTY_SYSTEM_WINDOW_INSETS = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        api.androidx.appcompat.widget.ActionBarOverlayLayout.ZERO_INSETS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2);
        iA2 = 0;
        arg2 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowVisibility = iA2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseContentInsets = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContentInsets = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mTmpRect = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseInnerInsetsRect = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseInnerInsetsRect = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsetsRect = arg2;
        arg2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg2).$init();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastInnerInsetsRect = arg2;
        arg2 = api.androidx.core.view.WindowInsetsCompat.CONSUMED;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseInnerInsets = arg2;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseInnerInsets = arg2;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets = arg2;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastInnerInsets = arg2;
        arg2 = api.androidx.appcompat.widget.ActionBarOverlayLayout$1.$allocate();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$1) arg2).$init(self);
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mTopAnimatorListener = arg2;
        arg2 = api.androidx.appcompat.widget.ActionBarOverlayLayout$2.$allocate();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$2) arg2).$init(self);
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mRemoveActionBarHideOffset = arg2;
        arg2 = api.androidx.appcompat.widget.ActionBarOverlayLayout$3.$allocate();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$3) arg2).$init(self);
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAddActionBarHideOffset = arg2;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).init(arg1);
        arg2 = api.androidx.core.view.NestedScrollingParentHelper.$allocate();
        ((api.androidx.core.view.NestedScrollingParentHelper) arg2).$init(self);
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mParentHelper = arg2;
        arg2 = api.androidx.appcompat.widget.ActionBarOverlayLayout$NoSystemUiLayoutFlagView.$allocate();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$NoSystemUiLayoutFlagView) arg2).$init(arg1);
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mNoSystemUiLayoutFlagView = arg2;
        ((api.android.view.ViewGroup) self).addView(arg2);
        return;
    }

    /** addActionBarHideOffset()V */
    public static void addActionBarHideOffset(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAddActionBarHideOffset;
        ((api.java.lang.Runnable) o0).run();
        return;
    }

    /** applyInsets(Landroid/view/View;Landroid/graphics/Rect;ZZZZ)Z */
    public static int applyInsets(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.class);
                    i0 = 1;
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                    i1 = ((api.android.graphics.Rect) arg2).left;
                    if (arg3 == i1) { block = 3; continue; }
                case 2:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin = i1;
                    arg3 = i0;
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    if (arg4 == 0) { block = 7; continue; }
                case 5:
                    arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
                    i1 = ((api.android.graphics.Rect) arg2).top;
                    if (arg4 == i1) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin = i1;
                    arg3 = i0;
                case 7:
                    if (arg6 == 0) { block = 10; continue; }
                case 8:
                    arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                    arg6 = ((api.android.graphics.Rect) arg2).right;
                    if (arg4 == arg6) { block = 10; continue; }
                case 9:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin = arg6;
                    arg3 = i0;
                case 10:
                    if (arg5 == 0) { block = 13; continue; }
                case 11:
                    arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
                    iA2 = ((api.android.graphics.Rect) arg2).bottom;
                    if (arg4 == iA2) { block = 13; continue; }
                case 12:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin = iA2;
                    block = 14; continue;
                case 13:
                    i0 = arg3;
                case 14:
                    return i0;
            }
        }
    }

    /** decorFitsSystemWindows()Z */
    public static int decorFitsSystemWindows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mNoSystemUiLayoutFlagView;
        o1 = api.androidx.appcompat.widget.ActionBarOverlayLayout.NON_EMPTY_SYSTEM_WINDOW_INSETS;
        o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mTmpRect;
        api.androidx.core.view.ViewCompat.computeSystemWindowInsets(o0, o1, o2);
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mTmpRect;
        o1 = api.androidx.appcompat.widget.ActionBarOverlayLayout.ZERO_INSETS;
        i0 = ((api.android.graphics.Rect) o0).$equals(o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** getDecorToolbar(Landroid/view/View;)Landroidx/appcompat/widget/DecorToolbar; */
    public static Object getDecorToolbar(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.DecorToolbar ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.DecorToolbar.class);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.Toolbar.class);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).getWrapper();
                    return arg1;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t make a decor toolbar out of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** init(Landroid/content/Context;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getTheme();
                    o1 = api.androidx.appcompat.widget.ActionBarOverlayLayout.ATTRS;
                    o0 = ((api.android.content.res.Resources$Theme) o0).obtainStyledAttributes(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, i1);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarHeight = i2;
                    i2 = 1;
                    o3 = ((api.android.content.res.TypedArray) o0).getDrawable(i2);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowContentOverlay = o3;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                case 2:
                    ((api.android.view.View) self).setWillNotDraw(i1);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = api.android.widget.OverScroller.$allocate();
                    ((api.android.widget.OverScroller) o0).$init(arg1);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mFlingEstimator = o0;
                    return;
            }
        }
    }

    /** postAddActionBarHideOffset()V */
    public static void postAddActionBarHideOffset(Object self) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAddActionBarHideOffset;
        l1 = 600L;
        ((api.android.view.View) self).postDelayed(o0, l1);
        return;
    }

    /** postRemoveActionBarHideOffset()V */
    public static void postRemoveActionBarHideOffset(Object self) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mRemoveActionBarHideOffset;
        l1 = 600L;
        ((api.android.view.View) self).postDelayed(o0, l1);
        return;
    }

    /** removeActionBarHideOffset()V */
    public static void removeActionBarHideOffset(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mRemoveActionBarHideOffset;
        ((api.java.lang.Runnable) o0).run();
        return;
    }

    /** shouldHideActionBarOnFling(F)Z */
    public static int shouldHideActionBarOnFling(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mFlingEstimator;
                    i4 = (int) Float.intBitsToFloat(bits1);
                    i7 = -2147483648;
                    i8 = 0x7fffffff;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    ((api.android.widget.OverScroller) o0).fling(i1, i2, i3, i4, i5, i6, i7, i8);
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mFlingEstimator;
                    bits1 = ((api.android.widget.OverScroller) oA1).getFinalY();
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i0 = ((api.android.view.View) o0).getHeight();
                    if (bits1 <= i0) { block = 2; continue; }
                case 1:
                    bits1 = 1;
                    block = 3; continue;
                case 2:
                    bits1 = 0;
                    oA1 = null;
                case 3:
                    return bits1;
            }
        }
    }

    /** canShowOverflowMenu()Z */
    public static int canShowOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).canShowOverflowMenu();
        return i0;
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** dismissPopups()V */
    public static void dismissPopups(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).dismissPopupMenus();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowContentOverlay;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i0 = ((api.android.view.View) o0).getBottom();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o2).getTranslationY());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i2 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowContentOverlay;
                    i3 = ((api.android.view.View) self).getWidth();
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowContentOverlay;
                    i4 = ((api.android.graphics.drawable.Drawable) o4).getIntrinsicHeight();
                    i4 = i4 + i0;
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i1, i0, i3, i4);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowContentOverlay;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 5:
                    return;
            }
        }
    }

    /** fitSystemWindows(Landroid/graphics/Rect;)Z */
    public static int fitSystemWindows(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) self).$parent$fitSystemWindows(arg1);
        return iA1;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/appcompat/widget/ActionBarOverlayLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.$allocate();
        i1 = -1;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.$allocate();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) o0).$init(arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/ActionBarOverlayLayout$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** getActionBarHideOffset()I */
    public static int getActionBarHideOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = -i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getNestedScrollAxes()I */
    public static int getNestedScrollAxes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mParentHelper;
        i0 = ((api.androidx.core.view.NestedScrollingParentHelper) o0).getNestedScrollAxes();
        return i0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getTitle();
        return o0;
    }

    /** haltActionBarHideOffsetAnimations()V */
    public static void haltActionBarHideOffsetAnimations(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mRemoveActionBarHideOffset;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAddActionBarHideOffset;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mCurrentActionBarTopAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewPropertyAnimator) o0).cancel();
                case 2:
                    return;
            }
        }
    }

    /** hasIcon()Z */
    public static int hasIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasIcon();
        return i0;
    }

    /** hasLogo()Z */
    public static int hasLogo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasLogo();
        return i0;
    }

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hideOverflowMenu();
        return i0;
    }

    /** initFeature(I)V */
    public static void initFeature(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 5;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 109;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg1 = 1;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).setOverlayMode(arg1);
                    block = 7; continue;
                case 5:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).initIndeterminateProgress();
                    block = 7; continue;
                case 6:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).initProgress();
                case 7:
                    return;
            }
        }
    }

    /** isHideOnContentScrollEnabled()Z */
    public static int isHideOnContentScrollEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll;
        return i0;
    }

    /** isInOverlayMode()Z */
    public static int isInOverlayMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mOverlayMode;
        return i0;
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).isOverflowMenuShowPending();
        return i0;
    }

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).isOverflowMenuShowing();
        return i0;
    }

    /** onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets; */
    public static Object onApplyWindowInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
                    arg1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(arg1, self);
                    o2 = api.android.graphics.Rect.$allocate();
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetLeft();
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetRight();
                    i4 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetBottom();
                    ((api.android.graphics.Rect) o2).$init(i0, i1, i3, i4);
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    i3 = 1;
                    i4 = 1;
                    o0 = self;
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).applyInsets(o1, o2, i3, i4, i5, i6);
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets;
                    api.androidx.core.view.ViewCompat.computeSystemWindowInsets(self, arg1, o1);
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets;
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.android.graphics.Rect) o1).top;
                    i4 = ((api.android.graphics.Rect) o1).right;
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).inset(i2, i3, i4, i1);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseInnerInsets = o1;
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseInnerInsets;
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) o2).$equals(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseInnerInsets;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseInnerInsets = o0;
                    i0 = 1;
                case 2:
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseContentInsets;
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets;
                    i1 = ((api.android.graphics.Rect) o1).$equals(o2);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastBaseContentInsets;
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets;
                    ((api.android.graphics.Rect) o0).set(o1);
                    block = 5; continue;
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).requestLayout();
                case 6:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).consumeDisplayCutout();
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).consumeSystemWindowInsets();
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).consumeStableInsets();
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).toWindowInsets();
                    return arg1;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        arg1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).init(arg1);
        api.androidx.core.view.ViewCompat.requestApplyInsets(self);
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg2 = ((api.android.view.View) self).getPaddingLeft();
                    arg3 = ((api.android.view.View) self).getPaddingTop();
                    arg4 = 0;
                    oA4 = null;
                case 1:
                    if (arg4 >= arg1) { block = 5; continue; }
                case 2:
                    oA5 = ((api.android.view.ViewGroup) self).getChildAt(arg4);
                    i0 = ((api.android.view.View) oA5).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) oA5).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.class);
                    i1 = ((api.android.view.View) oA5).getMeasuredWidth();
                    i2 = ((api.android.view.View) oA5).getMeasuredHeight();
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i3 = i3 + arg2;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i0 = i0 + arg3;
                    i1 = i1 + i3;
                    i2 = i2 + i0;
                    ((api.android.view.View) oA5).layout(i3, i0, i1, i2);
                case 4:
                    arg4 = arg4 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = arg1;
                    i4 = arg2;
                    ((api.android.view.ViewGroup) o0).measureChildWithMargins(o1, i2, i3, i4, i5);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.class);
                    o1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i1 = ((api.android.view.View) o1).getMeasuredWidth();
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i1 = i1 + i2;
                    i2 = 0;
                    o2 = null;
                    i1 = api.java.lang.Math.max(i2, i1);
                    o3 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i3 = ((api.android.view.View) o3).getMeasuredHeight();
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i3 = i3 + i4;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i3 = i3 + i0;
                    i0 = api.java.lang.Math.max(i2, i3);
                    o3 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i3 = ((api.android.view.View) o3).getMeasuredState();
                    i3 = api.android.view.View.combineMeasuredStates(i2, i3);
                    i4 = api.androidx.core.view.ViewCompat.getWindowSystemUiVisibility(self);
                    i4 = i4 & 256;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i4 = 1;
                    block = 3; continue;
                case 2:
                    i4 = i2;
                case 3:
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    i5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarHeight;
                    i6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHasNonEmbeddedTabs;
                    if (i6 == 0) { block = 10; continue; }
                case 5:
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    o6 = ((api.androidx.appcompat.widget.ActionBarContainer) o6).getTabContainer();
                    if (o6 == null) { block = 10; continue; }
                case 6:
                    i6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarHeight;
                    i5 = i5 + i6;
                    block = 10; continue;
                case 7:
                    o5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i5 = ((api.android.view.View) o5).getVisibility();
                    i6 = 8;
                    if (i5 == i6) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i5 = ((api.android.view.View) o5).getMeasuredHeight();
                    block = 10; continue;
                case 9:
                    i5 = i2;
                case 10:
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContentInsets;
                    o7 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseContentInsets;
                    ((api.android.graphics.Rect) o6).set(o7);
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mBaseInnerInsets;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets = o6;
                    i6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mOverlayMode;
                    if (i6 != 0) { block = 14; continue; }
                case 11:
                    if (i4 != 0) { block = 14; continue; }
                case 12:
                    i4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).decorFitsSystemWindows();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContentInsets;
                    i6 = ((api.android.graphics.Rect) o4).top;
                    i6 = i6 + i5;
                    ((api.android.graphics.Rect) o4).top = i6;
                    i6 = ((api.android.graphics.Rect) o4).bottom;
                    ((api.android.graphics.Rect) o4).bottom = i6;
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) o4).inset(i2, i5, i2, i2);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets = o2;
                    block = 15; continue;
                case 14:
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetLeft();
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    i4 = ((api.androidx.core.view.WindowInsetsCompat) o4).getSystemWindowInsetTop();
                    i4 = i4 + i5;
                    o5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    i5 = ((api.androidx.core.view.WindowInsetsCompat) o5).getSystemWindowInsetRight();
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    i6 = ((api.androidx.core.view.WindowInsetsCompat) o6).getSystemWindowInsetBottom();
                    o2 = api.androidx.core.graphics.Insets.of(i2, i4, i5, i6);
                    o4 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
                    o5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    ((api.androidx.core.view.WindowInsetsCompat$Builder) o4).$init(o5);
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o4).setSystemWindowInsets(o2);
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o2).build();
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets = o2;
                case 15:
                    o5 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContentInsets;
                    i9 = 1;
                    i10 = 1;
                    i7 = 1;
                    i8 = 1;
                    o4 = self;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o4).applyInsets(o5, o6, i7, i8, i9, i10);
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastInnerInsets;
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).$equals(o4);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mInnerInsets;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastInnerInsets = o2;
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    api.androidx.core.view.ViewCompat.dispatchApplyWindowInsets(o4, o2);
                case 17:
                    o6 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    i8 = 0;
                    o8 = null;
                    i10 = 0;
                    o10 = null;
                    o5 = self;
                    i7 = arg1;
                    i9 = arg2;
                    ((api.android.view.ViewGroup) o5).measureChildWithMargins(o6, i7, i8, i9, i10);
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.class);
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    i4 = ((api.android.view.View) o4).getMeasuredWidth();
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).leftMargin;
                    i4 = i4 + i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).rightMargin;
                    i4 = i4 + i5;
                    i1 = api.java.lang.Math.max(i1, i4);
                    o4 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    i4 = ((api.android.view.View) o4).getMeasuredHeight();
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    i4 = i4 + i5;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).bottomMargin;
                    i4 = i4 + i2;
                    i0 = api.java.lang.Math.max(i0, i4);
                    o2 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    i2 = ((api.android.view.View) o2).getMeasuredState();
                    i2 = api.android.view.View.combineMeasuredStates(i3, i2);
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i4 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 + i4;
                    i1 = i1 + i3;
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 + i4;
                    i0 = i0 + i3;
                    i3 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i0 = api.java.lang.Math.max(i0, i3);
                    i3 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i1 = api.java.lang.Math.max(i1, i3);
                    arg1 = api.android.view.View.resolveSizeAndState(i1, arg1, i2);
                    i1 = i2 << 16;
                    arg2 = api.android.view.View.resolveSizeAndState(i0, arg2, i1);
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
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
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll;
                    if (iA1 == 0) { block = 7; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).shouldHideActionBarOnFling(Float.intBitsToFloat(bits3));
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).addActionBarHideOffset();
                    block = 6; continue;
                case 5:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).removeActionBarHideOffset();
                case 6:
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAnimatingForFling = iA1;
                    return iA1;
                case 7:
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
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onNestedPreScroll(Landroid/view/View;II[I)V */
    public static void onNestedPreScroll(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        return;
    }

    /** onNestedPreScroll(Landroid/view/View;II[II)V */
    public static void onNestedPreScroll$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onNestedPreScroll(arg1, arg2, arg3, arg4);
                case 2:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroid/view/View;IIII)V */
    public static void onNestedScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScrollReference;
        iA1 = iA1 + arg3;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScrollReference = iA1;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).setActionBarHideOffset(iA1);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII)V */
    public static void onNestedScroll$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onNestedScroll(arg1, arg2, arg3, arg4, arg5);
                case 2:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onNestedScroll(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;I)V */
    public static void onNestedScrollAccepted(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mParentHelper;
                    ((api.androidx.core.view.NestedScrollingParentHelper) o0).onNestedScrollAccepted(arg1, arg2, arg3);
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).getActionBarHideOffset();
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScrollReference = iA1;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
                    arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) arg1).onContentScrollStarted();
                case 2:
                    return;
            }
        }
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;II)V */
    public static void onNestedScrollAccepted$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onNestedScrollAccepted(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;I)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = arg3 & 2;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onStartNestedScroll(arg1, arg2, arg3);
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

    /** onStopNestedScroll(Landroid/view/View;)V */
    public static void onStopNestedScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll;
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mAnimatingForFling;
                    if (iA1 != 0) { block = 5; continue; }
                case 2:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScrollReference;
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
                    i0 = ((api.android.view.View) o0).getHeight();
                    if (iA1 > i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).postRemoveActionBarHideOffset();
                    block = 5; continue;
                case 4:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).postAddActionBarHideOffset();
                case 5:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) arg1).onContentScrollStopped();
                case 7:
                    return;
            }
        }
    }

    /** onStopNestedScroll(Landroid/view/View;I)V */
    public static void onStopNestedScroll$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onStopNestedScroll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onWindowSystemUiVisibilityChanged(I)V */
    public static void onWindowSystemUiVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onWindowSystemUiVisibilityChanged(arg1);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastSystemUiVisibility;
                    i0 = i0 ^ arg1;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastSystemUiVisibility = arg1;
                    i1 = arg1 & 4;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    arg1 = arg1 & 256;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    if (oA1 == null) { block = 11; continue; }
                case 6:
                    i3 = i2 ^ 1;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) oA1).enableContentAnimations(i3);
                    if (i1 != 0) { block = 10; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) oA1).hideForSystem();
                    block = 11; continue;
                case 10:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) oA1).showForSystem();
                case 11:
                    arg1 = i0 & 256;
                    if (arg1 == 0) { block = 14; continue; }
                case 12:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(self);
                case 14:
                    return;
            }
        }
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onWindowVisibilityChanged(arg1);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowVisibility = arg1;
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) o0).onWindowVisibilityChanged(arg1);
                case 2:
                    return;
            }
        }
    }

    /** pullChildren()V */
    public static void pullChildren(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.appcompat.R$id.action_bar_activity_content;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ContentFrameLayout.class);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mContent = o0;
                    i0 = api.androidx.appcompat.R$id.action_bar_container;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarContainer.class);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop = o0;
                    i0 = api.androidx.appcompat.R$id.action_bar;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).getDecorToolbar(o0);
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar = o0;
                case 2:
                    return;
            }
        }
    }

    /** restoreToolbarHierarchyState(Landroid/util/SparseArray;)V */
    public static void restoreToolbarHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).restoreHierarchyState(arg1);
        return;
    }

    /** saveToolbarHierarchyState(Landroid/util/SparseArray;)V */
    public static void saveToolbarHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).saveHierarchyState(arg1);
        return;
    }

    /** setActionBarHideOffset(I)V */
    public static void setActionBarHideOffset(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
        i0 = ((api.android.view.View) o0).getHeight();
        i1 = 0;
        o1 = null;
        arg1 = api.java.lang.Math.min(arg1, i0);
        arg1 = api.java.lang.Math.max(i1, arg1);
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarTop;
        arg1 = -arg1;
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(arg1));
        return;
    }

    /** setActionBarVisibilityCallback(Landroidx/appcompat/widget/ActionBarOverlayLayout$ActionBarVisibilityCallback;)V */
    public static void setActionBarVisibilityCallback(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback = arg1;
                    arg1 = ((api.android.view.View) self).getWindowToken();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mActionBarVisibilityCallback;
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mWindowVisibility;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback) arg1).onWindowVisibilityChanged(i0);
                    iA1 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mLastSystemUiVisibility;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).onWindowSystemUiVisibilityChanged(iA1);
                    api.androidx.core.view.ViewCompat.requestApplyInsets(self);
                case 3:
                    return;
            }
        }
    }

    /** setHasNonEmbeddedTabs(Z)V */
    public static void setHasNonEmbeddedTabs(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHasNonEmbeddedTabs = arg1;
        return;
    }

    /** setHideOnContentScrollEnabled(Z)V */
    public static void setHideOnContentScrollEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mHideOnContentScroll = arg1;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).haltActionBarHideOffsetAnimations();
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).setActionBarHideOffset(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setLogo(I)V */
    public static void setLogo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setLogo(arg1);
        return;
    }

    /** setMenu(Landroid/view/Menu;Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setMenu(arg1, arg2);
        return;
    }

    /** setMenuPrepared()V */
    public static void setMenuPrepared(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setMenuPrepared();
        return;
    }

    /** setOverlayMode(Z)V */
    public static void setOverlayMode(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mOverlayMode = arg1;
        return;
    }

    /** setShowingForActionMode(Z)V */
    public static void setShowingForActionMode(Object self, int arg1) throws Throwable {
        return;
    }

    /** setUiOptions(I)V */
    public static void setUiOptions(Object self, int arg1) throws Throwable {
        return;
    }

    /** setWindowCallback(Landroid/view/Window$Callback;)V */
    public static void setWindowCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setWindowCallback(arg1);
        return;
    }

    /** setWindowTitle(Ljava/lang/CharSequence;)V */
    public static void setWindowTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setWindowTitle(arg1);
        return;
    }

    /** shouldDelayChildPressedState()Z */
    public static int shouldDelayChildPressedState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** showOverflowMenu()Z */
    public static int showOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).pullChildren();
        o0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).showOverflowMenu();
        return i0;
    }
}
