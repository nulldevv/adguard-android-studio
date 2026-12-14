package lowered.com.google.android.material.appbar;

/** com.google.android.material.appbar.HeaderScrollingViewBehavior */
public abstract class HeaderScrollingViewBehavior {
    public int overlayTop;
    /** Landroid/graphics/Rect; */
    public Object tempRect1;
    /** Landroid/graphics/Rect; */
    public Object tempRect2;
    public int verticalLayoutGap;

    /** findFirstDependency(Ljava/util/List;)Landroid/view/View; */
    public abstract Object findFirstDependency(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$init();
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect1 = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect2 = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).verticalLayoutGap = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$init(arg1, arg2);
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect1 = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect2 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).verticalLayoutGap = iA1;
        return;
    }

    /** resolveGravity(I)I */
    public static int resolveGravity(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x800033;
                case 2:
                    return arg1;
            }
        }
    }

    /** getOverlapPixelsForOffset(Landroid/view/View;)I */
    public static int getOverlapPixelsForOffset(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).overlayTop;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).getOverlapRatioForOffset(arg1));
                    i0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).overlayTop;
                    i2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    i1 = api.androidx.core.math.MathUtils.clamp(iA1, i1, i0);
                case 3:
                    return i1;
            }
        }
    }

    /** getOverlapRatioForOffset(Landroid/view/View;)F */
    public static float getOverlapRatioForOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0x3f800000;
        return Float.intBitsToFloat(iA1);
    }

    /** getOverlayTop()I */
    public static int getOverlayTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).overlayTop;
        return i0;
    }

    /** getScrollRange(Landroid/view/View;)I */
    public static int getScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
        return iA1;
    }

    /** getVerticalLayoutGap()I */
    public static int getVerticalLayoutGap(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).verticalLayoutGap;
        return i0;
    }

    /** layoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V */
    public static void layoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependencies(arg2);
                    o0 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).findFirstDependency(o0);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.android.view.View) arg2).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o5 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect1;
                    i2 = ((api.android.view.View) arg1).getPaddingLeft();
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.View) o0).getBottom();
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.view.View) arg1).getWidth();
                    i6 = ((api.android.view.View) arg1).getPaddingRight();
                    i4 = i4 - i6;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    i4 = i4 - i6;
                    i6 = ((api.android.view.View) arg1).getHeight();
                    i7 = ((api.android.view.View) o0).getBottom();
                    i6 = i6 + i7;
                    i7 = ((api.android.view.View) arg1).getPaddingBottom();
                    i6 = i6 - i7;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i6 = i6 - i7;
                    ((api.android.graphics.Rect) o5).set(i2, i3, i4, i6);
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getLastWindowInsets();
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    iA1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg2);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.android.graphics.Rect) o5).left;
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetLeft();
                    iA1 = iA1 + i3;
                    ((api.android.graphics.Rect) o5).left = iA1;
                    iA1 = ((api.android.graphics.Rect) o5).right;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetRight();
                    iA1 = iA1 - i2;
                    ((api.android.graphics.Rect) o5).right = iA1;
                case 5:
                    arg1 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).tempRect2;
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).gravity;
                    i2 = api.com.google.android.material.appbar.HeaderScrollingViewBehavior.resolveGravity(i1);
                    i3 = ((api.android.view.View) arg2).getMeasuredWidth();
                    i4 = ((api.android.view.View) arg2).getMeasuredHeight();
                    o6 = arg1;
                    i7 = arg3;
                    api.androidx.core.view.GravityCompat.apply(i2, i3, i4, o5, o6, i7);
                    arg3 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).getOverlapPixelsForOffset(o0);
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    i2 = ((api.android.graphics.Rect) arg1).top;
                    i2 = i2 - arg3;
                    i3 = ((api.android.graphics.Rect) arg1).right;
                    i4 = ((api.android.graphics.Rect) arg1).bottom;
                    i4 = i4 - arg3;
                    ((api.android.view.View) arg2).layout(i1, i2, i3, i4);
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    iA2 = ((api.android.view.View) o0).getBottom();
                    iA1 = iA1 - iA2;
                    ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).verticalLayoutGap = iA1;
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.appbar.ViewOffsetBehavior) self).$parent$layoutChild(arg1, arg2, arg3);
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).verticalLayoutGap = iA1;
                case 7:
                    return;
            }
        }
    }

    /** onMeasureChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIII)Z */
    public static int onMeasureChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    i0 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i2 = -2;
                    if (i0 != i2) { block = 15; continue; }
                case 2:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependencies(arg2);
                    o2 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).findFirstDependency(o2);
                    if (o2 == null) { block = 15; continue; }
                case 3:
                    arg5 = api.android.view.View$MeasureSpec.getSize(arg5);
                    if (arg5 <= 0) { block = 7; continue; }
                case 4:
                    i3 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o2);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getLastWindowInsets();
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    i4 = ((api.androidx.core.view.WindowInsetsCompat) o3).getSystemWindowInsetTop();
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) o3).getSystemWindowInsetBottom();
                    i4 = i4 + i3;
                    arg5 = arg5 + i4;
                    block = 8; continue;
                case 7:
                    arg5 = ((api.android.view.View) arg1).getHeight();
                case 8:
                    i3 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).getScrollRange(o2);
                    arg5 = arg5 + i3;
                    i2 = ((api.android.view.View) o2).getMeasuredHeight();
                    i3 = ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).shouldHeaderOverlapScrollingChild();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.view.View) arg2).setTranslationY(Float.intBitsToFloat(i2));
                    block = 11; continue;
                case 10:
                    i3 = 0;
                    o3 = null;
                    ((api.android.view.View) arg2).setTranslationY(Float.intBitsToFloat(i3));
                    arg5 = arg5 - i2;
                case 11:
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    i0 = 0x40000000;
                    block = 14; continue;
                case 13:
                    i0 = -2147483648;
                case 14:
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg5, i0);
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i6 = arg6;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o1).onMeasureChild(o2, i3, i4, i5, i6);
                    iA1 = 1;
                    return iA1;
                case 15:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setOverlayTop(I)V */
    public static void setOverlayTop(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.appbar.HeaderScrollingViewBehavior) self).overlayTop = arg1;
        return;
    }

    /** shouldHeaderOverlapScrollingChild()Z */
    public static int shouldHeaderOverlapScrollingChild(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
