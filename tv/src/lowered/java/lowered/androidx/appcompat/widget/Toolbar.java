package lowered.androidx.appcompat.widget;

/** Toolbar.java (androidx.appcompat.widget.Toolbar) */
public final class Toolbar {
    public static final String TAG = "Toolbar";
    /** Landroidx/appcompat/view/menu/MenuPresenter$Callback; */
    public Object mActionMenuPresenterCallback;
    /** Landroid/window/OnBackInvokedCallback; */
    public Object mBackInvokedCallback;
    public boolean mBackInvokedCallbackEnabled;
    /** Landroid/window/OnBackInvokedDispatcher; */
    public Object mBackInvokedDispatcher;
    public int mButtonGravity;
    /** Landroid/widget/ImageButton; */
    public Object mCollapseButtonView;
    /** Ljava/lang/CharSequence; */
    public Object mCollapseDescription;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mCollapseIcon;
    public boolean mCollapsible;
    public int mContentInsetEndWithActions;
    public int mContentInsetStartWithNavigation;
    /** Landroidx/appcompat/widget/RtlSpacingHelper; */
    public Object mContentInsets;
    public boolean mEatingHover;
    public boolean mEatingTouch;
    /** Landroid/view/View; */
    public Object mExpandedActionView;
    /** Landroidx/appcompat/widget/Toolbar$ExpandedActionViewMenuPresenter; */
    public Object mExpandedMenuPresenter;
    public int mGravity;
    /** Ljava/util/ArrayList; */
    public Object mHiddenViews;
    /** Landroid/widget/ImageView; */
    public Object mLogoView;
    public int mMaxButtonHeight;
    /** Landroidx/appcompat/view/menu/MenuBuilder$Callback; */
    public Object mMenuBuilderCallback;
    /** Landroidx/core/view/MenuHostHelper; */
    public Object mMenuHostHelper;
    /** Landroidx/appcompat/widget/ActionMenuView; */
    public Object mMenuView;
    /** Landroidx/appcompat/widget/ActionMenuView$OnMenuItemClickListener; */
    public Object mMenuViewItemClickListener;
    /** Landroid/widget/ImageButton; */
    public Object mNavButtonView;
    /** Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener; */
    public Object mOnMenuItemClickListener;
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object mOuterActionMenuPresenter;
    /** Landroid/content/Context; */
    public Object mPopupContext;
    public int mPopupTheme;
    /** Ljava/util/ArrayList; */
    public Object mProvidedMenuItems;
    /** Ljava/lang/Runnable; */
    public Object mShowOverflowMenuRunnable;
    /** Ljava/lang/CharSequence; */
    public Object mSubtitleText;
    public int mSubtitleTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object mSubtitleTextColor;
    /** Landroid/widget/TextView; */
    public Object mSubtitleTextView;
    /** [I */
    public int[] mTempMargins;
    /** Ljava/util/ArrayList; */
    public Object mTempViews;
    public int mTitleMarginBottom;
    public int mTitleMarginEnd;
    public int mTitleMarginStart;
    public int mTitleMarginTop;
    /** Ljava/lang/CharSequence; */
    public Object mTitleText;
    public int mTitleTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object mTitleTextColor;
    /** Landroid/widget/TextView; */
    public Object mTitleTextView;
    /** Landroidx/appcompat/widget/ToolbarWidgetWrapper; */
    public Object mWrapper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.toolbarStyle;
        ((api.androidx.appcompat.widget.Toolbar) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    i0 = 0x800013;
                    ((api.androidx.appcompat.widget.Toolbar) self).mGravity = i0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.widget.Toolbar) self).mTempViews = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews = o0;
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.androidx.appcompat.widget.Toolbar) self).mTempMargins = o0;
                    o0 = api.androidx.core.view.MenuHostHelper.$allocate();
                    o1 = api.androidx.appcompat.widget.w.$allocate();
                    ((api.androidx.appcompat.widget.w) o1).$init(self);
                    ((api.androidx.core.view.MenuHostHelper) o0).$init(o1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.widget.Toolbar) self).mProvidedMenuItems = o0;
                    o0 = api.androidx.appcompat.widget.Toolbar$1.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$1) o0).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) self).mMenuViewItemClickListener = o0;
                    o0 = api.androidx.appcompat.widget.Toolbar$2.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$2) o0).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) self).mShowOverflowMenuRunnable = o0;
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.appcompat.R$styleable.Toolbar;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg2, o1, arg3, i2);
                    o5 = api.androidx.appcompat.R$styleable.Toolbar;
                    o7 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i9 = 0;
                    o9 = null;
                    o3 = self;
                    o4 = arg1;
                    o6 = arg2;
                    i8 = arg3;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o3, o4, o5, o6, o7, i8, i9);
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleTextAppearance;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextAppearance = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_subtitleTextAppearance;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextAppearance = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_android_gravity;
                    iA2 = ((api.androidx.appcompat.widget.Toolbar) self).mGravity;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInteger(iA1, iA2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mGravity = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_buttonGravity;
                    iA2 = 48;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInteger(iA1, iA2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mButtonGravity = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleMargin;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, i2);
                    iA2 = api.androidx.appcompat.R$styleable.Toolbar_titleMargins;
                    iA2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = api.androidx.appcompat.R$styleable.Toolbar_titleMargins;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA2, iA1);
                case 2:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginBottom = iA1;
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginTop = iA1;
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginEnd = iA1;
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginStart = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleMarginStart;
                    iA2 = -1;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginStart = iA1;
                case 4:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleMarginEnd;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    if (iA1 < 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginEnd = iA1;
                case 6:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleMarginTop;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    if (iA1 < 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginTop = iA1;
                case 8:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleMarginBottom;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    if (iA1 < 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginBottom = iA1;
                case 10:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_maxButtonHeight;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelSize(iA1, iA2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mMaxButtonHeight = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetStart;
                    iA2 = -2147483648;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    arg3 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetEnd;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(arg3, iA2);
                    i1 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetLeft;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelSize(i1, i2);
                    i3 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetRight;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelSize(i3, i2);
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureContentInsets();
                    o4 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    ((api.androidx.appcompat.widget.RtlSpacingHelper) o4).setAbsolute(i1, i3);
                    if (iA1 != iA2) { block = 12; continue; }
                case 11:
                    if (arg3 == iA2) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    ((api.androidx.appcompat.widget.RtlSpacingHelper) o1).setRelative(iA1, arg3);
                case 13:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetStartWithNavigation;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetStartWithNavigation = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_contentInsetEndWithActions;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelOffset(iA1, iA2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetEndWithActions = iA1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_collapseIcon;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawable(iA1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mCollapseIcon = arg1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_collapseContentDescription;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getText(iA1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mCollapseDescription = arg1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_title;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getText(iA1);
                    iA2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.widget.Toolbar) self).setTitle(arg1);
                case 15:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_subtitle;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getText(iA1);
                    iA2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA2 != 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.widget.Toolbar) self).setSubtitle(arg1);
                case 17:
                    arg1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext = arg1;
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_popupTheme;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    ((api.androidx.appcompat.widget.Toolbar) self).setPopupTheme(iA1);
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_navigationIcon;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawable(iA1);
                    if (arg1 == null) { block = 19; continue; }
                case 18:
                    ((api.androidx.appcompat.widget.Toolbar) self).setNavigationIcon(arg1);
                case 19:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_navigationContentDescription;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getText(iA1);
                    iA2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA2 != 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.appcompat.widget.Toolbar) self).setNavigationContentDescription(arg1);
                case 21:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_logo;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawable(iA1);
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    ((api.androidx.appcompat.widget.Toolbar) self).setLogo(arg1);
                case 23:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_logoDescription;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getText(iA1);
                    iA2 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA2 != 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.appcompat.widget.Toolbar) self).setLogoDescription(arg1);
                case 25:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleTextColor;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_titleTextColor;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(iA1);
                    ((api.androidx.appcompat.widget.Toolbar) self).setTitleTextColor(arg1);
                case 27:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_subtitleTextColor;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                    if (iA1 == 0) { block = 29; continue; }
                case 28:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_subtitleTextColor;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(iA1);
                    ((api.androidx.appcompat.widget.Toolbar) self).setSubtitleTextColor(arg1);
                case 29:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_menu;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                    if (iA1 == 0) { block = 31; continue; }
                case 30:
                    iA1 = api.androidx.appcompat.R$styleable.Toolbar_menu;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    ((api.androidx.appcompat.widget.Toolbar) self).inflateMenu(iA1);
                case 31:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    return;
            }
        }
    }

    /** addCustomViewsWithGravity(Ljava/util/List;I)V */
    public static void addCustomViewsWithGravity(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    i4 = ((api.android.view.View) self).getLayoutDirection();
                    arg2 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg2, i4);
                    ((api.java.util.List) arg1).clear();
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    i3 = i3 - i2;
                case 5:
                    if (i3 < 0) { block = 17; continue; }
                case 6:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o1 = ((api.android.view.View) o0).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i2 = ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o1).mViewType;
                    if (i2 != 0) { block = 10; continue; }
                case 7:
                    i2 = ((api.androidx.appcompat.widget.Toolbar) self).shouldLayout(o0);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    i1 = ((api.androidx.appcompat.app.ActionBar$LayoutParams) o1).gravity;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).getChildHorizontalGravity(i1);
                    if (i1 != arg2) { block = 10; continue; }
                case 9:
                    ((api.java.util.List) arg1).add(o0);
                case 10:
                    i3 = i3 + -1;
                    block = 5; continue;
                case 11:
                    if (i1 >= i3) { block = 17; continue; }
                case 12:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o0).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i4 = ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o2).mViewType;
                    if (i4 != 0) { block = 16; continue; }
                case 13:
                    i4 = ((api.androidx.appcompat.widget.Toolbar) self).shouldLayout(o0);
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    i2 = ((api.androidx.appcompat.app.ActionBar$LayoutParams) o2).gravity;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) self).getChildHorizontalGravity(i2);
                    if (i2 != arg2) { block = 16; continue; }
                case 15:
                    ((api.java.util.List) arg1).add(o0);
                case 16:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 17:
                    return;
            }
        }
    }

    /** addSystemView(Landroid/view/View;Z)V */
    public static void addSystemView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateDefaultLayoutParams();
                    block = 5; continue;
                case 2:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).checkLayoutParams(o0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateLayoutParams(o0);
                    block = 5; continue;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                case 5:
                    i1 = 1;
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).mViewType = i1;
                    if (arg2 == 0) { block = 8; continue; }
                case 6:
                    oA2 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedActionView;
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) arg1).setLayoutParams(o0);
                    oA2 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    block = 9; continue;
                case 8:
                    ((api.android.view.ViewGroup) self).addView(arg1, o0);
                case 9:
                    return;
            }
        }
    }

    /** ensureContentInsets()V */
    public static void ensureContentInsets(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.RtlSpacingHelper.$allocate();
                    ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).$init();
                    ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets = o0;
                case 2:
                    return;
            }
        }
    }

    /** ensureLogoView()V */
    public static void ensureLogoView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatImageView.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.AppCompatImageView) o0).$init(o1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mLogoView = o0;
                case 2:
                    return;
            }
        }
    }

    /** ensureMenu()V */
    public static void ensureMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureMenuView();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).peekMenu();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).getMenu();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) o1).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter = o1;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    i2 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuView) o1).setExpandedActionViewsExclusive(i2);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).addMenuPresenter(o1, o2);
                    ((api.androidx.appcompat.widget.Toolbar) self).updateBackInvokedCallbackState();
                case 4:
                    return;
            }
        }
    }

    /** ensureMenuView()V */
    public static void ensureMenuView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ActionMenuView.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).$init(o1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mMenuView = o0;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupTheme;
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).setPopupTheme(i1);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuViewItemClickListener;
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).setOnMenuItemClickListener(o1);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mActionMenuPresenterCallback;
                    o2 = api.androidx.appcompat.widget.Toolbar$3.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$3) o2).$init(self);
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).setMenuCallbacks(o1, o2);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateDefaultLayoutParams();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mButtonGravity;
                    i1 = i1 & 112;
                    i2 = 0x800005;
                    i1 = i1 | i2;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).gravity = i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.Toolbar) self).addSystemView(o0, i1);
                case 2:
                    return;
            }
        }
    }

    /** ensureNavButtonView()V */
    public static void ensureNavButtonView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatImageButton.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = 0;
                    o2 = null;
                    i3 = api.androidx.appcompat.R$attr.toolbarNavigationButtonStyle;
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).$init(o1, o2, i3);
                    ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView = o0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateDefaultLayoutParams();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mButtonGravity;
                    i1 = i1 & 112;
                    i2 = 0x800003;
                    i1 = i1 | i2;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).gravity = i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                case 2:
                    return;
            }
        }
    }

    /** getChildHorizontalGravity(I)I */
    public static int getChildHorizontalGravity(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    arg1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg1, i0);
                    arg1 = arg1 & 7;
                    i1 = 1;
                    if (arg1 == i1) { block = 6; continue; }
                case 1:
                    i2 = 3;
                    if (arg1 == i2) { block = 6; continue; }
                case 2:
                    i3 = 5;
                    if (arg1 == i3) { block = 6; continue; }
                case 3:
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    return i2;
                case 6:
                    return arg1;
            }
        }
    }

    /** getChildTop(Landroid/view/View;I)I */
    public static int getChildTop(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    i1 = 0;
                    o1 = null;
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = iA1 - arg2;
                    arg2 = arg2 / 2;
                    block = 3; continue;
                case 2:
                    arg2 = i1;
                case 3:
                    i2 = ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).gravity;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) self).getChildVerticalGravity(i2);
                    i3 = 48;
                    if (i2 == i3) { block = 11; continue; }
                case 4:
                    i3 = 80;
                    if (i2 == i3) { block = 10; continue; }
                case 5:
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = ((api.android.view.View) self).getHeight();
                    i4 = i3 - arg2;
                    i4 = i4 - i2;
                    i4 = i4 - iA1;
                    i4 = i4 / 2;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    if (i4 >= i5) { block = 7; continue; }
                case 6:
                    i4 = i5;
                    block = 9; continue;
                case 7:
                    i3 = i3 - i2;
                    i3 = i3 - iA1;
                    i3 = i3 - i4;
                    i3 = i3 - arg2;
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    if (i3 >= iA1) { block = 9; continue; }
                case 8:
                    iA1 = iA1 - i3;
                    i4 = i4 - iA1;
                    i4 = api.java.lang.Math.max(i1, i4);
                case 9:
                    arg2 = arg2 + i4;
                    return arg2;
                case 10:
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i1 = i1 - iA1;
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i1 = i1 - iA1;
                    i1 = i1 - arg2;
                    return i1;
                case 11:
                    iA1 = ((api.android.view.View) self).getPaddingTop();
                    iA1 = iA1 - arg2;
                    return iA1;
            }
        }
    }

    /** getChildVerticalGravity(I)I */
    public static int getChildVerticalGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 112;
                    i0 = 16;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 48;
                    if (arg1 == i0) { block = 4; continue; }
                case 2:
                    i0 = 80;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mGravity;
                    arg1 = arg1 & 112;
                case 4:
                    return arg1;
            }
        }
    }

    /** getCurrentMenuItems()Ljava/util/ArrayList; */
    public static Object getCurrentMenuItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.android.view.Menu) o1).size();
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.android.view.Menu) o1).getItem(i2);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getHorizontalMargins(Landroid/view/View;)I */
    public static int getHorizontalMargins(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginStart();
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).getMarginEnd();
        i0 = i0 + iA1;
        return i0;
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.view.SupportMenuInflater.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.view.SupportMenuInflater) o0).$init(o1);
        return o0;
    }

    /** getVerticalMargins(Landroid/view/View;)I */
    public static int getVerticalMargins(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
        i0 = i0 + iA1;
        return i0;
    }

    /** getViewListMeasuredWidth(Ljava/util/List;[I)I */
    public static int getViewListMeasuredWidth(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((int[]) arg2)[i0];
                    i2 = 1;
                    iA2 = ((int[]) arg2)[i2];
                    i2 = ((api.java.util.List) arg1).size();
                    i3 = i0;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.List) arg1).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    o6 = ((api.android.view.View) o5).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).leftMargin;
                    i7 = i7 - i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).rightMargin;
                    i1 = i1 - iA2;
                    iA2 = api.java.lang.Math.max(i0, i7);
                    i6 = api.java.lang.Math.max(i0, i1);
                    i7 = -i7;
                    i7 = api.java.lang.Math.max(i0, i7);
                    i1 = -i1;
                    i1 = api.java.lang.Math.max(i0, i1);
                    i5 = ((api.android.view.View) o5).getMeasuredWidth();
                    iA2 = iA2 + i5;
                    iA2 = iA2 + i6;
                    i4 = i4 + iA2;
                    i3 = i3 + 1;
                    iA2 = i1;
                    i1 = i7;
                    block = 1; continue;
                case 3:
                    return i4;
            }
        }
    }

    /** isChildOrHidden(Landroid/view/View;)Z */
    public static int isChildOrHidden(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == self) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    iA1 = ((api.java.util.ArrayList) o0).contains(arg1);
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

    /** layoutChildLeft(Landroid/view/View;I[II)I */
    public static int layoutChildLeft(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
        i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        i2 = 0;
        o2 = null;
        i3 = ((int[]) arg3)[i2];
        i1 = i1 - i3;
        i3 = api.java.lang.Math.max(i2, i1);
        arg2 = arg2 + i3;
        i1 = -i1;
        i1 = api.java.lang.Math.max(i2, i1);
        ((int[]) arg3)[i2] = i1;
        iA3 = ((api.androidx.appcompat.widget.Toolbar) self).getChildTop(arg1, arg4);
        arg4 = ((api.android.view.View) arg1).getMeasuredWidth();
        i1 = arg2 + arg4;
        i2 = ((api.android.view.View) arg1).getMeasuredHeight();
        i2 = i2 + iA3;
        ((api.android.view.View) arg1).layout(arg2, iA3, i1, i2);
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        arg4 = arg4 + iA1;
        arg2 = arg2 + arg4;
        return arg2;
    }

    /** layoutChildRight(Landroid/view/View;I[II)I */
    public static int layoutChildRight(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
        i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        i2 = 1;
        i3 = ((int[]) arg3)[i2];
        i1 = i1 - i3;
        i3 = 0;
        o3 = null;
        i4 = api.java.lang.Math.max(i3, i1);
        arg2 = arg2 - i4;
        i1 = -i1;
        i1 = api.java.lang.Math.max(i3, i1);
        ((int[]) arg3)[i2] = i1;
        iA3 = ((api.androidx.appcompat.widget.Toolbar) self).getChildTop(arg1, arg4);
        arg4 = ((api.android.view.View) arg1).getMeasuredWidth();
        i1 = arg2 - arg4;
        i2 = ((api.android.view.View) arg1).getMeasuredHeight();
        i2 = i2 + iA3;
        ((api.android.view.View) arg1).layout(i1, iA3, arg2, i2);
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        arg4 = arg4 + iA1;
        arg2 = arg2 - arg4;
        return arg2;
    }

    /** measureChildCollapseMargins(Landroid/view/View;IIII[I)I */
    public static int measureChildCollapseMargins(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA6 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
        i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        i2 = 0;
        o2 = null;
        i3 = ((int[]) arg6)[i2];
        i1 = i1 - i3;
        i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        i4 = 1;
        i5 = ((int[]) arg6)[i4];
        i3 = i3 - i5;
        i5 = api.java.lang.Math.max(i2, i1);
        i6 = api.java.lang.Math.max(i2, i3);
        i5 = i5 + i6;
        i1 = -i1;
        i1 = api.java.lang.Math.max(i2, i1);
        ((int[]) arg6)[i2] = i1;
        i1 = -i3;
        i1 = api.java.lang.Math.max(i2, i1);
        ((int[]) arg6)[i4] = i1;
        iA6 = ((api.android.view.View) self).getPaddingLeft();
        i1 = ((api.android.view.View) self).getPaddingRight();
        iA6 = iA6 + i1;
        iA6 = iA6 + i5;
        iA6 = iA6 + arg3;
        arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
        arg2 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, iA6, arg3);
        arg3 = ((api.android.view.View) self).getPaddingTop();
        iA6 = ((api.android.view.View) self).getPaddingBottom();
        arg3 = arg3 + iA6;
        iA6 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
        arg3 = arg3 + iA6;
        iA6 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        arg3 = arg3 + iA6;
        arg3 = arg3 + arg5;
        arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
        arg3 = api.android.view.ViewGroup.getChildMeasureSpec(arg4, arg3, arg5);
        ((api.android.view.View) arg1).measure(arg2, arg3);
        iA1 = ((api.android.view.View) arg1).getMeasuredWidth();
        iA1 = iA1 + i5;
        return iA1;
    }

    /** measureChildConstrained(Landroid/view/View;IIIII)V */
    public static void measureChildConstrained(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 + i2;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i1 = i1 + i2;
                    i1 = i1 + arg3;
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    arg2 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, i1, arg3);
                    arg3 = ((api.android.view.View) self).getPaddingTop();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    arg3 = arg3 + i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    arg3 = arg3 + i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    arg3 = arg3 + i1;
                    arg3 = arg3 + arg5;
                    arg5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    arg3 = api.android.view.ViewGroup.getChildMeasureSpec(arg4, arg3, arg5);
                    arg4 = api.android.view.View$MeasureSpec.getMode(arg3);
                    arg5 = 0x40000000;
                    if (arg4 == arg5) { block = 5; continue; }
                case 1:
                    if (arg6 < 0) { block = 5; continue; }
                case 2:
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.android.view.View$MeasureSpec.getSize(arg3);
                    arg6 = api.java.lang.Math.min(arg3, arg6);
                case 4:
                    arg3 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg6, arg5);
                case 5:
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                    return;
            }
        }
    }

    /** onCreateMenu()V */
    public static void onCreateMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
        o1 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentMenuItems();
        o2 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper;
        o3 = ((api.androidx.appcompat.widget.Toolbar) self).getMenuInflater();
        ((api.androidx.core.view.MenuHostHelper) o2).onCreateMenu(o0, o3);
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentMenuItems();
        ((api.java.util.ArrayList) o0).removeAll(o1);
        ((api.androidx.appcompat.widget.Toolbar) self).mProvidedMenuItems = o0;
        return;
    }

    /** postShowOverflowMenu()V */
    public static void postShowOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mShowOverflowMenuRunnable;
        ((api.android.view.View) self).removeCallbacks(o0);
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mShowOverflowMenuRunnable;
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** shouldCollapse()Z */
    public static int shouldCollapse(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapsible;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 9; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.androidx.appcompat.widget.Toolbar) self).shouldLayout(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 5:
                    i4 = ((api.android.view.View) o3).getMeasuredWidth();
                    if (i4 <= 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.android.view.View) o3).getMeasuredHeight();
                    if (i3 <= 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** shouldLayout(Landroid/view/View;)Z */
    public static int shouldLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 != self) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    i0 = 8;
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** addChildrenForExpandedActionView()V */
    public static void addChildrenForExpandedActionView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    ((api.android.view.ViewGroup) self).addView(o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void addMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;)V */
    public static void addMenuProvider$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1, arg2);
        return;
    }

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V */
    public static void addMenuProvider$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).addMenuProvider(arg1, arg2, arg3);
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
                    i0 = ((api.android.view.View) self).getVisibility();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).isOverflowReserved();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar$LayoutParams ? 1 : 0);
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

    /** collapseActionView()V */
    public static void collapseActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) o0).mCurrentExpandedItem;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.view.menu.MenuItemImpl) o0).collapseActionView();
                case 5:
                    return;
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
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).dismissPopupMenus();
                case 2:
                    return;
            }
        }
    }

    /** ensureCollapseButtonView()V */
    public static void ensureCollapseButtonView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatImageButton.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = 0;
                    o2 = null;
                    i3 = api.androidx.appcompat.R$attr.toolbarNavigationButtonStyle;
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).$init(o1, o2, i3);
                    ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView = o0;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseIcon;
                    ((api.android.widget.ImageView) o0).setImageDrawable(o1);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseDescription;
                    ((api.android.view.View) o0).setContentDescription(o1);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateDefaultLayoutParams();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mButtonGravity;
                    i1 = i1 & 112;
                    i2 = 0x800003;
                    i1 = i1 | i2;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).gravity = i1;
                    i1 = 2;
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).mViewType = i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    o1 = api.androidx.appcompat.widget.Toolbar$4.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$4) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    return;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/appcompat/widget/Toolbar$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.Toolbar) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.widget.Toolbar) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/Toolbar$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/Toolbar$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    i0 = (arg1 instanceof api.androidx.appcompat.app.ActionBar$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.app.ActionBar$LayoutParams.class);
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 4:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init$3(arg1);
                    return o0;
                case 6:
                    o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init$4(arg1);
                    return o0;
            }
        }
    }

    /** getCollapseContentDescription()Ljava/lang/CharSequence; */
    public static Object getCollapseContentDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getContentDescription();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getCollapseIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCollapseIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getContentInsetEnd()I */
    public static int getContentInsetEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).getEnd();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getContentInsetEndWithActions()I */
    public static int getContentInsetEndWithActions(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetEndWithActions;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetEnd();
                case 3:
                    return i0;
            }
        }
    }

    /** getContentInsetLeft()I */
    public static int getContentInsetLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).getLeft();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getContentInsetRight()I */
    public static int getContentInsetRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).getRight();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getContentInsetStart()I */
    public static int getContentInsetStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).getStart();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getContentInsetStartWithNavigation()I */
    public static int getContentInsetStartWithNavigation(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetStartWithNavigation;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetStart();
                case 3:
                    return i0;
            }
        }
    }

    /** getCurrentContentInsetEnd()I */
    public static int getCurrentContentInsetEnd(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).peekMenu();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).hasVisibleItems();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetEnd();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetEndWithActions;
                    i2 = 0;
                    o2 = null;
                    i1 = api.java.lang.Math.max(i1, i2);
                    i0 = api.java.lang.Math.max(i0, i1);
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetEnd();
                case 5:
                    return i0;
            }
        }
    }

    /** getCurrentContentInsetLeft()I */
    public static int getCurrentContentInsetLeft(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetEnd();
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetStart();
                case 3:
                    return i0;
            }
        }
    }

    /** getCurrentContentInsetRight()I */
    public static int getCurrentContentInsetRight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetStart();
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetEnd();
                case 3:
                    return i0;
            }
        }
    }

    /** getCurrentContentInsetStart()I */
    public static int getCurrentContentInsetStart(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetStart();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetStartWithNavigation;
                    i2 = 0;
                    o2 = null;
                    i1 = api.java.lang.Math.max(i1, i2);
                    i0 = api.java.lang.Math.max(i0, i1);
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).getContentInsetStart();
                case 3:
                    return i0;
            }
        }
    }

    /** getLogo()Landroid/graphics/drawable/Drawable; */
    public static Object getLogo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getLogoDescription()Ljava/lang/CharSequence; */
    public static Object getLogoDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getContentDescription();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureMenu();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).getMenu();
        return o0;
    }

    /** getNavButtonView()Landroid/view/View; */
    public static Object getNavButtonView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
        return o0;
    }

    /** getNavigationContentDescription()Ljava/lang/CharSequence; */
    public static Object getNavigationContentDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getContentDescription();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getNavigationIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getNavigationIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getOuterActionMenuPresenter()Landroidx/appcompat/widget/ActionMenuPresenter; */
    public static Object getOuterActionMenuPresenter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mOuterActionMenuPresenter;
        return o0;
    }

    /** getOverflowIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getOverflowIcon(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureMenu();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
        o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).getOverflowIcon();
        return o0;
    }

    /** getPopupContext()Landroid/content/Context; */
    public static Object getPopupContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
        return o0;
    }

    /** getPopupTheme()I */
    public static int getPopupTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupTheme;
        return i0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleText;
        return o0;
    }

    /** getSubtitleTextView()Landroid/widget/TextView; */
    public static Object getSubtitleTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleText;
        return o0;
    }

    /** getTitleMarginBottom()I */
    public static int getTitleMarginBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginBottom;
        return i0;
    }

    /** getTitleMarginEnd()I */
    public static int getTitleMarginEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginEnd;
        return i0;
    }

    /** getTitleMarginStart()I */
    public static int getTitleMarginStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginStart;
        return i0;
    }

    /** getTitleMarginTop()I */
    public static int getTitleMarginTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginTop;
        return i0;
    }

    /** getTitleTextView()Landroid/widget/TextView; */
    public static Object getTitleTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
        return o0;
    }

    /** getWrapper()Landroidx/appcompat/widget/DecorToolbar; */
    public static Object getWrapper(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ToolbarWidgetWrapper.$allocate();
                    i1 = 1;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) o0).$init(self, i1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mWrapper = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mWrapper;
                    return o0;
            }
        }
    }

    /** hasExpandedActionView()Z */
    public static int hasExpandedActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) o0).mCurrentExpandedItem;
                    if (o0 == null) { block = 3; continue; }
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

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).hideOverflowMenu();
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

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).getMenuInflater();
        o1 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
        ((api.android.view.MenuInflater) o0).inflate(arg1, o1);
        return;
    }

    /** invalidateMenu()V */
    public static void invalidateMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mProvidedMenuItems;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.MenuItem.class);
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).getMenu();
                    i1 = ((api.android.view.MenuItem) o1).getItemId();
                    ((api.android.view.Menu) o2).removeItem(i1);
                    block = 1; continue;
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).onCreateMenu();
                    return;
            }
        }
    }

    /** isBackInvokedCallbackEnabled()Z */
    public static int isBackInvokedCallbackEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallbackEnabled;
        return i0;
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).isOverflowMenuShowPending();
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

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).isOverflowMenuShowing();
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

    /** isTitleTruncated()Z */
    public static int isTitleTruncated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.android.widget.TextView) o0).getLayout();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = ((api.android.text.Layout) o0).getLineCount();
                    i3 = i1;
                case 5:
                    if (i3 >= i2) { block = 9; continue; }
                case 6:
                    i4 = ((api.android.text.Layout) o0).getEllipsisCount(i3);
                    if (i4 <= 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    return i0;
                case 8:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 9:
                    return i1;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
        ((api.androidx.appcompat.widget.Toolbar) self).updateBackInvokedCallbackState();
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mShowOverflowMenuRunnable;
        ((api.android.view.View) self).removeCallbacks(o0);
        ((api.androidx.appcompat.widget.Toolbar) self).updateBackInvokedCallbackState();
        return;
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
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingHover = i1;
                case 2:
                    i3 = ((api.androidx.appcompat.widget.Toolbar) self).mEatingHover;
                    i4 = 1;
                    if (i3 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$onHoverEvent(arg1);
                    if (i0 != i2) { block = 6; continue; }
                case 4:
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingHover = i4;
                case 6:
                    iA1 = 10;
                    if (i0 == iA1) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    if (i0 != iA1) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingHover = i1;
                case 9:
                    return i4;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.android.view.View) self).getLayoutDirection();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != i3) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i4 = ((api.android.view.View) self).getWidth();
                    i5 = ((api.android.view.View) self).getHeight();
                    i6 = ((api.android.view.View) self).getPaddingLeft();
                    i7 = ((api.android.view.View) self).getPaddingRight();
                    i8 = ((api.android.view.View) self).getPaddingTop();
                    i9 = ((api.android.view.View) self).getPaddingBottom();
                    i10 = i4 - i7;
                    o11 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempMargins;
                    ((int[]) o11)[i3] = i2;
                    ((int[]) o11)[i2] = i2;
                    i12 = api.androidx.core.view.ViewCompat.getMinimumHeight(self);
                    if (i12 < 0) { block = 5; continue; }
                case 4:
                    i13 = arg5 - arg3;
                    i12 = api.java.lang.Math.min(i12, i13);
                    block = 6; continue;
                case 5:
                    i12 = i2;
                case 6:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mNavButtonView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o13);
                    if (i13 == 0) { block = 11; continue; }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mNavButtonView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o13, i10, o11, i12);
                    i14 = i13;
                    i13 = i6;
                    block = 12; continue;
                case 9:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mNavButtonView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o13, i6, o11, i12);
                case 10:
                    i14 = i10;
                    block = 12; continue;
                case 11:
                    i13 = i6;
                    block = 10; continue;
                case 12:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mCollapseButtonView;
                    i15 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o15);
                    if (i15 == 0) { block = 16; continue; }
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mCollapseButtonView;
                    i14 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o15, i14, o11, i12);
                    block = 16; continue;
                case 15:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mCollapseButtonView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o15, i13, o11, i12);
                case 16:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mMenuView;
                    i15 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o15);
                    if (i15 == 0) { block = 20; continue; }
                case 17:
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mMenuView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o15, i13, o11, i12);
                    block = 20; continue;
                case 19:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mMenuView;
                    i14 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o15, i14, o11, i12);
                case 20:
                    i15 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetLeft();
                    i16 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetRight();
                    i3 = i15 - i13;
                    i3 = api.java.lang.Math.max(i2, i3);
                    ((int[]) o11)[i2] = i3;
                    i3 = i10 - i14;
                    i3 = i16 - i3;
                    i3 = api.java.lang.Math.max(i2, i3);
                    i17 = 1;
                    ((int[]) o11)[i17] = i3;
                    i3 = api.java.lang.Math.max(i13, i15);
                    i10 = i10 - i16;
                    i10 = api.java.lang.Math.min(i14, i10);
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mExpandedActionView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o13);
                    if (i13 == 0) { block = 24; continue; }
                case 21:
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mExpandedActionView;
                    i10 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o13, i10, o11, i12);
                    block = 24; continue;
                case 23:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mExpandedActionView;
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o13, i3, o11, i12);
                case 24:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mLogoView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o13);
                    if (i13 == 0) { block = 28; continue; }
                case 25:
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mLogoView;
                    i10 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o13, i10, o11, i12);
                    block = 28; continue;
                case 27:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mLogoView;
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o13, i3, o11, i12);
                case 28:
                    o13 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i13 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o13);
                    o14 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i14 = ((api.androidx.appcompat.widget.Toolbar) o0).shouldLayout(o14);
                    if (i13 == 0) { block = 30; continue; }
                case 29:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    o15 = ((api.android.view.View) o15).getLayoutParams();
                    o15 = bridge.Runtime.cast(o15, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o15).topMargin;
                    arg4 = i7;
                    o7 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i7 = ((api.android.view.View) o7).getMeasuredHeight();
                    i2 = i2 + i7;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o15).bottomMargin;
                    i2 = i2 + i7;
                    block = 31; continue;
                case 30:
                    arg4 = i7;
                    i2 = 0;
                    o2 = null;
                case 31:
                    if (i14 == 0) { block = 33; continue; }
                case 32:
                    o7 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    o7 = ((api.android.view.View) o7).getLayoutParams();
                    o7 = bridge.Runtime.cast(o7, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i15 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i16 = i4;
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i4 = ((api.android.view.View) o4).getMeasuredHeight();
                    i15 = i15 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i15 = i15 + i4;
                    i2 = i2 + i15;
                    block = 34; continue;
                case 33:
                    i16 = i4;
                case 34:
                    if (i13 != 0) { block = 39; continue; }
                case 35:
                    if (i14 == 0) { block = 37; continue; }
                case 36:
                    block = 39; continue;
                case 37:
                    i18 = i6;
                    arg3 = i12;
                case 38:
                    i2 = 0;
                    o2 = null;
                    block = 86; continue;
                case 39:
                    if (i13 == 0) { block = 41; continue; }
                case 40:
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    block = 42; continue;
                case 41:
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                case 42:
                    if (i14 == 0) { block = 44; continue; }
                case 43:
                    o7 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    block = 45; continue;
                case 44:
                    o7 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                case 45:
                    o4 = ((api.android.view.View) o4).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    o7 = ((api.android.view.View) o7).getLayoutParams();
                    o7 = bridge.Runtime.cast(o7, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    if (i13 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i15 = ((api.android.view.View) o15).getMeasuredWidth();
                    if (i15 > 0) { block = 49; continue; }
                case 47:
                    if (i14 == 0) { block = 50; continue; }
                case 48:
                    o15 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i15 = ((api.android.view.View) o15).getMeasuredWidth();
                    if (i15 <= 0) { block = 50; continue; }
                case 49:
                    i17 = 1;
                    block = 51; continue;
                case 50:
                    i17 = 0;
                    o17 = null;
                case 51:
                    i15 = ((api.androidx.appcompat.widget.Toolbar) o0).mGravity;
                    i15 = i15 & 112;
                    i18 = i6;
                    i6 = 48;
                    if (i15 == i6) { block = 59; continue; }
                case 52:
                    i6 = 80;
                    if (i15 == i6) { block = 58; continue; }
                case 53:
                    i6 = i5 - i8;
                    i6 = i6 - i9;
                    i6 = i6 - i2;
                    i6 = i6 / 2;
                    i15 = ((api.android.view.ViewGroup$MarginLayoutParams) o4).topMargin;
                    arg3 = i12;
                    i12 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginTop;
                    arg5 = i3;
                    i3 = i15 + i12;
                    if (i6 >= i3) { block = 55; continue; }
                case 54:
                    i6 = i15 + i12;
                    block = 57; continue;
                case 55:
                    i5 = i5 - i9;
                    i5 = i5 - i2;
                    i5 = i5 - i6;
                    i5 = i5 - i8;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o4).bottomMargin;
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginBottom;
                    i2 = i2 + i3;
                    if (i5 >= i2) { block = 57; continue; }
                case 56:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i2 = i2 + i3;
                    i2 = i2 - i5;
                    i6 = i6 - i2;
                    i2 = 0;
                    o2 = null;
                    i6 = api.java.lang.Math.max(i2, i6);
                case 57:
                    i8 = i8 + i6;
                    block = 60; continue;
                case 58:
                    arg5 = i3;
                    arg3 = i12;
                    i5 = i5 - i9;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i5 = i5 - i3;
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginBottom;
                    i5 = i5 - i3;
                    i8 = i5 - i2;
                    block = 60; continue;
                case 59:
                    arg5 = i3;
                    arg3 = i12;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o4).topMargin;
                    i2 = i2 + i3;
                    i3 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginTop;
                    i8 = i2 + i3;
                case 60:
                    if (i1 == 0) { block = 74; continue; }
                case 61:
                    if (i17 == 0) { block = 64; continue; }
                case 62:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginStart;
                case 63:
                    i2 = 1;
                    block = 65; continue;
                case 64:
                    i1 = 0;
                    o1 = null;
                    block = 63; continue;
                case 65:
                    i3 = ((int[]) o11)[i2];
                    i1 = i1 - i3;
                    i3 = 0;
                    o3 = null;
                    i4 = api.java.lang.Math.max(i3, i1);
                    i10 = i10 - i4;
                    i1 = -i1;
                    i1 = api.java.lang.Math.max(i3, i1);
                    ((int[]) o11)[i2] = i1;
                    if (i13 == 0) { block = 67; continue; }
                case 66:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i2 = ((api.android.view.View) o2).getMeasuredWidth();
                    i2 = i10 - i2;
                    o3 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i3 = ((api.android.view.View) o3).getMeasuredHeight();
                    i3 = i3 + i8;
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    ((api.android.view.View) o4).layout(i2, i8, i10, i3);
                    i4 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginEnd;
                    i2 = i2 - i4;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i8 = i3 + i1;
                    block = 68; continue;
                case 67:
                    i2 = i10;
                case 68:
                    if (i14 == 0) { block = 70; continue; }
                case 69:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    i8 = i8 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i1 = ((api.android.view.View) o1).getMeasuredWidth();
                    i1 = i10 - i1;
                    o3 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i3 = ((api.android.view.View) o3).getMeasuredHeight();
                    i3 = i3 + i8;
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    ((api.android.view.View) o4).layout(i1, i8, i10, i3);
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginEnd;
                    i1 = i10 - i1;
                    block = 71; continue;
                case 70:
                    i1 = i10;
                case 71:
                    if (i17 == 0) { block = 73; continue; }
                case 72:
                    i1 = api.java.lang.Math.min(i2, i1);
                    i10 = i1;
                case 73:
                    i3 = arg5;
                    block = 38; continue;
                case 74:
                    if (i17 == 0) { block = 77; continue; }
                case 75:
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginStart;
                    i1 = i2;
                case 76:
                    i2 = 0;
                    o2 = null;
                    block = 78; continue;
                case 77:
                    i1 = 0;
                    o1 = null;
                    block = 76; continue;
                case 78:
                    i3 = ((int[]) o11)[i2];
                    i1 = i1 - i3;
                    i3 = api.java.lang.Math.max(i2, i1);
                    i3 = arg5 + i3;
                    i1 = -i1;
                    i1 = api.java.lang.Math.max(i2, i1);
                    ((int[]) o11)[i2] = i1;
                    if (i13 == 0) { block = 80; continue; }
                case 79:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    o4 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i4 = ((api.android.view.View) o4).getMeasuredWidth();
                    i4 = i4 + i3;
                    o5 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    i5 = ((api.android.view.View) o5).getMeasuredHeight();
                    i5 = i5 + i8;
                    o6 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleTextView;
                    ((api.android.view.View) o6).layout(i3, i8, i4, i5);
                    i6 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginEnd;
                    i4 = i4 + i6;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i8 = i5 + i1;
                    block = 81; continue;
                case 80:
                    i4 = i3;
                case 81:
                    if (i14 == 0) { block = 83; continue; }
                case 82:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    i8 = i8 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i1 = ((api.android.view.View) o1).getMeasuredWidth();
                    i1 = i1 + i3;
                    o5 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    i5 = ((api.android.view.View) o5).getMeasuredHeight();
                    i5 = i5 + i8;
                    o6 = ((api.androidx.appcompat.widget.Toolbar) o0).mSubtitleTextView;
                    ((api.android.view.View) o6).layout(i3, i8, i1, i5);
                    i5 = ((api.androidx.appcompat.widget.Toolbar) o0).mTitleMarginEnd;
                    i1 = i1 + i5;
                    block = 84; continue;
                case 83:
                    i1 = i3;
                case 84:
                    if (i17 == 0) { block = 86; continue; }
                case 85:
                    i3 = api.java.lang.Math.max(i4, i1);
                case 86:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i4 = 3;
                    ((api.androidx.appcompat.widget.Toolbar) o0).addCustomViewsWithGravity(o1, i4);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i4 = i3;
                    i3 = i2;
                case 87:
                    if (i3 >= i1) { block = 89; continue; }
                case 88:
                    o5 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    o5 = ((api.java.util.ArrayList) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    i12 = arg3;
                    i4 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o5, i4, o11, i12);
                    i3 = i3 + 1;
                    block = 87; continue;
                case 89:
                    i12 = arg3;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i3 = 5;
                    ((api.androidx.appcompat.widget.Toolbar) o0).addCustomViewsWithGravity(o1, i3);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = i2;
                case 90:
                    if (i3 >= i1) { block = 92; continue; }
                case 91:
                    o5 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    o5 = ((api.java.util.ArrayList) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    i10 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildRight(o5, i10, o11, i12);
                    i3 = i3 + 1;
                    block = 90; continue;
                case 92:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i3 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) o0).addCustomViewsWithGravity(o1, i3);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o0).getViewListMeasuredWidth(o1, o11);
                    i3 = i16 - i18;
                    i3 = i3 - arg4;
                    i3 = i3 / 2;
                    i6 = i18 + i3;
                    i3 = i1 / 2;
                    i6 = i6 - i3;
                    i1 = i1 + i6;
                    if (i6 >= i4) { block = 94; continue; }
                case 93:
                    block = 97; continue;
                case 94:
                    if (i1 <= i10) { block = 96; continue; }
                case 95:
                    i1 = i1 - i10;
                    i4 = i6 - i1;
                    block = 97; continue;
                case 96:
                    i4 = i6;
                case 97:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    i1 = ((api.java.util.ArrayList) o1).size();
                case 98:
                    if (i2 >= i1) { block = 100; continue; }
                case 99:
                    o3 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = ((api.androidx.appcompat.widget.Toolbar) o0).layoutChildLeft(o3, i4, o11, i12);
                    i2 = i2 + 1;
                    block = 98; continue;
                case 100:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).mTempViews;
                    ((api.java.util.ArrayList) o1).clear();
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o12 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = ((api.androidx.appcompat.widget.Toolbar) o7).mTempMargins;
                    i9 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i10 = 0;
                    o10 = null;
                    i11 = i9 ^ 1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    i12 = 0;
                    o12 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.androidx.appcompat.widget.Toolbar) o7).mMaxButtonHeight;
                    o0 = self;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    ((api.androidx.appcompat.widget.Toolbar) o0).measureChildConstrained(o1, i2, i3, i4, i5, i6);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getHorizontalMargins(o1);
                    i0 = i0 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i1 = ((api.android.view.View) o1).getMeasuredHeight();
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o2);
                    i1 = i1 + i2;
                    i1 = api.java.lang.Math.max(i10, i1);
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mNavButtonView;
                    i2 = ((api.android.view.View) o2).getMeasuredState();
                    i2 = api.android.view.View.combineMeasuredStates(i10, i2);
                    i13 = i1;
                    i14 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i10;
                    i13 = i0;
                    i14 = i13;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.androidx.appcompat.widget.Toolbar) o7).mMaxButtonHeight;
                    o0 = self;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    ((api.androidx.appcompat.widget.Toolbar) o0).measureChildConstrained(o1, i2, i3, i4, i5, i6);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getHorizontalMargins(o1);
                    i0 = i0 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i1 = ((api.android.view.View) o1).getMeasuredHeight();
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o2);
                    i1 = i1 + i2;
                    i13 = api.java.lang.Math.max(i13, i1);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mCollapseButtonView;
                    i1 = ((api.android.view.View) o1).getMeasuredState();
                    i14 = api.android.view.View.combineMeasuredStates(i14, i1);
                case 5:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetStart();
                    i12 = api.java.lang.Math.max(i1, i0);
                    i1 = i1 - i0;
                    i0 = api.java.lang.Math.max(i10, i1);
                    ((int[]) o8)[i9] = i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.androidx.appcompat.widget.Toolbar) o7).mMaxButtonHeight;
                    o0 = self;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    ((api.androidx.appcompat.widget.Toolbar) o0).measureChildConstrained(o1, i2, i3, i4, i5, i6);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getHorizontalMargins(o1);
                    i0 = i0 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i1 = ((api.android.view.View) o1).getMeasuredHeight();
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o2);
                    i1 = i1 + i2;
                    i13 = api.java.lang.Math.max(i13, i1);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mMenuView;
                    i1 = ((api.android.view.View) o1).getMeasuredState();
                    i14 = api.android.view.View.combineMeasuredStates(i14, i1);
                    block = 8; continue;
                case 7:
                    i0 = i10;
                case 8:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).getCurrentContentInsetEnd();
                    i2 = api.java.lang.Math.max(i1, i0);
                    i12 = i12 + i2;
                    i1 = i1 - i0;
                    i0 = api.java.lang.Math.max(i10, i1);
                    ((int[]) o8)[i11] = i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mExpandedActionView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mExpandedActionView;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    o6 = o8;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o0).measureChildCollapseMargins(o1, i2, i3, i4, i5, o6);
                    i12 = i12 + i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mExpandedActionView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mExpandedActionView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o1);
                    i0 = i0 + i1;
                    i13 = api.java.lang.Math.max(i13, i0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mExpandedActionView;
                    i0 = ((api.android.view.View) o0).getMeasuredState();
                    i14 = api.android.view.View.combineMeasuredStates(i14, i0);
                case 10:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mLogoView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mLogoView;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    o6 = o8;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o0).measureChildCollapseMargins(o1, i2, i3, i4, i5, o6);
                    i12 = i12 + i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mLogoView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mLogoView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o1);
                    i0 = i0 + i1;
                    i13 = api.java.lang.Math.max(i13, i0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mLogoView;
                    i0 = ((api.android.view.View) o0).getMeasuredState();
                    i14 = api.android.view.View.combineMeasuredStates(i14, i0);
                case 12:
                    i9 = ((api.android.view.ViewGroup) self).getChildCount();
                    i11 = i10;
                case 13:
                    if (i11 >= i9) { block = 19; continue; }
                case 14:
                    o15 = ((api.android.view.ViewGroup) o7).getChildAt(i11);
                    o0 = ((api.android.view.View) o15).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i0 = ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).mViewType;
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o15);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = o15;
                    i2 = arg1;
                    i3 = i12;
                    i4 = arg2;
                    o6 = o8;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o0).measureChildCollapseMargins(o1, i2, i3, i4, i5, o6);
                    i12 = i12 + i0;
                    i0 = ((api.android.view.View) o15).getMeasuredHeight();
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o15);
                    i0 = i0 + i1;
                    i0 = api.java.lang.Math.max(i13, i0);
                    i1 = ((api.android.view.View) o15).getMeasuredState();
                    i1 = api.android.view.View.combineMeasuredStates(i14, i1);
                    i13 = i0;
                    i14 = i1;
                case 18:
                    i11 = i11 + 1;
                    block = 13; continue;
                case 19:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleMarginTop;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleMarginBottom;
                    i9 = i0 + i1;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleMarginStart;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleMarginEnd;
                    i11 = i0 + i1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i3 = i12 + i11;
                    o0 = self;
                    i2 = arg1;
                    i4 = arg2;
                    i5 = i9;
                    o6 = o8;
                    ((api.androidx.appcompat.widget.Toolbar) o0).measureChildCollapseMargins(o1, i2, i3, i4, i5, o6);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getHorizontalMargins(o1);
                    i0 = i0 + i1;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i1 = ((api.android.view.View) o1).getMeasuredHeight();
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i2 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o2);
                    i1 = i1 + i2;
                    o2 = ((api.androidx.appcompat.widget.Toolbar) o7).mTitleTextView;
                    i2 = ((api.android.view.View) o2).getMeasuredState();
                    i14 = api.android.view.View.combineMeasuredStates(i14, i2);
                    i15 = i1;
                    i6 = i14;
                    i14 = i0;
                    block = 22; continue;
                case 21:
                    i15 = i10;
                    i6 = i14;
                    i14 = i15;
                case 22:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mSubtitleTextView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o7).shouldLayout(o0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mSubtitleTextView;
                    i3 = i12 + i11;
                    i5 = i15 + i9;
                    o0 = self;
                    i2 = arg1;
                    i4 = arg2;
                    i9 = i6;
                    o6 = o8;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) o0).measureChildCollapseMargins(o1, i2, i3, i4, i5, o6);
                    i14 = api.java.lang.Math.max(i14, i0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mSubtitleTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o7).mSubtitleTextView;
                    i1 = ((api.androidx.appcompat.widget.Toolbar) o7).getVerticalMargins(o1);
                    i0 = i0 + i1;
                    i15 = i15 + i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o7).mSubtitleTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredState();
                    i6 = api.android.view.View.combineMeasuredStates(i9, i0);
                    block = 25; continue;
                case 24:
                    i9 = i6;
                case 25:
                    i12 = i12 + i14;
                    i0 = api.java.lang.Math.max(i13, i15);
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 + i2;
                    i12 = i12 + i1;
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                    i1 = ((api.android.view.View) self).getSuggestedMinimumWidth();
                    i1 = api.java.lang.Math.max(i12, i1);
                    i2 = -16777216;
                    i2 = i2 & i6;
                    i3 = arg1;
                    i1 = api.android.view.View.resolveSizeAndState(i1, i3, i2);
                    i2 = ((api.android.view.View) self).getSuggestedMinimumHeight();
                    i0 = api.java.lang.Math.max(i0, i2);
                    i2 = i6 << 16;
                    i3 = arg2;
                    i0 = api.android.view.View.resolveSizeAndState(i0, i3, i2);
                    i2 = ((api.androidx.appcompat.widget.Toolbar) self).shouldCollapse();
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i10 = i0;
                case 28:
                    ((api.android.view.View) o7).setMeasuredDimension(i1, i10);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.Toolbar$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.Toolbar$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).peekMenu();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.androidx.appcompat.widget.Toolbar$SavedState) arg1).expandedMenuItemId;
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.android.view.Menu) o0).findItem(i1);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.MenuItem) o0).expandActionView();
                case 10:
                    iA1 = ((api.androidx.appcompat.widget.Toolbar$SavedState) arg1).isOverflowOpen;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.widget.Toolbar) self).postShowOverflowMenu();
                case 12:
                    return;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onRtlPropertiesChanged(arg1);
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureContentInsets();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
                    i1 = 1;
                    if (arg1 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).setDirection(i1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.Toolbar$SavedState.$allocate();
                    o1 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    ((api.androidx.appcompat.widget.Toolbar$SavedState) o0).$init(o1);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) o1).mCurrentExpandedItem;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o1).getItemId();
                    ((api.androidx.appcompat.widget.Toolbar$SavedState) o0).expandedMenuItemId = i1;
                case 3:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).isOverflowMenuShowing();
                    ((api.androidx.appcompat.widget.Toolbar$SavedState) o0).isOverflowOpen = i1;
                    return o0;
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
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingTouch = i1;
                case 2:
                    i2 = ((api.androidx.appcompat.widget.Toolbar) self).mEatingTouch;
                    i3 = 1;
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingTouch = i3;
                case 6:
                    if (i0 == i3) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    if (i0 != iA1) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.widget.Toolbar) self).mEatingTouch = i1;
                case 9:
                    return i3;
            }
        }
    }

    /** removeChildrenForExpandedActionView()V */
    public static void removeChildrenForExpandedActionView(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i2 = ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o2).mViewType;
                    i3 = 2;
                    if (i2 == i3) { block = 5; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o1 == o2) { block = 5; continue; }
                case 4:
                    ((api.android.view.ViewGroup) self).removeViewAt(i0);
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    ((api.java.util.ArrayList) o2).add(o1);
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** removeMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public static void removeMenuProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuHostHelper;
        ((api.androidx.core.view.MenuHostHelper) o0).removeMenuProvider(arg1);
        return;
    }

    /** setBackInvokedCallbackEnabled(Z)V */
    public static void setBackInvokedCallbackEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallbackEnabled;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallbackEnabled = arg1;
                    ((api.androidx.appcompat.widget.Toolbar) self).updateBackInvokedCallbackState();
                case 2:
                    return;
            }
        }
    }

    /** setCollapseContentDescription(I)V */
    public static void setCollapseContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o0).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).setCollapseContentDescription(oA1);
                    return;
            }
        }
    }

    /** setCollapseContentDescription(Ljava/lang/CharSequence;)V */
    public static void setCollapseContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureCollapseButtonView();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setCollapseIcon(I)V */
    public static void setCollapseIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setCollapseIcon(oA1);
        return;
    }

    /** setCollapseIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCollapseIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureCollapseButtonView();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                    block = 4; continue;
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseButtonView;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mCollapseIcon;
                    ((api.android.widget.ImageView) arg1).setImageDrawable(o0);
                case 4:
                    return;
            }
        }
    }

    /** setCollapsible(Z)V */
    public static void setCollapsible(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mCollapsible = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setContentInsetEndWithActions(I)V */
    public static void setContentInsetEndWithActions(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = -2147483648;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetEndWithActions;
                    if (arg1 == i0) { block = 5; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetEndWithActions = arg1;
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    return;
            }
        }
    }

    /** setContentInsetStartWithNavigation(I)V */
    public static void setContentInsetStartWithNavigation(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = -2147483648;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetStartWithNavigation;
                    if (arg1 == i0) { block = 5; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).mContentInsetStartWithNavigation = arg1;
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) self).getNavigationIcon();
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) self).requestLayout();
                case 5:
                    return;
            }
        }
    }

    /** setContentInsetsAbsolute(II)V */
    public static void setContentInsetsAbsolute(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureContentInsets();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
        ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).setAbsolute(arg1, arg2);
        return;
    }

    /** setContentInsetsRelative(II)V */
    public static void setContentInsetsRelative(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureContentInsets();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mContentInsets;
        ((api.androidx.appcompat.widget.RtlSpacingHelper) o0).setRelative(arg1, arg2);
        return;
    }

    /** setLogo(I)V */
    public static void setLogo(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setLogo(oA1);
        return;
    }

    /** setLogo(Landroid/graphics/drawable/Drawable;)V */
    public static void setLogo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureLogoView();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) self).addSystemView(o0, i1);
                    block = 6; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                case 8:
                    return;
            }
        }
    }

    /** setLogoDescription(I)V */
    public static void setLogoDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setLogoDescription(oA1);
        return;
    }

    /** setLogoDescription(Ljava/lang/CharSequence;)V */
    public static void setLogoDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureLogoView();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mLogoView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setMenu(Landroidx/appcompat/view/menu/MenuBuilder;Landroidx/appcompat/widget/ActionMenuPresenter;)V */
    public static void setMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureMenuView();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    o0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).peekMenu();
                    if (o0 != arg1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mOuterActionMenuPresenter;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).removeMenuPresenter(o1);
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).removeMenuPresenter(o1);
                case 7:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.$allocate();
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) o0).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter = o0;
                case 9:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg2).setExpandedActionViewsExclusive(i0);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).addMenuPresenter(arg2, o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).addMenuPresenter(o0, o1);
                    block = 12; continue;
                case 11:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg2).initForMenu(arg1, o1);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext;
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) arg1).initForMenu(o2, o1);
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) arg2).updateMenuView(i0);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mExpandedMenuPresenter;
                    ((api.androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter) arg1).updateMenuView(i0);
                case 12:
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupTheme;
                    ((api.androidx.appcompat.widget.ActionMenuView) arg1).setPopupTheme(i0);
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    ((api.androidx.appcompat.widget.ActionMenuView) arg1).setPresenter(arg2);
                    ((api.androidx.appcompat.widget.Toolbar) self).mOuterActionMenuPresenter = arg2;
                    ((api.androidx.appcompat.widget.Toolbar) self).updateBackInvokedCallbackState();
                    return;
            }
        }
    }

    /** setMenuCallbacks(Landroidx/appcompat/view/menu/MenuPresenter$Callback;Landroidx/appcompat/view/menu/MenuBuilder$Callback;)V */
    public static void setMenuCallbacks(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).mActionMenuPresenterCallback = arg1;
                    ((api.androidx.appcompat.widget.Toolbar) self).mMenuBuilderCallback = arg2;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionMenuView) o0).setMenuCallbacks(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setNavigationContentDescription(I)V */
    public static void setNavigationContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o0).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.Toolbar) self).setNavigationContentDescription(oA1);
                    return;
            }
        }
    }

    /** setNavigationContentDescription(Ljava/lang/CharSequence;)V */
    public static void setNavigationContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureNavButtonView();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** setNavigationIcon(I)V */
    public static void setNavigationIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setNavigationIcon(oA1);
        return;
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNavigationIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).ensureNavButtonView();
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) self).addSystemView(o0, i1);
                    block = 6; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                case 8:
                    return;
            }
        }
    }

    /** setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setNavigationOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureNavButtonView();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mNavButtonView;
        ((api.android.view.View) o0).setOnClickListener(arg1);
        return;
    }

    /** setOnMenuItemClickListener(Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;)V */
    public static void setOnMenuItemClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mOnMenuItemClickListener = arg1;
        return;
    }

    /** setOverflowIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setOverflowIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.Toolbar) self).ensureMenu();
        o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
        ((api.androidx.appcompat.widget.ActionMenuView) o0).setOverflowIcon(arg1);
        return;
    }

    /** setPopupTheme(I)V */
    public static void setPopupTheme(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).mPopupTheme;
                    if (i0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) self).mPopupTheme = arg1;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext = oA1;
                    block = 4; continue;
                case 3:
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.android.view.ContextThemeWrapper) o0).$init(o1, arg1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mPopupContext = o0;
                case 4:
                    return;
            }
        }
    }

    /** setSubtitle(I)V */
    public static void setSubtitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setSubtitle(oA1);
        return;
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextView) o1).$init(o0);
                    ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView = o1;
                    ((api.android.widget.TextView) o1).setSingleLine();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    o2 = api.android.text.TextUtils$TruncateAt.END;
                    ((api.android.widget.TextView) o1).setEllipsize(o2);
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextAppearance;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    ((api.android.widget.TextView) o2).setTextAppearance(o0, i1);
                case 4:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextColor;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    ((api.android.widget.TextView) o1).setTextColor(o0);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) self).addSystemView(o0, i1);
                    block = 11; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 11:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 13:
                    ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleText = arg1;
                    return;
            }
        }
    }

    /** setSubtitleTextAppearance(Landroid/content/Context;I)V */
    public static void setSubtitleTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextAppearance = arg2;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setSubtitleTextColor(I)V */
    public static void setSubtitleTextColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setSubtitleTextColor(oA1);
        return;
    }

    /** setSubtitleTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setSubtitleTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextColor = arg1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mSubtitleTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setTitle(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextView) o1).$init(o0);
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView = o1;
                    ((api.android.widget.TextView) o1).setSingleLine();
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    o2 = api.android.text.TextUtils$TruncateAt.END;
                    ((api.android.widget.TextView) o1).setEllipsize(o2);
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextAppearance;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    ((api.android.widget.TextView) o2).setTextAppearance(o0, i1);
                case 4:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextColor;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    ((api.android.widget.TextView) o1).setTextColor(o0);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) self).addSystemView(o0, i1);
                    block = 11; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.androidx.appcompat.widget.Toolbar) self).isChildOrHidden(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mHiddenViews;
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 11:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 13:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleText = arg1;
                    return;
            }
        }
    }

    /** setTitleMargin(IIII)V */
    public static void setTitleMargin(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginStart = arg1;
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginTop = arg2;
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginEnd = arg3;
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginBottom = arg4;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTitleMarginBottom(I)V */
    public static void setTitleMarginBottom(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginBottom = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTitleMarginEnd(I)V */
    public static void setTitleMarginEnd(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginEnd = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTitleMarginStart(I)V */
    public static void setTitleMarginStart(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginStart = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTitleMarginTop(I)V */
    public static void setTitleMarginTop(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.Toolbar) self).mTitleMarginTop = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTitleTextAppearance(Landroid/content/Context;I)V */
    public static void setTitleTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextAppearance = arg2;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setTitleTextColor(I)V */
    public static void setTitleTextColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.androidx.appcompat.widget.Toolbar) self).setTitleTextColor(oA1);
        return;
    }

    /** setTitleTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTitleTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextColor = arg1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mTitleTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 2:
                    return;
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
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mMenuView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActionMenuView) o0).showOverflowMenu();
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

    /** updateBackInvokedCallbackState()V */
    public static void updateBackInvokedCallbackState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 15; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.Toolbar$Api33Impl.findOnBackInvokedDispatcher(self);
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).hasExpandedActionView();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).isAttachedToWindow();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallbackEnabled;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedDispatcher;
                    if (o2 != null) { block = 12; continue; }
                case 9:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallback;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.appcompat.widget.v.$allocate();
                    ((api.androidx.appcompat.widget.v) o1).$init(self);
                    o1 = api.androidx.appcompat.widget.Toolbar$Api33Impl.newOnBackInvokedCallback(o1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallback = o1;
                case 11:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallback;
                    api.androidx.appcompat.widget.Toolbar$Api33Impl.tryRegisterOnBackInvokedCallback(o0, o1);
                    ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedDispatcher = o0;
                    block = 15; continue;
                case 12:
                    if (i1 != 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedDispatcher;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedCallback;
                    api.androidx.appcompat.widget.Toolbar$Api33Impl.tryUnregisterOnBackInvokedCallback(o0, o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.Toolbar) self).mBackInvokedDispatcher = o0;
                case 15:
                    return;
            }
        }
    }
}
