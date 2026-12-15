package lowered.androidx.appcompat.widget;

/** ActionBarContextView.java (androidx.appcompat.widget.ActionBarContextView) */
public final class ActionBarContextView {
    /** Landroid/view/View; */
    public Object mClose;
    /** Landroid/view/View; */
    public Object mCloseButton;
    public int mCloseItemLayout;
    /** Landroid/view/View; */
    public Object mCustomView;
    /** Ljava/lang/CharSequence; */
    public Object mSubtitle;
    public int mSubtitleStyleRes;
    /** Landroid/widget/TextView; */
    public Object mSubtitleView;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    /** Landroid/widget/LinearLayout; */
    public Object mTitleLayout;
    public boolean mTitleOptional;
    public int mTitleStyleRes;
    /** Landroid/widget/TextView; */
    public Object mTitleView;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActionBarContextView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.actionModeStyle;
        ((api.androidx.appcompat.widget.ActionBarContextView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$init(arg1, arg2, arg3);
        o0 = api.androidx.appcompat.R$styleable.ActionMode;
        i1 = 0;
        o1 = null;
        arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0, arg3, i1);
        iA2 = api.androidx.appcompat.R$styleable.ActionMode_background;
        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(iA2);
        ((api.android.view.View) self).setBackground(arg2);
        iA2 = api.androidx.appcompat.R$styleable.ActionMode_titleTextStyle;
        iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(iA2, i1);
        ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleStyleRes = iA2;
        iA2 = api.androidx.appcompat.R$styleable.ActionMode_subtitleTextStyle;
        iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(iA2, i1);
        ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleStyleRes = iA2;
        iA2 = api.androidx.appcompat.R$styleable.ActionMode_height;
        iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getLayoutDimension(iA2, i1);
        ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight = iA2;
        iA2 = api.androidx.appcompat.R$styleable.ActionMode_closeItemLayout;
        arg3 = api.androidx.appcompat.R$layout.abc_action_mode_close_item_material;
        iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(iA2, arg3);
        ((api.androidx.appcompat.widget.ActionBarContextView) self).mCloseItemLayout = iA2;
        ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
        return;
    }

