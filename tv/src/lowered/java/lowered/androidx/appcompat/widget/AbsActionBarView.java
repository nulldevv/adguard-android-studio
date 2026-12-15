package lowered.androidx.appcompat.widget;

/** AbsActionBarView.java (androidx.appcompat.widget.AbsActionBarView) */
public final class AbsActionBarView {
    public static final int FADE_DURATION = 200;
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object mActionMenuPresenter;
    public int mContentHeight;
    public boolean mEatingHover;
    public boolean mEatingTouch;
    /** Landroidx/appcompat/widget/ActionMenuView; */
    public Object mMenuView;
    /** Landroid/content/Context; */
    public Object mPopupContext;
    /** Landroidx/appcompat/widget/AbsActionBarView$VisibilityAnimListener; */
    public Object mVisAnimListener;
    /** Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public Object mVisibilityAnim;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    arg2 = api.androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.$allocate();
                    ((api.androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener) arg2).$init(self);
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisAnimListener = arg2;
                    arg2 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) arg2).$init();
                    oA3 = ((api.android.content.Context) arg1).getTheme();
                    i0 = api.androidx.appcompat.R$attr.actionBarPopupTheme;
                    i1 = 1;
                    arg3 = ((api.android.content.res.Resources$Theme) oA3).resolveAttribute(i0, arg2, i1);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = ((api.android.util.TypedValue) arg2).resourceId;
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA3 = api.android.view.ContextThemeWrapper.$allocate();
                    iA2 = ((api.android.util.TypedValue) arg2).resourceId;
                    ((api.android.view.ContextThemeWrapper) oA3).$init(arg1, iA2);
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mPopupContext = oA3;
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mPopupContext = arg1;
                case 4:
                    return;
            }
        }
    }

    /** access$001(Landroidx/appcompat/widget/AbsActionBarView;I)V */
    public static void access$001(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).$parent$setVisibility(arg2);
        return;
    }

    /** access$101(Landroidx/appcompat/widget/AbsActionBarView;I)V */
    public static void access$101(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).$parent$setVisibility(arg2);
        return;
    }

    /** next(IIZ)I */
    public static int next(int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 - arg2;
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** animateToVisibility(I)V */
    public static void animateToVisibility(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        l0 = 200L;
        oA1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).setupAnimatorToVisibility(arg1, l0);
        ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).start();
        return;
    }

    /** canShowOverflowMenu()Z */
    public static int canShowOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).isOverflowReserved();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** dismissPopupMenus()V */
    public static void dismissPopupMenus(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).dismissPopupMenus();
                case 2:
                    return;
            }
        }
    }

    /** getAnimatedVisibility()I */
    public static int getAnimatedVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisibilityAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisAnimListener;
                    i0 = ((api.androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener) o0).mFinalVisibility;
                    return i0;
                case 2:
                    i0 = ((api.android.view.View) self).getVisibility();
                    return i0;
            }
        }
    }

    /** getContentHeight()I */
    public static int getContentHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight;
        return i0;
    }

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).hideOverflowMenu();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).isOverflowMenuShowPending();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).isOverflowMenuShowing();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isOverflowReserved()Z */
    public static int isOverflowReserved(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).isOverflowReserved();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** measureChildView(Landroid/view/View;III)I */
    public static int measureChildView(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = -2147483648;
        i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
        ((api.android.view.View) arg1).measure(i0, arg3);
        iA1 = ((api.android.view.View) arg1).getMeasuredWidth();
        arg2 = arg2 - iA1;
        arg2 = arg2 - arg4;
        iA1 = 0;
        arg1 = null;
        iA1 = api.java.lang.Math.max(iA1, arg2);
        return iA1;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.appcompat.R$styleable.ActionBar;
                    i2 = api.androidx.appcompat.R$attr.actionBarStyle;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o3, o1, i2, i4);
                    i1 = api.androidx.appcompat.R$styleable.ActionBar_height;
                    i1 = ((api.android.content.res.TypedArray) o0).getLayoutDimension(i1, i4);
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).setContentHeight(i1);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).onConfigurationChanged(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    i2 = 9;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingHover = i1;
                case 2:
                    i3 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingHover;
                    i4 = 1;
                    if (i3 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$onHoverEvent(arg1);
                    if (i0 != i2) { block = 6; continue; }
                case 4:
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingHover = i4;
                case 6:
                    iA1 = 10;
                    if (i0 == iA1) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    if (i0 != iA1) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingHover = i1;
                case 9:
                    return i4;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingTouch = i1;
                case 2:
                    i2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingTouch;
                    i3 = 1;
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingTouch = i3;
                case 6:
                    if (i0 == i3) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    if (i0 != iA1) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mEatingTouch = i1;
                case 9:
                    return i3;
            }
        }
    }

    /** positionChild(Landroid/view/View;IIIZ)I */
    public static int positionChild(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    arg4 = arg4 - i1;
                    arg4 = arg4 / 2;
                    arg3 = arg3 + arg4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = arg2 - i0;
                    i1 = i1 + arg3;
                    ((api.android.view.View) arg1).layout(arg4, arg3, arg2, i1);
                    block = 3; continue;
                case 2:
                    arg4 = arg2 + i0;
                    i1 = i1 + arg3;
                    ((api.android.view.View) arg1).layout(arg2, arg3, arg4, i1);
                case 3:
                    if (arg5 == 0) { block = 5; continue; }
                case 4:
                    i0 = -i0;
                case 5:
                    return i0;
            }
        }
    }

    /** postShowOverflowMenu()V */
    public static void postShowOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AbsActionBarView$1.$allocate();
        ((api.androidx.appcompat.widget.AbsActionBarView$1) o0).$init(self);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** setContentHeight(I)V */
    public static void setContentHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getVisibility();
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisibilityAnim;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).cancel();
                case 3:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setupAnimatorToVisibility(IJ)Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public static Object setupAnimatorToVisibility(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisibilityAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getVisibility();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) self).setAlpha(Float.intBitsToFloat(i0));
                case 5:
                    o0 = api.androidx.core.view.ViewCompat.animate(self);
                    i1 = 0x3f800000;
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).alpha(Float.intBitsToFloat(i1));
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(arg2);
                    oA2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisAnimListener;
                    oA1 = ((api.androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener) oA2).withFinalVisibility(o0, arg1);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setListener(oA1);
                    return o0;
                case 6:
                    o1 = api.androidx.core.view.ViewCompat.animate(self);
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).alpha(Float.intBitsToFloat(i0));
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(arg2);
                    oA2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mVisAnimListener;
                    oA1 = ((api.androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener) oA2).withFinalVisibility(o0, arg1);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setListener(oA1);
                    return o0;
            }
        }
    }

    /** showOverflowMenu()Z */
    public static int showOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).showOverflowMenu();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}
