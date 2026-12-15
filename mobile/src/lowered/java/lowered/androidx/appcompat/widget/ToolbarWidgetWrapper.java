package lowered.androidx.appcompat.widget;

/** ToolbarWidgetWrapper.java (androidx.appcompat.widget.ToolbarWidgetWrapper) */
public final class ToolbarWidgetWrapper {
    public static final int AFFECTS_LOGO_MASK = 3;
    public static final long DEFAULT_FADE_DURATION_MS = 200L;
    public static final String TAG = "ToolbarWidgetWrapper";
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object mActionMenuPresenter;
    /** Landroid/view/View; */
    public Object mCustomView;
    public int mDefaultNavigationContentDescription;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDefaultNavigationIcon;
    public int mDisplayOpts;
    /** Ljava/lang/CharSequence; */
    public Object mHomeDescription;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mLogo;
    public boolean mMenuPrepared;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mNavIcon;
    public int mNavigationMode;
    /** Landroid/widget/Spinner; */
    public Object mSpinner;
    /** Ljava/lang/CharSequence; */
    public Object mSubtitle;
    /** Landroid/view/View; */
    public Object mTabView;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    public boolean mTitleSet;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object mToolbar;
    /** Landroid/view/Window$Callback; */
    public Object mWindowCallback;

    /** <init>(Landroidx/appcompat/widget/Toolbar;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.appcompat.R$string.abc_action_bar_up_description;
        i1 = api.androidx.appcompat.R$drawable.abc_ic_ab_back_material;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).$init(arg1, arg2, i0, i1);
        return;
    }

    /** <init>(Landroidx/appcompat/widget/Toolbar;ZII)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    arg4 = 0;
                    oA4 = null;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavigationMode = arg4;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationContentDescription = arg4;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar = arg1;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getTitle();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitle = o0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getSubtitle();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSubtitle = o0;
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitle;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = arg4;
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitleSet = i0;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getNavigationIcon();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavIcon = o0;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o0 = api.androidx.appcompat.R$styleable.ActionBar;
                    i1 = api.androidx.appcompat.R$attr.actionBarStyle;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, o2, o0, i1, arg4);
                    i0 = api.androidx.appcompat.R$styleable.ActionBar_homeAsUpIndicator;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i0);
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon = o0;
                    if (arg2 == 0) { block = 28; continue; }
                case 4:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_title;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(arg2);
                    i0 = api.android.text.TextUtils.isEmpty(oA2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setTitle(oA2);
                case 6:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_subtitle;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(arg2);
                    i0 = api.android.text.TextUtils.isEmpty(oA2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setSubtitle(oA2);
                case 8:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_logo;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(arg2);
                    if (oA2 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setLogo(oA2);
                case 10:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_icon;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(arg2);
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setIcon(oA2);
                case 12:
                    oA2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavIcon;
                    if (oA2 != null) { block = 15; continue; }
                case 13:
                    oA2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon;
                    if (oA2 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setNavigationIcon(oA2);
                case 15:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_displayOptions;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(arg2, arg4);
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setDisplayOptions(arg2);
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_customNavigationLayout;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(arg2, arg4);
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = ((api.android.view.View) o0).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    oA2 = ((api.android.view.LayoutInflater) o0).inflate(arg2, o1, arg4);
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setCustomView(oA2);
                    arg2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    arg2 = arg2 | 16;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setDisplayOptions(arg2);
                case 17:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_height;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getLayoutDimension(arg2, arg4);
                    if (arg2 <= 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = arg2;
                    oA2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.View) oA2).setLayoutParams(o0);
                case 19:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_contentInsetStart;
                    i0 = -1;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelOffset(arg2, i0);
                    i1 = api.androidx.appcompat.R$styleable.ActionBar_contentInsetEnd;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelOffset(i1, i0);
                    if (arg2 >= 0) { block = 21; continue; }
                case 20:
                    if (i0 < 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    arg2 = api.java.lang.Math.max(arg2, arg4);
                    i0 = api.java.lang.Math.max(i0, arg4);
                    ((api.androidx.appcompat.widget.Toolbar) o1).setContentInsetsRelative(arg2, i0);
                case 22:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_titleTextStyle;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(arg2, arg4);
                    if (arg2 == 0) { block = 24; continue; }
                case 23:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.android.view.View) o0).getContext();
                    ((api.androidx.appcompat.widget.Toolbar) o0).setTitleTextAppearance(o1, arg2);
                case 24:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_subtitleTextStyle;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(arg2, arg4);
                    if (arg2 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.android.view.View) o0).getContext();
                    ((api.androidx.appcompat.widget.Toolbar) o0).setSubtitleTextAppearance(o1, arg2);
                case 26:
                    arg2 = api.androidx.appcompat.R$styleable.ActionBar_popupTheme;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(arg2, arg4);
                    if (arg2 == 0) { block = 29; continue; }
                case 27:
                    oA4 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.androidx.appcompat.widget.Toolbar) oA4).setPopupTheme(arg2);
                    block = 29; continue;
                case 28:
                    arg2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).detectDisplayOptions();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts = arg2;
                case 29:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setDefaultNavigationContentDescription(arg3);
                    arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).getNavigationContentDescription();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mHomeDescription = arg1;
                    arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    oA2 = api.androidx.appcompat.widget.ToolbarWidgetWrapper$1.$allocate();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$1) oA2).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) arg1).setNavigationOnClickListener(oA2);
                    return;
            }
        }
    }

    /** detectDisplayOptions()I */
    public static int detectDisplayOptions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getNavigationIcon();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getNavigationIcon();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon = o0;
                    i0 = 15;
                    block = 3; continue;
                case 2:
                    i0 = 11;
                case 3:
                    return i0;
            }
        }
    }

    /** ensureSpinner()V */
    public static void ensureSpinner(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatSpinner.$allocate();
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).getContext();
                    i2 = 0;
                    o2 = null;
                    i3 = api.androidx.appcompat.R$attr.actionDropDownStyle;
                    ((api.androidx.appcompat.widget.AppCompatSpinner) o0).$init(o1, o2, i3);
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner = o0;
                    o0 = api.androidx.appcompat.widget.Toolbar$LayoutParams.$allocate();
                    i1 = 0x800013;
                    i2 = -2;
                    ((api.androidx.appcompat.widget.Toolbar$LayoutParams) o0).$init(i2, i2, i1);
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    ((api.android.view.View) o1).setLayoutParams(o0);
                case 2:
                    return;
            }
        }
    }

    /** setTitleInt(Ljava/lang/CharSequence;)V */
    public static void setTitleInt(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitle = arg1;
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.androidx.appcompat.widget.Toolbar) o0).setTitle(arg1);
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitleSet;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = ((api.android.view.View) o0).getRootView();
                    api.androidx.core.view.ViewCompat.setAccessibilityPaneTitle(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** updateHomeAccessibility()V */
    public static void updateHomeAccessibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mHomeDescription;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    i1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationContentDescription;
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationContentDescription(i1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mHomeDescription;
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationContentDescription(o1);
                case 4:
                    return;
            }
        }
    }

    /** updateNavigationIcon()V */
    public static void updateNavigationIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavIcon;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon;
                case 4:
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationIcon(o1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationIcon(o1);
                case 6:
                    return;
            }
        }
    }

    /** updateToolbarLogo()V */
    public static void updateToolbarLogo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mLogo;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mIcon;
                    block = 7; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mIcon;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setLogo(o0);
                    return;
            }
        }
    }

    /** animateToVisibility(I)V */
    public static void animateToVisibility(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 200L;
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setupAnimatorToVisibility(arg1, l0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).start();
                case 2:
                    return;
            }
        }
    }

    /** canShowOverflowMenu()Z */
    public static int canShowOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).canShowOverflowMenu();
        return i0;
    }

    /** collapseActionView()V */
    public static void collapseActionView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.androidx.appcompat.widget.Toolbar) o0).collapseActionView();
        return;
    }

    /** dismissPopupMenus()V */
    public static void dismissPopupMenus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.androidx.appcompat.widget.Toolbar) o0).dismissPopupMenus();
        return;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        o0 = ((api.android.view.View) o0).getContext();
        return o0;
    }

    /** getCustomView()Landroid/view/View; */
    public static Object getCustomView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mCustomView;
        return o0;
    }

    /** getDisplayOptions()I */
    public static int getDisplayOptions(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
        return i0;
    }

    /** getDropdownItemCount()I */
    public static int getDropdownItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.AdapterView) o0).getCount();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getDropdownSelectedPosition()I */
    public static int getDropdownSelectedPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.android.view.View) o0).getHeight();
        return i0;
    }

    /** getMenu()Landroid/view/Menu; */
    public static Object getMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getMenu();
        return o0;
    }

    /** getNavigationMode()I */
    public static int getNavigationMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavigationMode;
        return i0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getSubtitle();
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getTitle();
        return o0;
    }

    /** getViewGroup()Landroid/view/ViewGroup; */
    public static Object getViewGroup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        return o0;
    }

    /** getVisibility()I */
    public static int getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.android.view.View) o0).getVisibility();
        return i0;
    }

    /** hasEmbeddedTabs()Z */
    public static int hasEmbeddedTabs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasExpandedActionView()Z */
    public static int hasExpandedActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).hasExpandedActionView();
        return i0;
    }

    /** hasIcon()Z */
    public static int hasIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasLogo()Z */
    public static int hasLogo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mLogo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hideOverflowMenu()Z */
    public static int hideOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).hideOverflowMenu();
        return i0;
    }

    /** initIndeterminateProgress()V */
    public static void initIndeterminateProgress(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ToolbarWidgetWrapper";
        o1 = "Progress display unsupported";
        api.android.util.Log.i(o0, o1);
        return;
    }

    /** initProgress()V */
    public static void initProgress(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ToolbarWidgetWrapper";
        o1 = "Progress display unsupported";
        api.android.util.Log.i(o0, o1);
        return;
    }

    /** isOverflowMenuShowPending()Z */
    public static int isOverflowMenuShowPending(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).isOverflowMenuShowPending();
        return i0;
    }

    /** isOverflowMenuShowing()Z */
    public static int isOverflowMenuShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).isOverflowMenuShowing();
        return i0;
    }

    /** isTitleTruncated()Z */
    public static int isTitleTruncated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).isTitleTruncated();
        return i0;
    }

    /** restoreHierarchyState(Landroid/util/SparseArray;)V */
    public static void restoreHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.android.view.View) o0).restoreHierarchyState(arg1);
        return;
    }

    /** saveHierarchyState(Landroid/util/SparseArray;)V */
    public static void saveHierarchyState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.android.view.View) o0).saveHierarchyState(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.android.view.View) o0).setBackground(arg1);
        return;
    }

    /** setCollapsible(Z)V */
    public static void setCollapsible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.androidx.appcompat.widget.Toolbar) o0).setCollapsible(arg1);
        return;
    }

    /** setCustomView(Landroid/view/View;)V */
    public static void setCustomView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mCustomView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i1 = i1 & 16;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.ViewGroup) o1).removeView(o0);
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mCustomView = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.ViewGroup) o0).addView(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setDefaultNavigationContentDescription(I)V */
    public static void setDefaultNavigationContentDescription(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationContentDescription;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationContentDescription = arg1;
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    oA1 = ((api.androidx.appcompat.widget.Toolbar) oA1).getNavigationContentDescription();
                    arg1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationContentDescription;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setNavigationContentDescription(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setDefaultNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setDefaultNavigationIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDefaultNavigationIcon = arg1;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateNavigationIcon();
                case 2:
                    return;
            }
        }
    }

    /** setDisplayOptions(I)V */
    public static void setDisplayOptions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 ^ arg1;
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts = arg1;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = arg1 & 4;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateHomeAccessibility();
                case 4:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateNavigationIcon();
                case 5:
                    i1 = i0 & 3;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateToolbarLogo();
                case 7:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    i1 = arg1 & 8;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitle;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setTitle(o2);
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSubtitle;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setSubtitle(o2);
                    block = 11; continue;
                case 10:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setTitle(o2);
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setSubtitle(o2);
                case 11:
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mCustomView;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    arg1 = arg1 & 16;
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.ViewGroup) oA1).addView(o0);
                    block = 16; continue;
                case 15:
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.ViewGroup) oA1).removeView(o0);
                case 16:
                    return;
            }
        }
    }

    /** setDropdownParams(Landroid/widget/SpinnerAdapter;Landroid/widget/AdapterView$OnItemSelectedListener;)V */
    public static void setDropdownParams(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).ensureSpinner();
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
        ((api.android.widget.Spinner) o0).setAdapter(arg1);
        arg1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
        ((api.android.widget.AdapterView) arg1).setOnItemSelectedListener(arg2);
        return;
    }

    /** setDropdownSelectedPosition(I)V */
    public static void setDropdownSelectedPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.AdapterView) o0).setSelection(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Can\'t set dropdown selected position without an adapter";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setEmbeddedTabView(Landroidx/appcompat/widget/ScrollingTabContainerView;)V */
    public static void setEmbeddedTabView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getParent();
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    ((api.android.view.ViewGroup) o1).removeView(o0);
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavigationMode;
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.ViewGroup) o0).addView(arg1, i1);
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i1 = -2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).width = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).height = i1;
                    i1 = 0x800053;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) o0).gravity = i1;
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) arg1).setAllowCollapse(i0);
                case 6:
                    return;
            }
        }
    }

    /** setHomeButtonEnabled(Z)V */
    public static void setHomeButtonEnabled(Object self, int arg1) throws Throwable {
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setIcon(oA1);
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mIcon = arg1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateToolbarLogo();
        return;
    }

    /** setLogo(I)V */
    public static void setLogo(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setLogo(oA1);
                    return;
            }
        }
    }

    /** setLogo(Landroid/graphics/drawable/Drawable;)V */
    public static void setLogo$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mLogo = arg1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateToolbarLogo();
        return;
    }

    /** setMenu(Landroid/view/Menu;Landroidx/appcompat/view/menu/MenuPresenter$Callback;)V */
    public static void setMenu(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mActionMenuPresenter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter.$allocate();
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.android.view.View) o1).getContext();
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).$init(o1);
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mActionMenuPresenter = o0;
                    i1 = api.androidx.appcompat.R$id.action_menu_presenter;
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) o0).setId(i1);
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mActionMenuPresenter;
                    ((api.androidx.appcompat.view.menu.BaseMenuPresenter) o0).setCallback(arg2);
                    arg2 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuBuilder.class);
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mActionMenuPresenter;
                    ((api.androidx.appcompat.widget.Toolbar) arg2).setMenu(arg1, o0);
                    return;
            }
        }
    }

    /** setMenuCallbacks(Landroidx/appcompat/view/menu/MenuPresenter$Callback;Landroidx/appcompat/view/menu/MenuBuilder$Callback;)V */
    public static void setMenuCallbacks(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.androidx.appcompat.widget.Toolbar) o0).setMenuCallbacks(arg1, arg2);
        return;
    }

    /** setMenuPrepared()V */
    public static void setMenuPrepared(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mMenuPrepared = i0;
        return;
    }

    /** setNavigationContentDescription(I)V */
    public static void setNavigationContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).getContext();
                    oA1 = ((api.android.content.Context) o0).getString(arg1);
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setNavigationContentDescription(oA1);
                    return;
            }
        }
    }

    /** setNavigationContentDescription(Ljava/lang/CharSequence;)V */
    public static void setNavigationContentDescription$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mHomeDescription = arg1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateHomeAccessibility();
        return;
    }

    /** setNavigationIcon(I)V */
    public static void setNavigationIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setNavigationIcon(oA1);
                    return;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNavigationIcon$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavIcon = arg1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).updateNavigationIcon();
        return;
    }

    /** setNavigationMode(I)V */
    public static void setNavigationMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavigationMode;
                    if (arg1 == i0) { block = 17; continue; }
                case 1:
                    i1 = 2;
                    i2 = 1;
                    if (i0 == i2) { block = 7; continue; }
                case 2:
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    o0 = ((api.android.view.View) o0).getParent();
                    o3 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    if (o0 != o3) { block = 10; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    ((api.android.view.ViewGroup) o3).removeView(o0);
                    block = 10; continue;
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.android.view.View) o0).getParent();
                    o3 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    if (o0 != o3) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    ((api.android.view.ViewGroup) o3).removeView(o0);
                case 10:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mNavigationMode = arg1;
                    if (arg1 == 0) { block = 17; continue; }
                case 11:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == i2) { block = 16; continue; }
                case 12:
                    if (arg1 != i1) { block = 15; continue; }
                case 13:
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    if (oA1 == null) { block = 17; continue; }
                case 14:
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.android.view.ViewGroup) o1).addView(oA1, i0);
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTabView;
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.Toolbar$LayoutParams.class);
                    i0 = -2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).width = i0;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).height = i0;
                    i0 = 0x800053;
                    ((api.androidx.appcompat.app.ActionBar$LayoutParams) oA1).gravity = i0;
                    block = 17; continue;
                case 15:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid navigation mode ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 16:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).ensureSpinner();
                    oA1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o1 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSpinner;
                    ((api.android.view.ViewGroup) oA1).addView(o1, i0);
                case 17:
                    return;
            }
        }
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mSubtitle = arg1;
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mDisplayOpts;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    ((api.androidx.appcompat.widget.Toolbar) o0).setSubtitle(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitleSet = i0;
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setTitleInt(arg1);
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        ((api.android.view.View) o0).setVisibility(arg1);
        return;
    }

    /** setWindowCallback(Landroid/view/Window$Callback;)V */
    public static void setWindowCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mWindowCallback = arg1;
        return;
    }

    /** setWindowTitle(Ljava/lang/CharSequence;)V */
    public static void setWindowTitle(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mTitleSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).setTitleInt(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setupAnimatorToVisibility(IJ)Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public static Object setupAnimatorToVisibility(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
                    o0 = api.androidx.core.view.ViewCompat.animate(o0);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).alpha(Float.intBitsToFloat(i1));
                    oA2 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).setDuration(arg2);
                    oA3 = api.androidx.appcompat.widget.ToolbarWidgetWrapper$2.$allocate();
                    ((api.androidx.appcompat.widget.ToolbarWidgetWrapper$2) oA3).$init(self, arg1);
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA2).setListener(oA3);
                    return oA1;
            }
        }
    }

    /** showOverflowMenu()Z */
    public static int showOverflowMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ToolbarWidgetWrapper) self).mToolbar;
        i0 = ((api.androidx.appcompat.widget.Toolbar) o0).showOverflowMenu();
        return i0;
    }
}