    /** initTitle()V */
    public static void initTitle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = api.androidx.appcompat.R$layout.abc_action_bar_title_item;
                    ((api.android.view.LayoutInflater) o0).inflate(i1, self);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = i0 + -1;
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout = o0;
                    i1 = api.androidx.appcompat.R$id.action_bar_title;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleView = o0;
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    i1 = api.androidx.appcompat.R$id.action_bar_subtitle;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleView = o0;
                    i0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleStyleRes;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleView;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleStyleRes;
                    ((api.android.widget.TextView) o0).setTextAppearance(o1, i2);
                case 3:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleStyleRes;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleView;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleStyleRes;
                    ((api.android.widget.TextView) o0).setTextAppearance(o1, i2);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleView;
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitle;
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleView;
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitle;
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitle;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i0 = i0 ^ 1;
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitle;
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    i1 = i1 ^ 1;
                    o2 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitleView;
                    i3 = 8;
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    i5 = i4;
                    block = 8; continue;
                case 7:
                    i5 = i3;
                case 8:
                    ((api.android.view.View) o2).setVisibility(i5);
                    o2 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i3 = i4;
                case 11:
                    ((api.android.view.View) o2).setVisibility(i3);
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    ((api.android.view.ViewGroup) self).addView(o0);
                case 13:
                    return;
            }
        }
    }

    /** animateToVisibility(I)V */
    public static void animateToVisibility(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$animateToVisibility(arg1);
        return;
    }

    /** canShowOverflowMenu()Z */
    public static int canShowOverflowMenu(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$canShowOverflowMenu();
        return i0;
    }

    /** closeMode()V */
    public static void closeMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).killMode();
                case 2:
                    return;
            }
        }
    }

    /** dismissPopupMenus()V */
    public static void dismissPopupMenus(Object self) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$dismissPopupMenus();
        return;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.view.ViewGroup$MarginLayoutParams.$allocate();
        i1 = -1;
        i2 = -2;
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).$init(i1, i2);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.view.ViewGroup$MarginLayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** getAnimatedVisibility()I */
    public static int getAnimatedVisibility(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$getAnimatedVisibility();
        return i0;
    }

    /** getContentHeight()I */
    public static int getContentHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$getContentHeight();
        return i0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitle;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitle;
        return o0;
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

    /** initForMode(Landroidx/appcompat/view/ActionMode;)V */
    public static void initForMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCloseItemLayout;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, self, i2);
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose = o0;
                    ((api.android.view.ViewGroup) self).addView(o0);
                    block = 4; continue;
                case 2:
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    ((api.android.view.ViewGroup) self).addView(o0);
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    i1 = api.androidx.appcompat.R$id.action_mode_close_button;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mCloseButton = o0;
                    o1 = api.androidx.appcompat.widget.ActionBarContextView$1.$allocate();
                    ((api.androidx.appcompat.widget.ActionBarContextView$1) o1).$init(self, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    arg1 = ((api.androidx.appcompat.view.ActionMode) arg1).getMenu();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).dismissPopupMenus();
                case 6:
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).$init(o1);
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter = o0;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).setReserveOverflow(i1);
                    o0 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i1 = -2;
                    i2 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o0).$init(i1, i2);
                    o1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    o2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mPopupContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).addMenuPresenter(o1, o2);
                    arg1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    arg1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).getMenuView(self);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionMenuView.class);
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView = arg1;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setBackground(o1);
                    arg1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView;
                    ((api.android.view.ViewGroup) self).addView(arg1, o0);
                    return;
            }
        }
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$isOverflowMenuShowPending();
        return i0;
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
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$isOverflowReserved();
        return i0;
    }

    /** isTitleOptional()Z */
    public static int isTitleOptional(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleOptional;
        return i0;
    }

    /** killMode()V */
    public static void killMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).removeAllViews();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView = o0;
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView = o0;
                    ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter = o0;
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCloseButton;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o1).setOnClickListener(o0);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).hideOverflowMenu();
                    o0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mActionMenuPresenter;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).hideSubMenus();
                case 2:
                    return;
            }
        }
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$onHoverEvent(arg1);
        return iA1;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i0 = arg4 - arg2;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i0 = i0 - i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                case 3:
                    i6 = ((api.android.view.View) self).getPaddingTop();
                    arg5 = arg5 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingTop();
                    arg5 = arg5 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingBottom();
                    arg3 = arg5 - arg3;
                    oA5 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    i7 = 8;
                    if (oA5 == null) { block = 12; continue; }
                case 4:
                    arg5 = ((api.android.view.View) oA5).getVisibility();
                    if (arg5 == i7) { block = 12; continue; }
                case 5:
                    oA5 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    oA5 = ((api.android.view.View) oA5).getLayoutParams();
                    oA5 = bridge.Runtime.cast(oA5, api.android.view.ViewGroup$MarginLayoutParams.class);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).rightMargin;
                    block = 8; continue;
                case 7:
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).leftMargin;
                case 8:
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).leftMargin;
                    block = 11; continue;
                case 10:
                    arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).rightMargin;
                case 11:
                    i8 = api.androidx.appcompat.widget.AbsActionBarView.next(i0, i1, arg1);
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    o0 = self;
                    i2 = i8;
                    i3 = i6;
                    i4 = arg3;
                    i5 = arg1;
                    i0 = ((api.androidx.appcompat.widget.AbsActionBarView) o0).positionChild(o1, i2, i3, i4, i5);
                    i8 = i8 + i0;
                    i0 = api.androidx.appcompat.widget.AbsActionBarView.next(i8, arg5, arg1);
                case 12:
                    arg5 = i0;
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    if (o1 != null) { block = 16; continue; }
                case 14:
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 == i7) { block = 16; continue; }
                case 15:
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    o0 = self;
                    i2 = arg5;
                    i3 = i6;
                    i4 = arg3;
                    i5 = arg1;
                    i0 = ((api.androidx.appcompat.widget.AbsActionBarView) o0).positionChild(o1, i2, i3, i4, i5);
                    arg5 = arg5 + i0;
                case 16:
                    i2 = arg5;
                    o1 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o0 = self;
                    i3 = i6;
                    i4 = arg3;
                    i5 = arg1;
                    ((api.androidx.appcompat.widget.AbsActionBarView) o0).positionChild(o1, i2, i3, i4, i5);
                case 18:
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    arg2 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = arg2;
                    block = 21; continue;
                case 20:
                    arg4 = arg4 - arg2;
                    arg2 = ((api.android.view.View) self).getPaddingRight();
                    arg4 = arg4 - arg2;
                    i3 = arg4;
                case 21:
                    o2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView;
                    if (o2 == null) { block = 23; continue; }
                case 22:
                    arg1 = arg1 ^ 1;
                    o1 = self;
                    i4 = i6;
                    i5 = arg3;
                    i6 = arg1;
                    ((api.androidx.appcompat.widget.AbsActionBarView) o1).positionChild(o2, i3, i4, i5, i6);
                case 23:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = 0x40000000;
                    if (i0 != i1) { block = 45; continue; }
                case 1:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (i0 == 0) { block = 44; continue; }
                case 2:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i0 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg2);
                case 5:
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    arg2 = arg2 + i2;
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = arg1 - i2;
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    i3 = i0 - arg2;
                    i4 = -2147483648;
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i4);
                    o6 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    i7 = 0;
                    o7 = null;
                    if (o6 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).measureChildView(o6, i2, i5, i7);
                    o6 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mClose;
                    o6 = ((api.android.view.View) o6).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).leftMargin;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).rightMargin;
                    i8 = i8 + i6;
                    i2 = i2 - i8;
                case 7:
                    o6 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView;
                    if (o6 == null) { block = 10; continue; }
                case 8:
                    o6 = ((api.android.view.View) o6).getParent();
                    if (o6 != self) { block = 10; continue; }
                case 9:
                    o6 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mMenuView;
                    i2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).measureChildView(o6, i2, i5, i7);
                case 10:
                    o6 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (o6 == null) { block = 23; continue; }
                case 11:
                    o8 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    if (o8 != null) { block = 23; continue; }
                case 12:
                    i8 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleOptional;
                    if (i8 == 0) { block = 22; continue; }
                case 13:
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i7);
                    o8 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    ((api.android.view.View) o8).measure(i6, i5);
                    o5 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    i5 = ((api.android.view.View) o5).getMeasuredWidth();
                    if (i5 > i2) { block = 15; continue; }
                case 14:
                    i6 = 1;
                    block = 16; continue;
                case 15:
                    i6 = i7;
                case 16:
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    i2 = i2 - i5;
                case 18:
                    o5 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    i6 = i7;
                    block = 21; continue;
                case 20:
                    i6 = 8;
                case 21:
                    ((api.android.view.View) o5).setVisibility(i6);
                    block = 23; continue;
                case 22:
                    i2 = ((api.androidx.appcompat.widget.AbsActionBarView) self).measureChildView(o6, i2, i5, i7);
                case 23:
                    o5 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    if (o5 == null) { block = 35; continue; }
                case 24:
                    o5 = ((api.android.view.View) o5).getLayoutParams();
                    i6 = ((api.android.view.ViewGroup$LayoutParams) o5).width;
                    i8 = -2;
                    if (i6 == i8) { block = 26; continue; }
                case 25:
                    i9 = i1;
                    block = 27; continue;
                case 26:
                    i9 = i4;
                case 27:
                    if (i6 < 0) { block = 29; continue; }
                case 28:
                    i2 = api.java.lang.Math.min(i6, i2);
                case 29:
                    i5 = ((api.android.view.ViewGroup$LayoutParams) o5).height;
                    if (i5 == i8) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    i1 = i4;
                case 32:
                    if (i5 < 0) { block = 34; continue; }
                case 33:
                    i3 = api.java.lang.Math.min(i5, i3);
                case 34:
                    o4 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i9);
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i1);
                    ((api.android.view.View) o4).measure(i2, i1);
                case 35:
                    i1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight;
                    if (i1 > 0) { block = 42; continue; }
                case 36:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = i7;
                case 37:
                    if (i7 >= i0) { block = 41; continue; }
                case 38:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i7);
                    i2 = ((api.android.view.View) o2).getMeasuredHeight();
                    i2 = i2 + arg2;
                    if (i2 <= i1) { block = 40; continue; }
                case 39:
                    i1 = i2;
                case 40:
                    i7 = i7 + 1;
                    block = 37; continue;
                case 41:
                    ((api.android.view.View) self).setMeasuredDimension(arg1, i1);
                    block = 43; continue;
                case 42:
                    ((api.android.view.View) self).setMeasuredDimension(arg1, i0);
                case 43:
                    return;
                case 44:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    o0 = " can only be used with android:layout_height=\"wrap_content\"";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 45:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    o0 = " can only be used with android:layout_width=\"match_parent\" (or fill_parent)";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$onTouchEvent(arg1);
        return iA1;
    }

    /** postShowOverflowMenu()V */
    public static void postShowOverflowMenu(Object self) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$postShowOverflowMenu();
        return;
    }

    /** setContentHeight(I)V */
    public static void setContentHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).mContentHeight = arg1;
        return;
    }

    /** setCustomView(Landroid/view/View;)V */
    public static void setCustomView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).removeView(o0);
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mCustomView = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleLayout = o0;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewGroup) self).addView(arg1);
                case 7:
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarContextView) self).mSubtitle = arg1;
        ((api.androidx.appcompat.widget.ActionBarContextView) self).initTitle();
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitle = arg1;
        ((api.androidx.appcompat.widget.ActionBarContextView) self).initTitle();
        api.androidx.core.view.ViewCompat.setAccessibilityPaneTitle(self, arg1);
        return;
    }

    /** setTitleOptional(Z)V */
    public static void setTitleOptional(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleOptional;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarContextView) self).mTitleOptional = arg1;
                    return;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$setVisibility(arg1);
        return;
    }

    /** setupAnimatorToVisibility(IJ)Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public static Object setupAnimatorToVisibility(Object self, int arg1, long arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.widget.AbsActionBarView) self).$parent$setupAnimatorToVisibility(arg1, arg2);
        return oA1;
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
