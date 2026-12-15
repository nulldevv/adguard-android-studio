package lowered.com.google.android.material.tabs;

/** TabLayout.java (com.google.android.material.tabs.TabLayout$SlidingTabIndicator) */
public final class TabLayout$SlidingTabIndicator {
    /** Landroid/animation/ValueAnimator; */
    public Object indicatorAnimator;
    public int layoutDirection;
    /** Lcom/google/android/material/tabs/TabLayout; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/tabs/TabLayout;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0 = arg1;
        ((api.android.widget.LinearLayout) self).$init(arg2);
        iA1 = -1;
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).layoutDirection = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.android.view.View) self).setWillNotDraw(iA1);
        return;
    }

    /** access$100(Lcom/google/android/material/tabs/TabLayout$SlidingTabIndicator;)V */
    public static void access$100(Object arg1) throws Throwable {
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) arg1).jumpIndicatorToSelectedPosition();
        return;
    }

    /** access$1800(Lcom/google/android/material/tabs/TabLayout$SlidingTabIndicator;Landroid/view/View;Landroid/view/View;F)V */
    public static void access$1800(Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) arg1).tweenIndicatorPosition(arg2, arg3, Float.intBitsToFloat(bits3));
        return;
    }

    /** jumpIndicatorToIndicatorPosition()V */
    public static void jumpIndicatorToIndicatorPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition;
                    i2 = -1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o0).getSelectedTabPosition();
                    ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition = i1;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).jumpIndicatorToPosition(i0);
                    return;
            }
        }
    }

    /** jumpIndicatorToPosition(I)V */
    public static void jumpIndicatorToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i0 = api.com.google.android.material.tabs.TabLayout.access$1600(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).getTabSelectedIndicator();
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).left;
                    i1 = -1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).getTabSelectedIndicator();
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).right;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    o1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o1 = api.com.google.android.material.tabs.TabLayout.access$1700(o1);
                    o2 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o3 = ((api.com.google.android.material.tabs.TabLayout) o2).tabSelectedIndicator;
                    ((api.com.google.android.material.tabs.TabIndicatorInterpolator) o1).setIndicatorBoundsForTab(o2, o0, o3);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition = arg1;
                    return;
            }
        }
    }

    /** jumpIndicatorToSelectedPosition()V */
    public static void jumpIndicatorToSelectedPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
        i0 = ((api.com.google.android.material.tabs.TabLayout) o0).getSelectedTabPosition();
        ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).jumpIndicatorToPosition(i0);
        return;
    }

    /** tweenIndicatorPosition(Landroid/view/View;Landroid/view/View;F)V */
    public static void tweenIndicatorPosition(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA3 = null;
        int i0 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o1 = api.com.google.android.material.tabs.TabLayout.access$1700(o0);
                    o2 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o6 = ((api.com.google.android.material.tabs.TabLayout) o2).tabSelectedIndicator;
                    o3 = arg1;
                    o4 = arg2;
                    i5 = bits3;
                    ((api.com.google.android.material.tabs.TabIndicatorInterpolator) o1).updateIndicatorForOffset(o2, o3, o4, Float.intBitsToFloat(i5), o6);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    arg1 = ((api.com.google.android.material.tabs.TabLayout) arg1).tabSelectedIndicator;
                    arg2 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
                    iA2 = ((api.android.graphics.Rect) arg2).top;
                    oA3 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    oA3 = ((api.com.google.android.material.tabs.TabLayout) oA3).tabSelectedIndicator;
                    oA3 = ((api.android.graphics.drawable.Drawable) oA3).getBounds();
                    bits3 = ((api.android.graphics.Rect) oA3).bottom;
                    i0 = -1;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, iA2, i0, bits3);
                case 4:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    return;
            }
        }
    }

    /** updateOrRecreateIndicatorAnimation(ZII)V */
    public static void updateOrRecreateIndicatorAnimation(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition;
                    if (i1 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).getSelectedTabPosition();
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(arg2);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).jumpIndicatorToSelectedPosition();
                    return;
                case 4:
                    o2 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    ((api.com.google.android.material.tabs.TabLayout) o2).indicatorPosition = arg2;
                    oA2 = api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator$1.$allocate();
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator$1) oA2).$init(self, o0, o1);
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) oA1).$init();
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator = oA1;
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = api.com.google.android.material.tabs.TabLayout.access$1900(o0);
                    ((api.android.animation.ValueAnimator) oA1).setInterpolator(o0);
                    l0 = (long) arg3;
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    arg3 = 2;
                    oA3 = new float[arg3];
                    ((float[]) oA3)[0] = Float.intBitsToFloat(0);
                    ((float[]) oA3)[1] = Float.intBitsToFloat(1065353216);
                    ((api.android.animation.ValueAnimator) oA1).setFloatValues(oA3);
                    ((api.android.animation.ValueAnimator) oA1).addUpdateListener(oA2);
                    ((api.android.animation.ValueAnimator) oA1).start();
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).removeAllUpdateListeners();
                    oA1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).addUpdateListener(oA2);
                case 7:
                    return;
            }
        }
    }

    /** animateIndicatorToPosition(II)V */
    public static void animateIndicatorToPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition;
                    if (i0 == arg1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 4:
                    i0 = 1;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).updateOrRecreateIndicatorAnimation(i0, arg1, arg2);
                    return;
            }
        }
    }

    /** childrenNeedLayout()Z */
    public static int childrenNeedLayout(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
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
                    i3 = ((api.android.view.View) o3).getWidth();
                    if (i3 > 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabSelectedIndicator;
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).height();
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabSelectedIndicator;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                case 2:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o1).tabIndicatorGravity;
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    i2 = 1;
                    i3 = 2;
                    if (i1 == i2) { block = 8; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    if (i1 == i3) { block = 10; continue; }
                case 5:
                    i0 = 3;
                    if (i1 == i0) { block = 7; continue; }
                case 6:
                    i0 = i2;
                    block = 10; continue;
                case 7:
                    i0 = ((api.android.view.View) self).getHeight();
                    block = 10; continue;
                case 8:
                    i1 = ((api.android.view.View) self).getHeight();
                    i1 = i1 - i0;
                    i2 = i1 / 2;
                    i1 = ((api.android.view.View) self).getHeight();
                    i1 = i1 + i0;
                    i0 = i1 / 2;
                    block = 10; continue;
                case 9:
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = i1 - i0;
                    i0 = ((api.android.view.View) self).getHeight();
                case 10:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o1 = ((api.com.google.android.material.tabs.TabLayout) o1).tabSelectedIndicator;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).width();
                    if (i1 <= 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o1 = ((api.com.google.android.material.tabs.TabLayout) o1).tabSelectedIndicator;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getBounds();
                    o3 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o3 = ((api.com.google.android.material.tabs.TabLayout) o3).tabSelectedIndicator;
                    i4 = ((api.android.graphics.Rect) o1).left;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(i4, i2, i1, i0);
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    o0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabSelectedIndicator;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 12:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.animation.ValueAnimator) oA1).isRunning();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    arg1 = ((api.com.google.android.material.tabs.TabLayout) oA1).getSelectedTabPosition();
                    arg2 = -1;
                    arg3 = 0;
                    oA3 = null;
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).updateOrRecreateIndicatorAnimation(arg3, arg1, arg2);
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).jumpIndicatorToIndicatorPosition();
                case 4:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = 0x40000000;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i1 = ((api.com.google.android.material.tabs.TabLayout) o0).tabGravity;
                    i2 = 2;
                    i3 = 1;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.tabs.TabLayout) o0).mode;
                    if (i0 != i2) { block = 22; continue; }
                case 4:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i4 = i1;
                    i5 = i4;
                case 5:
                    if (i4 >= i0) { block = 9; continue; }
                case 6:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i4);
                    i7 = ((api.android.view.View) o6).getVisibility();
                    if (i7 != 0) { block = 8; continue; }
                case 7:
                    i6 = ((api.android.view.View) o6).getMeasuredWidth();
                    i5 = api.java.lang.Math.max(i5, i6);
                case 8:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 9:
                    if (i5 > 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o4 = ((api.android.view.View) self).getContext();
                    i6 = 16;
                    i4 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(o4, i6));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i6 = i5 * i0;
                    i7 = ((api.android.view.View) self).getMeasuredWidth();
                    i4 = i4 * i2;
                    i7 = i7 - i4;
                    if (i6 > i7) { block = 20; continue; }
                case 12:
                    i2 = i1;
                case 13:
                    if (i1 >= i0) { block = 18; continue; }
                case 14:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o4 = ((api.android.view.View) o4).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.android.widget.LinearLayout$LayoutParams.class);
                    i6 = ((api.android.widget.LinearLayout$LayoutParams) o4).width;
                    i7 = 0;
                    o7 = null;
                    if (i6 != i5) { block = 16; continue; }
                case 15:
                    i6 = Float.floatToRawIntBits(((api.android.widget.LinearLayout$LayoutParams) o4).weight);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    ((api.android.widget.LinearLayout$LayoutParams) o4).width = i5;
                    ((api.android.widget.LinearLayout$LayoutParams) o4).weight = Float.intBitsToFloat(i7);
                    i2 = i3;
                case 17:
                    i1 = i1 + 1;
                    block = 13; continue;
                case 18:
                    if (i2 == 0) { block = 22; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    ((api.com.google.android.material.tabs.TabLayout) o0).tabGravity = i1;
                    ((api.com.google.android.material.tabs.TabLayout) o0).updateTabViews(i1);
                case 21:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                case 22:
                    return;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        ((api.android.widget.LinearLayout) self).$parent$onRtlPropertiesChanged(arg1);
        return;
    }

    /** setIndicatorPositionFromTabPosition(IF)V */
    public static void setIndicatorPositionFromTabPosition(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
                    i1 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.tabs.TabLayout) o0).indicatorPosition = i1;
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).indicatorAnimator;
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 3:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    arg1 = arg1 + 1;
                    oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).tweenIndicatorPosition(o0, oA1, Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }

    /** setSelectedIndicatorHeight(I)V */
    public static void setSelectedIndicatorHeight(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
        o0 = ((api.com.google.android.material.tabs.TabLayout) o0).tabSelectedIndicator;
        o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
        o1 = ((api.com.google.android.material.tabs.TabLayout$SlidingTabIndicator) self).this$0;
        o1 = ((api.com.google.android.material.tabs.TabLayout) o1).tabSelectedIndicator;
        i2 = ((api.android.graphics.Rect) o0).left;
        i3 = 0;
        o3 = null;
        i0 = ((api.android.graphics.Rect) o0).right;
        ((api.android.graphics.drawable.Drawable) o1).setBounds(i2, i3, i0, arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }
}
