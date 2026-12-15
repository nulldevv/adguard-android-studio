package lowered.androidx.appcompat.widget;

/** ActionBarContainer.java (androidx.appcompat.widget.ActionBarContainer) */
public final class ActionBarContainer {
    /** Landroid/view/View; */
    public Object mActionBarView;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mBackground;
    /** Landroid/view/View; */
    public Object mContextView;
    public int mHeight;
    public boolean mIsSplit;
    public boolean mIsStacked;
    public boolean mIsTransitioning;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mSplitBackground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mStackedBackground;
    /** Landroid/view/View; */
    public Object mTabContainer;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarContainer) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$init(arg1, arg2);
                    o0 = api.androidx.appcompat.widget.ActionBarBackgroundDrawable.$allocate();
                    ((api.androidx.appcompat.widget.ActionBarBackgroundDrawable) o0).$init(self);
                    ((api.android.view.View) self).setBackground(o0);
                    o0 = api.androidx.appcompat.R$styleable.ActionBar;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = api.androidx.appcompat.R$styleable.ActionBar_background;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground = arg2;
                    iA2 = api.androidx.appcompat.R$styleable.ActionBar_backgroundStacked;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground = arg2;
                    iA2 = api.androidx.appcompat.R$styleable.ActionBar_height;
                    i0 = -1;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i0);
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mHeight = iA2;
                    iA2 = ((api.android.view.View) self).getId();
                    i0 = api.androidx.appcompat.R$id.split_action_bar;
                    i1 = 1;
                    if (iA2 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit = i1;
                    iA2 = api.androidx.appcompat.R$styleable.ActionBar_backgroundSplit;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDrawable(iA2);
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground = arg2;
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    iA2 = 0;
                    arg2 = null;
                    if (iA1 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i1 = iA2;
                    block = 8; continue;
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (arg1 != null) { block = 5; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 != null) { block = 5; continue; }
                case 8:
                    ((api.android.view.View) self).setWillNotDraw(i1);
                    return;
            }
        }
    }

    /** getMeasuredHeightWithMargins(Landroid/view/View;)I */
    public static int getMeasuredHeightWithMargins(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout$LayoutParams.class);
        iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
        i1 = ((api.android.widget.FrameLayout$LayoutParams) o0).topMargin;
        iA1 = iA1 + i1;
        i0 = ((api.android.widget.FrameLayout$LayoutParams) o0).bottomMargin;
        iA1 = iA1 + i0;
        return iA1;
    }

    /** isCollapsed(Landroid/view/View;)Z */
    public static int isCollapsed(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    return;
            }
        }
    }

    /** getTabContainer()Landroid/view/View; */
    public static Object getTabContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
        return o0;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$jumpDrawablesToCurrentState();
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 6:
                    return;
            }
        }
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onFinishInflate();
        i0 = api.androidx.appcompat.R$id.action_bar;
        o0 = ((api.android.view.View) self).findViewById(i0);
        ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView = o0;
        i0 = api.androidx.appcompat.R$id.action_context_bar;
        o0 = ((api.android.view.View) self).findViewById(i0);
        ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView = o0;
        return;
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$parent$onHoverEvent(arg1);
        iA1 = 1;
        return iA1;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsTransitioning;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$onInterceptTouchEvent(arg1);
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

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    arg3 = 1;
                    arg5 = 8;
                    i0 = 0;
                    o0 = null;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.View) oA1).getVisibility();
                    if (i1 == arg5) { block = 3; continue; }
                case 2:
                    i1 = arg3;
                    block = 4; continue;
                case 3:
                    i1 = i0;
                case 4:
                    if (oA1 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.android.view.View) oA1).getVisibility();
                    if (i2 == arg5) { block = 7; continue; }
                case 6:
                    arg5 = ((api.android.view.View) self).getMeasuredHeight();
                    o2 = ((api.android.view.View) oA1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.widget.FrameLayout$LayoutParams.class);
                    i3 = ((api.android.view.View) oA1).getMeasuredHeight();
                    i3 = arg5 - i3;
                    i2 = ((api.android.widget.FrameLayout$LayoutParams) o2).bottomMargin;
                    i3 = i3 - i2;
                    arg5 = arg5 - i2;
                    ((api.android.view.View) oA1).layout(arg2, i3, arg4, arg5);
                case 7:
                    arg2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    if (arg2 == 0) { block = 10; continue; }
                case 8:
                    oA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (oA1 == null) { block = 23; continue; }
                case 9:
                    arg2 = ((api.android.view.View) self).getMeasuredWidth();
                    arg3 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.graphics.drawable.Drawable) oA1).setBounds(i0, i0, arg2, arg3);
                    block = 22; continue;
                case 10:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (oA2 == null) { block = 17; continue; }
                case 11:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    arg2 = ((api.android.view.View) oA2).getVisibility();
                    if (arg2 != 0) { block = 13; continue; }
                case 12:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    oA4 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    arg4 = ((api.android.view.View) oA4).getLeft();
                    oA5 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    arg5 = ((api.android.view.View) oA5).getTop();
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i0 = ((api.android.view.View) o0).getRight();
                    o2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i2 = ((api.android.view.View) o2).getBottom();
                    ((api.android.graphics.drawable.Drawable) oA2).setBounds(arg4, arg5, i0, i2);
                    block = 18; continue;
                case 13:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    if (oA2 == null) { block = 16; continue; }
                case 14:
                    arg2 = ((api.android.view.View) oA2).getVisibility();
                    if (arg2 != 0) { block = 16; continue; }
                case 15:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    oA4 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    arg4 = ((api.android.view.View) oA4).getLeft();
                    oA5 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    arg5 = ((api.android.view.View) oA5).getTop();
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    i0 = ((api.android.view.View) o0).getRight();
                    o2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    i2 = ((api.android.view.View) o2).getBottom();
                    ((api.android.graphics.drawable.Drawable) oA2).setBounds(arg4, arg5, i0, i2);
                    block = 18; continue;
                case 16:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    ((api.android.graphics.drawable.Drawable) oA2).setBounds(i0, i0, i0, i0);
                    block = 18; continue;
                case 17:
                    arg3 = i0;
                case 18:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsStacked = i1;
                    if (i1 == 0) { block = 21; continue; }
                case 19:
                    oA2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (oA2 == null) { block = 21; continue; }
                case 20:
                    arg3 = ((api.android.view.View) oA1).getLeft();
                    arg4 = ((api.android.view.View) oA1).getTop();
                    arg5 = ((api.android.view.View) oA1).getRight();
                    arg1 = ((api.android.view.View) oA1).getBottom();
                    ((api.android.graphics.drawable.Drawable) oA2).setBounds(arg3, arg4, arg5, arg1);
                    block = 22; continue;
                case 21:
                    if (arg3 == 0) { block = 23; continue; }
                case 22:
                    ((api.android.view.View) self).invalidate();
                case 23:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i1 = -2147483648;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mHeight;
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    arg2 = api.java.lang.Math.min(i0, arg2);
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i1);
                case 4:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    oA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    if (o0 == null) { block = 18; continue; }
                case 7:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i2 = 8;
                    if (i0 == i2) { block = 18; continue; }
                case 8:
                    i0 = 0x40000000;
                    if (arg1 == i0) { block = 18; continue; }
                case 9:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).isCollapsed(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).getMeasuredHeightWithMargins(o0);
                    block = 14; continue;
                case 11:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).isCollapsed(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mContextView;
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).getMeasuredHeightWithMargins(o0);
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    if (arg1 != i1) { block = 16; continue; }
                case 15:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg2);
                    block = 17; continue;
                case 16:
                    arg1 = 0x7fffffff;
                case 17:
                    arg2 = ((api.android.view.View) self).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    i1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).getMeasuredHeightWithMargins(o1);
                    i0 = i0 + i1;
                    arg1 = api.java.lang.Math.min(i0, arg1);
                    ((api.android.view.View) self).setMeasuredDimension(arg2, arg1);
                case 18:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$parent$onTouchEvent(arg1);
        iA1 = 1;
        return iA1;
    }

    /** setPrimaryBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setPrimaryBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    ((api.android.view.View) self).unscheduleDrawable(o0);
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i1 = ((api.android.view.View) o1).getTop();
                    o2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i2 = ((api.android.view.View) o2).getRight();
                    o3 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mActionBarView;
                    i3 = ((api.android.view.View) o3).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(iA1, i1, i2, i3);
                case 5:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 != null) { block = 11; continue; }
                case 7:
                    i0 = i1;
                    block = 11; continue;
                case 8:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (arg1 != null) { block = 11; continue; }
                case 9:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    ((api.android.view.View) self).invalidate();
                    api.androidx.appcompat.widget.ActionBarContainer$Api21Impl.invalidateOutline(self);
                    return;
            }
        }
    }

    /** setSplitBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setSplitBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    ((api.android.view.View) self).unscheduleDrawable(o0);
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, i0, i1, i2);
                case 6:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    i1 = 1;
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 8:
                    i0 = i1;
                    block = 12; continue;
                case 9:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    block = 8; continue;
                case 12:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    ((api.android.view.View) self).invalidate();
                    api.androidx.appcompat.widget.ActionBarContainer$Api21Impl.invalidateOutline(self);
                    return;
            }
        }
    }

    /** setStackedBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStackedBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    ((api.android.view.View) self).unscheduleDrawable(o0);
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsStacked;
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    i0 = ((api.android.view.View) o0).getLeft();
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    i1 = ((api.android.view.View) o1).getTop();
                    o2 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    i2 = ((api.android.view.View) o2).getRight();
                    o3 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    i3 = ((api.android.view.View) o3).getBottom();
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, i1, i2, i3);
                case 6:
                    iA1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 8:
                    i0 = i1;
                    block = 12; continue;
                case 9:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    block = 8; continue;
                case 12:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    ((api.android.view.View) self).invalidate();
                    api.androidx.appcompat.widget.ActionBarContainer$Api21Impl.invalidateOutline(self);
                    return;
            }
        }
    }

    /** setTabContainer(Landroidx/appcompat/widget/ScrollingTabContainerView;)V */
    public static void setTabContainer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).removeView(o0);
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mTabContainer = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) self).addView(arg1);
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o0).width = i1;
                    i1 = -2;
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) arg1).setAllowCollapse(i0);
                case 4:
                    return;
            }
        }
    }

    /** setTransitioning(Z)V */
    public static void setTransitioning(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsTransitioning = arg1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x60000;
                    block = 3; continue;
                case 2:
                    arg1 = 0x40000;
                case 3:
                    ((api.android.view.ViewGroup) self).setDescendantFocusability(arg1);
                    return;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = i0;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 5:
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 7:
                    o1 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 9:
                    return;
            }
        }
    }

    /** startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode; */
    public static Object startActionModeForChild(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** startActionModeForChild(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode; */
    public static Object startActionModeForChild$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.ViewGroup) self).$parent$startActionModeForChild(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mBackground;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mStackedBackground;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsStacked;
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mSplitBackground;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContainer) self).mIsSplit;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    return iA1;
            }
        }
    }
}
