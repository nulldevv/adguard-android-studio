package lowered.com.google.android.material.search;

/** SearchView.java (com.google.android.material.search.SearchView) */
public final class SearchView {
    public static final int DEF_STYLE_RES = 0;
    public static final long TALKBACK_FOCUS_CHANGE_DELAY_MS = 100L;
    public boolean animatedMenuItems;
    public boolean animatedNavigationIcon;
    public boolean autoShowKeyboard;
    /** Landroid/view/View; */
    public Object backgroundView;
    /** Ljava/util/Map; */
    public Object childImportantForAccessibilityMap;
    /** Landroid/widget/ImageButton; */
    public Object clearButton;
    /** Lcom/google/android/material/internal/TouchObserverFrameLayout; */
    public Object contentContainer;
    /** Lcom/google/android/material/search/SearchView$TransitionState; */
    public Object currentTransitionState;
    /** Landroid/view/View; */
    public Object divider;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object dummyToolbar;
    /** Landroid/widget/EditText; */
    public Object editText;
    /** Lcom/google/android/material/elevation/ElevationOverlayProvider; */
    public Object elevationOverlayProvider;
    /** Landroid/widget/FrameLayout; */
    public Object headerContainer;
    public boolean layoutInflated;
    /** Lcom/google/android/material/internal/ClippableRoundedCornerLayout; */
    public Object rootView;
    /** Landroid/view/View; */
    public Object scrim;
    /** Lcom/google/android/material/search/SearchBar; */
    public Object searchBar;
    /** Landroid/widget/TextView; */
    public Object searchPrefix;
    /** Lcom/google/android/material/search/SearchViewAnimationHelper; */
    public Object searchViewAnimationHelper;
    public int softInputMode;
    /** Landroid/view/View; */
    public Object statusBarSpacer;
    public boolean statusBarSpacerEnabledOverride;
    /** Lcom/google/android/material/appbar/MaterialToolbar; */
    public Object toolbar;
    /** Landroid/widget/FrameLayout; */
    public Object toolbarContainer;
    /** Ljava/util/Set; */
    public Object transitionListeners;
    public boolean useWindowInsetsController;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Material3_SearchView;
        api.com.google.android.material.search.SearchView.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.search.SearchView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialSearchViewStyle;
        ((api.com.google.android.material.search.SearchView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        i4 = api.com.google.android.material.search.SearchView.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.com.google.android.material.search.SearchView) self).transitionListeners = arg1;
        iA1 = 16;
        ((api.com.google.android.material.search.SearchView) self).softInputMode = iA1;
        arg1 = api.com.google.android.material.search.SearchView$TransitionState.HIDDEN;
        ((api.com.google.android.material.search.SearchView) self).currentTransitionState = arg1;
        arg1 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.R$styleable.SearchView;
        i6 = 0;
        o6 = null;
        o5 = new int[i6];
        o0 = arg1;
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.SearchView_headerLayout;
        i0 = -1;
        arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i0);
        i1 = api.com.google.android.material.R$styleable.SearchView_android_textAppearance;
        i0 = ((api.android.content.res.TypedArray) arg2).getResourceId(i1, i0);
        i1 = api.com.google.android.material.R$styleable.SearchView_android_text;
        o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
        i2 = api.com.google.android.material.R$styleable.SearchView_android_hint;
        o2 = ((api.android.content.res.TypedArray) arg2).getString(i2);
        i3 = api.com.google.android.material.R$styleable.SearchView_searchPrefixText;
        o3 = ((api.android.content.res.TypedArray) arg2).getString(i3);
        i4 = api.com.google.android.material.R$styleable.SearchView_useDrawerArrowDrawable;
        i4 = ((api.android.content.res.TypedArray) arg2).getBoolean(i4, i6);
        i5 = api.com.google.android.material.R$styleable.SearchView_animateNavigationIcon;
        i7 = 1;
        i5 = ((api.android.content.res.TypedArray) arg2).getBoolean(i5, i7);
        ((api.com.google.android.material.search.SearchView) self).animatedNavigationIcon = i5;
        i5 = api.com.google.android.material.R$styleable.SearchView_animateMenuItems;
        i5 = ((api.android.content.res.TypedArray) arg2).getBoolean(i5, i7);
        ((api.com.google.android.material.search.SearchView) self).animatedMenuItems = i5;
        i5 = api.com.google.android.material.R$styleable.SearchView_hideNavigationIcon;
        i5 = ((api.android.content.res.TypedArray) arg2).getBoolean(i5, i6);
        i6 = api.com.google.android.material.R$styleable.SearchView_autoShowKeyboard;
        i6 = ((api.android.content.res.TypedArray) arg2).getBoolean(i6, i7);
        ((api.com.google.android.material.search.SearchView) self).autoShowKeyboard = i6;
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg2 = api.android.view.LayoutInflater.from(arg1);
        i6 = api.com.google.android.material.R$layout.mtrl_search_view;
        ((api.android.view.LayoutInflater) arg2).inflate(i6, self);
        ((api.com.google.android.material.search.SearchView) self).layoutInflated = i7;
        iA2 = api.com.google.android.material.R$id.search_view_scrim;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        ((api.com.google.android.material.search.SearchView) self).scrim = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_root;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.internal.ClippableRoundedCornerLayout.class);
        ((api.com.google.android.material.search.SearchView) self).rootView = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_background;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        ((api.com.google.android.material.search.SearchView) self).backgroundView = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_status_bar_spacer;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        ((api.com.google.android.material.search.SearchView) self).statusBarSpacer = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_header_container;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.FrameLayout.class);
        ((api.com.google.android.material.search.SearchView) self).headerContainer = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_toolbar_container;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.FrameLayout.class);
        ((api.com.google.android.material.search.SearchView) self).toolbarContainer = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_toolbar;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.appbar.MaterialToolbar.class);
        ((api.com.google.android.material.search.SearchView) self).toolbar = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_dummy_toolbar;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.widget.Toolbar.class);
        ((api.com.google.android.material.search.SearchView) self).dummyToolbar = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_search_prefix;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
        ((api.com.google.android.material.search.SearchView) self).searchPrefix = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_edit_text;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.EditText.class);
        ((api.com.google.android.material.search.SearchView) self).editText = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_clear_button;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageButton.class);
        ((api.com.google.android.material.search.SearchView) self).clearButton = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_divider;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        ((api.com.google.android.material.search.SearchView) self).divider = arg2;
        iA2 = api.com.google.android.material.R$id.search_view_content_container;
        arg2 = ((api.android.view.View) self).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.internal.TouchObserverFrameLayout.class);
        ((api.com.google.android.material.search.SearchView) self).contentContainer = arg2;
        arg2 = api.com.google.android.material.search.SearchViewAnimationHelper.$allocate();
        ((api.com.google.android.material.search.SearchViewAnimationHelper) arg2).$init(self);
        ((api.com.google.android.material.search.SearchView) self).searchViewAnimationHelper = arg2;
        arg2 = api.com.google.android.material.elevation.ElevationOverlayProvider.$allocate();
        ((api.com.google.android.material.elevation.ElevationOverlayProvider) arg2).$init(arg1);
        ((api.com.google.android.material.search.SearchView) self).elevationOverlayProvider = arg2;
        ((api.com.google.android.material.search.SearchView) self).setUpRootView();
        ((api.com.google.android.material.search.SearchView) self).setUpBackgroundViewElevationOverlay();
        ((api.com.google.android.material.search.SearchView) self).setUpHeaderLayout(arg3);
        ((api.com.google.android.material.search.SearchView) self).setSearchPrefixText(o3);
        ((api.com.google.android.material.search.SearchView) self).setUpEditText(i0, o1, o2);
        ((api.com.google.android.material.search.SearchView) self).setUpBackButton(i4, i5);
        ((api.com.google.android.material.search.SearchView) self).setUpClearButton();
        ((api.com.google.android.material.search.SearchView) self).setUpContentOnTouchListener();
        ((api.com.google.android.material.search.SearchView) self).setUpInsetListeners();
        return;
    }

    /** a(Lcom/google/android/material/search/SearchView;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchView) arg1).lambda$setupWithSearchBar$7(arg2);
        return;
    }

    /** b(Landroid/view/ViewGroup$MarginLayoutParams;IILandroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object b(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.com.google.android.material.search.SearchView.lambda$setUpDividerInsetListener$6(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** c(Lcom/google/android/material/search/SearchView;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.search.SearchView) arg1).lambda$setUpContentOnTouchListener$3(arg2, arg3);
        return iA0;
    }

    /** d(Lcom/google/android/material/search/SearchView;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) arg1).lambda$clearFocusAndHideKeyboard$9();
        return;
    }

    /** e(Lcom/google/android/material/search/SearchView;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) arg1).lambda$requestFocusAndShowKeyboard$8();
        return;
    }

    /** f(Lcom/google/android/material/search/SearchView;Landroid/view/View;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchView) arg1).lambda$setUpClearButton$2(arg2);
        return;
    }

    /** g(Lcom/google/android/material/search/SearchView;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Lcom/google/android/material/internal/ViewUtils$RelativePadding;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchView) arg1).lambda$setUpToolbarInsetListener$4(arg2, arg3, arg4);
        return arg1;
    }

    /** getActivityWindow()Landroid/view/Window; */
    public static Object getActivityWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.com.google.android.material.internal.ContextUtils.getActivity(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.app.Activity) o0).getWindow();
                case 3:
                    return o0;
            }
        }
    }

    /** getOverlayElevation()F */
    public static float getOverlayElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.search.SearchBar) o0).getCompatElevation());
                    return Float.intBitsToFloat(i0);
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$dimen.m3_searchview_elevation;
                    i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(i1));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getStatusBarHeight()I */
    public static int getStatusBarHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getResources();
                    o1 = "dimen";
                    o2 = "android";
                    o3 = "status_bar_height";
                    i0 = ((api.android.content.res.Resources) o0).getIdentifier(o3, o1, o2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getResources();
                    i0 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i0);
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** h(Lcom/google/android/material/search/SearchView;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object h(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchView) arg1).lambda$setUpStatusBarSpacerInsetListener$5(arg2, arg3);
        return arg1;
    }

    /** i(Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.android.material.search.SearchView.lambda$setUpRootView$0(arg1, arg2);
        return iA0;
    }

    /** isNavigationIconDrawerArrowDrawable(Landroidx/appcompat/widget/Toolbar;)Z */
    public static int isNavigationIconDrawerArrowDrawable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.appcompat.widget.Toolbar) arg1).getNavigationIcon();
        arg1 = api.androidx.core.graphics.drawable.DrawableCompat.unwrap(arg1);
        iA1 = (arg1 instanceof api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable ? 1 : 0);
        return iA1;
    }

    /** j(Lcom/google/android/material/search/SearchView;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchView) arg1).lambda$setUpBackButton$1(arg2);
        return;
    }

    /** lambda$clearFocusAndHideKeyboard$9()V */
    public static void lambda$clearFocusAndHideKeyboard$9(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    ((api.android.view.View) o0).clearFocus();
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).requestFocus();
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    i1 = ((api.com.google.android.material.search.SearchView) self).useWindowInsetsController;
                    api.com.google.android.material.internal.ViewUtils.hideKeyboard(o0, i1);
                    return;
            }
        }
    }

    /** lambda$requestFocusAndShowKeyboard$8()V */
    public static void lambda$requestFocusAndShowKeyboard$8(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    i0 = ((api.android.view.View) o0).requestFocus();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    i1 = 8;
                    ((api.android.view.View) o0).sendAccessibilityEvent(i1);
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    i1 = ((api.com.google.android.material.search.SearchView) self).useWindowInsetsController;
                    api.com.google.android.material.internal.ViewUtils.showKeyboard(o0, i1);
                    return;
            }
        }
    }

    /** lambda$setUpBackButton$1(Landroid/view/View;)V */
    public static void lambda$setUpBackButton$1(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).hide();
        return;
    }

    /** lambda$setUpClearButton$2(Landroid/view/View;)V */
    public static void lambda$setUpClearButton$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).clearText();
        ((api.com.google.android.material.search.SearchView) self).requestFocusAndShowKeyboardIfNeeded();
        return;
    }

    /** lambda$setUpContentOnTouchListener$3(Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int lambda$setUpContentOnTouchListener$3(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.search.SearchView) self).isAdjustNothingSoftInputMode();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.search.SearchView) self).clearFocusAndHideKeyboard();
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** lambda$setUpDividerInsetListener$6(Landroid/view/ViewGroup$MarginLayoutParams;IILandroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object lambda$setUpDividerInsetListener$6(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        iA3 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getSystemWindowInsetLeft();
        arg2 = arg2 + iA3;
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin = arg2;
        arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getSystemWindowInsetRight();
        arg3 = arg3 + arg2;
        ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin = arg3;
        return arg5;
    }

    /** lambda$setUpRootView$0(Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int lambda$setUpRootView$0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = 1;
        return iA0;
    }

    /** lambda$setUpStatusBarSpacerInsetListener$5(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object lambda$setUpStatusBarSpacerInsetListener$5(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetTop();
                    ((api.com.google.android.material.search.SearchView) self).setUpStatusBarSpacer(iA1);
                    i0 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacerEnabledOverride;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.com.google.android.material.search.SearchView) self).setStatusBarSpacerEnabledInternal(iA1);
                case 5:
                    return arg2;
            }
        }
    }

    /** lambda$setUpToolbarInsetListener$4(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Lcom/google/android/material/internal/ViewUtils$RelativePadding;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object lambda$setUpToolbarInsetListener$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    iA1 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).end;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).start;
                case 3:
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).start;
                    block = 6; continue;
                case 5:
                    iA1 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).end;
                case 6:
                    o1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetLeft();
                    i0 = i0 + i2;
                    i2 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).top;
                    i3 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getSystemWindowInsetRight();
                    iA1 = iA1 + i3;
                    iA3 = ((api.com.google.android.material.internal.ViewUtils$RelativePadding) arg3).bottom;
                    ((api.android.view.View) o1).setPadding(i0, i2, iA1, iA3);
                    return arg2;
            }
        }
    }

    /** lambda$setupWithSearchBar$7(Landroid/view/View;)V */
    public static void lambda$setupWithSearchBar$7(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).show();
        return;
    }

    /** setStatusBarSpacerEnabledInternal(Z)V */
    public static void setStatusBarSpacerEnabledInternal(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacer;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = 8;
                case 3:
                    ((api.android.view.View) o0).setVisibility(arg1);
                    return;
            }
        }
    }

    /** setUpBackButton(ZZ)V */
    public static void setUpBackButton(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.google.android.material.appbar.MaterialToolbar) oA1).setNavigationIcon(oA2);
                    return;
                case 2:
                    oA2 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    o0 = api.com.google.android.material.search.p.$allocate();
                    ((api.com.google.android.material.search.p) o0).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) oA2).setNavigationOnClickListener(o0);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.$allocate();
                    oA2 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) oA1).$init(oA2);
                    arg2 = api.com.google.android.material.R$attr.colorOnSurface;
                    arg2 = api.com.google.android.material.color.MaterialColors.getColor(self, arg2);
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) oA1).setColor(arg2);
                    oA2 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    ((api.com.google.android.material.appbar.MaterialToolbar) oA2).setNavigationIcon(oA1);
                case 4:
                    return;
            }
        }
    }

    /** setUpBackgroundViewElevationOverlay()V */
    public static void setUpBackgroundViewElevationOverlay(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.search.SearchView) self).getOverlayElevation());
        ((api.com.google.android.material.search.SearchView) self).setUpBackgroundViewElevationOverlay(Float.intBitsToFloat(i0));
        return;
    }

    /** setUpBackgroundViewElevationOverlay(F)V */
    public static void setUpBackgroundViewElevationOverlay$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).elevationOverlayProvider;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.search.SearchView) self).backgroundView;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    bits1 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).compositeOverlayWithThemeSurfaceColorIfNeeded(Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.search.SearchView) self).backgroundView;
                    ((api.android.view.View) o0).setBackgroundColor(bits1);
                case 4:
                    return;
            }
        }
    }

    /** setUpClearButton()V */
    public static void setUpClearButton(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).clearButton;
        o1 = api.com.google.android.material.search.r.$allocate();
        ((api.com.google.android.material.search.r) o1).$init(self);
        ((api.android.view.View) o0).setOnClickListener(o1);
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o1 = api.com.google.android.material.search.SearchView$1.$allocate();
        ((api.com.google.android.material.search.SearchView$1) o1).$init(self);
        ((api.android.widget.TextView) o0).addTextChangedListener(o1);
        return;
    }

    /** setUpContentOnTouchListener()V */
    public static void setUpContentOnTouchListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).contentContainer;
        o1 = api.com.google.android.material.search.o.$allocate();
        ((api.com.google.android.material.search.o) o1).$init(self);
        ((api.com.google.android.material.internal.TouchObserverFrameLayout) o0).setOnTouchListener(o1);
        return;
    }

    /** setUpDividerInsetListener()V */
    public static void setUpDividerInsetListener(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.search.SearchView) self).divider;
        o0 = ((api.android.view.View) o0).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
        i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        o3 = ((api.com.google.android.material.search.SearchView) self).divider;
        o4 = api.com.google.android.material.search.i.$allocate();
        ((api.com.google.android.material.search.i) o4).$init(o0, i1, i2);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o3, o4);
        return;
    }

    /** setUpEditText(ILjava/lang/String;Ljava/lang/String;)V */
    public static void setUpEditText(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).editText;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
                case 2:
                    oA1 = ((api.com.google.android.material.search.SearchView) self).editText;
                    ((api.android.widget.TextView) oA1).setText(arg2);
                    oA1 = ((api.com.google.android.material.search.SearchView) self).editText;
                    ((api.android.widget.TextView) oA1).setHint(arg3);
                    return;
            }
        }
    }

    /** setUpHeaderLayout(I)V */
    public static void setUpHeaderLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
                    i2 = 0;
                    o2 = null;
                    oA1 = ((api.android.view.LayoutInflater) o0).inflate(arg1, o1, i2);
                    ((api.com.google.android.material.search.SearchView) self).addHeaderView(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setUpInsetListeners()V */
    public static void setUpInsetListeners(Object self) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).setUpToolbarInsetListener();
        ((api.com.google.android.material.search.SearchView) self).setUpDividerInsetListener();
        ((api.com.google.android.material.search.SearchView) self).setUpStatusBarSpacerInsetListener();
        return;
    }

    /** setUpRootView()V */
    public static void setUpRootView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).rootView;
        o1 = api.com.google.android.material.search.n.$allocate();
        ((api.com.google.android.material.search.n) o1).$init();
        ((api.android.view.View) o0).setOnTouchListener(o1);
        return;
    }

    /** setUpStatusBarSpacer(I)V */
    public static void setUpStatusBarSpacer(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacer;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i0 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacer;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = arg1;
                    oA1 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacer;
                    ((api.android.view.View) oA1).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setUpStatusBarSpacerInsetListener()V */
    public static void setUpStatusBarSpacerInsetListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).getStatusBarHeight();
        ((api.com.google.android.material.search.SearchView) self).setUpStatusBarSpacer(i0);
        o0 = ((api.com.google.android.material.search.SearchView) self).statusBarSpacer;
        o1 = api.com.google.android.material.search.l.$allocate();
        ((api.com.google.android.material.search.l) o1).$init(self);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
        return;
    }

    /** setUpToolbarInsetListener()V */
    public static void setUpToolbarInsetListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
        o1 = api.com.google.android.material.search.k.$allocate();
        ((api.com.google.android.material.search.k) o1).$init(self);
        api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(o0, o1);
        return;
    }

    /** updateChildImportantForAccessibility(Landroid/view/ViewGroup;Z)V */
    public static void updateChildImportantForAccessibility(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 12; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    if (o1 != self) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o2 = ((api.com.google.android.material.search.SearchView) self).rootView;
                    i2 = ((api.android.view.View) o2).getId();
                    o2 = ((api.android.view.View) o1).findViewById(i2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    ((api.com.google.android.material.search.SearchView) self).updateChildImportantForAccessibility(o1, arg2);
                    block = 11; continue;
                case 6:
                    if (arg2 != 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.com.google.android.material.search.SearchView) self).childImportantForAccessibilityMap;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    i2 = ((api.java.util.Map) o2).containsKey(o1);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.google.android.material.search.SearchView) self).childImportantForAccessibilityMap;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o1, i2);
                    block = 11; continue;
                case 10:
                    o2 = ((api.com.google.android.material.search.SearchView) self).childImportantForAccessibilityMap;
                    i3 = ((api.android.view.View) o1).getImportantForAccessibility();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Map) o2).put(o1, o3);
                    i2 = 4;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o1, i2);
                case 11:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** updateNavigationIconIfNeeded()V */
    public static void updateNavigationIconIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.search.SearchView) self).isNavigationIconDrawerArrowDrawable(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = api.com.google.android.material.R$drawable.ic_arrow_back_black_24;
                    o1 = ((api.com.google.android.material.search.SearchView) self).searchBar;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    ((api.androidx.appcompat.widget.Toolbar) o1).setNavigationIcon(i0);
                    block = 9; continue;
                case 6:
                    o1 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, i0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    o1 = ((api.com.google.android.material.appbar.MaterialToolbar) o1).getNavigationIconTint();
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    o1 = ((api.com.google.android.material.appbar.MaterialToolbar) o1).getNavigationIconTint();
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(o0, i1);
                case 8:
                    o1 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    o2 = api.com.google.android.material.internal.FadeThroughDrawable.$allocate();
                    o3 = ((api.com.google.android.material.search.SearchView) self).searchBar;
                    o3 = ((api.androidx.appcompat.widget.Toolbar) o3).getNavigationIcon();
                    ((api.com.google.android.material.internal.FadeThroughDrawable) o2).$init(o3, o0);
                    ((api.com.google.android.material.appbar.MaterialToolbar) o1).setNavigationIcon(o2);
                    ((api.com.google.android.material.search.SearchView) self).updateNavigationIconProgressIfNeeded();
                case 9:
                    return;
            }
        }
    }

    /** updateNavigationIconProgressIfNeeded()V */
    public static void updateNavigationIconProgressIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getNavigationIconButton(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.search.SearchView) self).rootView;
                    i1 = ((api.android.view.View) o1).getVisibility();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.unwrap(o0);
                    i2 = (o0 instanceof api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.class);
                    i3 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o2).setProgress(Float.intBitsToFloat(i3));
                case 7:
                    i2 = (o0 instanceof api.com.google.android.material.internal.FadeThroughDrawable ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.internal.FadeThroughDrawable.class);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.com.google.android.material.internal.FadeThroughDrawable) o0).setProgress(Float.intBitsToFloat(i1));
                case 9:
                    return;
            }
        }
    }

    /** addHeaderView(Landroid/view/View;)V */
    public static void addHeaderView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
        ((api.android.view.ViewGroup) o0).addView(arg1);
        arg1 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        return;
    }

    /** addTransitionListener(Lcom/google/android/material/search/SearchView$TransitionListener;)V */
    public static void addTransitionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).transitionListeners;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchView) self).layoutInflated;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).contentContainer;
                    ((api.android.view.ViewGroup) o0).addView(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** clearFocusAndHideKeyboard()V */
    public static void clearFocusAndHideKeyboard(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o1 = api.com.google.android.material.search.q.$allocate();
        ((api.com.google.android.material.search.q) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** clearText()V */
    public static void clearText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o1 = "";
        ((api.android.widget.TextView) o0).setText(o1);
        return;
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.search.SearchView$Behavior.$allocate();
        ((api.com.google.android.material.search.SearchView$Behavior) o0).$init();
        return o0;
    }

    /** getCurrentTransitionState()Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object getCurrentTransitionState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
        return o0;
    }

    /** getEditText()Landroid/widget/EditText; */
    public static Object getEditText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        return o0;
    }

    /** getHint()Ljava/lang/CharSequence; */
    public static Object getHint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o0 = ((api.android.widget.TextView) o0).getHint();
        return o0;
    }

    /** getSearchPrefix()Landroid/widget/TextView; */
    public static Object getSearchPrefix(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).searchPrefix;
        return o0;
    }

    /** getSearchPrefixText()Ljava/lang/CharSequence; */
    public static Object getSearchPrefixText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).searchPrefix;
        o0 = ((api.android.widget.TextView) o0).getText();
        return o0;
    }

    /** getSoftInputMode()I */
    public static int getSoftInputMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).softInputMode;
        return i0;
    }

    /** getText()Landroid/text/Editable; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o0 = ((api.android.widget.EditText) o0).getText();
        return o0;
    }

    /** getToolbar()Landroidx/appcompat/widget/Toolbar; */
    public static Object getToolbar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
        return o0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.HIDDEN;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.HIDING;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchViewAnimationHelper;
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) o0).hide();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.search.SearchView) self).setModalForAccessibility(i0);
                case 4:
                    return;
            }
        }
    }

    /** inflateMenu(I)V */
    public static void inflateMenu(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
        ((api.com.google.android.material.appbar.MaterialToolbar) o0).inflateMenu(arg1);
        return;
    }

    /** isAdjustNothingSoftInputMode()Z */
    public static int isAdjustNothingSoftInputMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchView) self).softInputMode;
                    i1 = 48;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isAnimatedNavigationIcon()Z */
    public static int isAnimatedNavigationIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).animatedNavigationIcon;
        return i0;
    }

    /** isAutoShowKeyboard()Z */
    public static int isAutoShowKeyboard(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).autoShowKeyboard;
        return i0;
    }

    /** isMenuItemsAnimated()Z */
    public static int isMenuItemsAnimated(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).animatedMenuItems;
        return i0;
    }

    /** isSetupWithSearchBar()Z */
    public static int isSetupWithSearchBar(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchBar;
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

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWN;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWING;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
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

    /** isUseWindowInsetsController()Z */
    public static int isUseWindowInsetsController(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.search.SearchView) self).useWindowInsetsController;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self);
        return;
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onFinishInflate();
        ((api.com.google.android.material.search.SearchView) self).updateSoftInputMode();
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.search.SearchView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.search.SearchView$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.google.android.material.search.SearchView$SavedState) arg1).text;
                    ((api.com.google.android.material.search.SearchView) self).setText(o0);
                    iA1 = ((api.com.google.android.material.search.SearchView$SavedState) arg1).visibility;
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.com.google.android.material.search.SearchView) self).setVisible(iA1);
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
                    o0 = api.com.google.android.material.search.SearchView$SavedState.$allocate();
                    o1 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    ((api.com.google.android.material.search.SearchView$SavedState) o0).$init(o1);
                    o1 = ((api.com.google.android.material.search.SearchView) self).getText();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                case 3:
                    ((api.com.google.android.material.search.SearchView$SavedState) o0).text = o1;
                    o1 = ((api.com.google.android.material.search.SearchView) self).rootView;
                    i1 = ((api.android.view.View) o1).getVisibility();
                    ((api.com.google.android.material.search.SearchView$SavedState) o0).visibility = i1;
                    return o0;
            }
        }
    }

    /** removeAllHeaderViews()V */
    public static void removeAllHeaderViews(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
        ((api.android.view.ViewGroup) o0).removeAllViews();
        o0 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
        i1 = 8;
        ((api.android.view.View) o0).setVisibility(i1);
        return;
    }

    /** removeHeaderView(Landroid/view/View;)V */
    public static void removeHeaderView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                    arg1 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
                    iA1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.search.SearchView) self).headerContainer;
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** removeTransitionListener(Lcom/google/android/material/search/SearchView$TransitionListener;)V */
    public static void removeTransitionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).transitionListeners;
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }

    /** requestFocusAndShowKeyboard()V */
    public static void requestFocusAndShowKeyboard(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        o1 = api.com.google.android.material.search.j.$allocate();
        ((api.com.google.android.material.search.j) o1).$init(self);
        l2 = 100L;
        ((api.android.view.View) o0).postDelayed(o1, l2);
        return;
    }

    /** requestFocusAndShowKeyboardIfNeeded()V */
    public static void requestFocusAndShowKeyboardIfNeeded(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.search.SearchView) self).autoShowKeyboard;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.search.SearchView) self).requestFocusAndShowKeyboard();
                case 2:
                    return;
            }
        }
    }

    /** setAnimatedNavigationIcon(Z)V */
    public static void setAnimatedNavigationIcon(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).animatedNavigationIcon = arg1;
        return;
    }

    /** setAutoShowKeyboard(Z)V */
    public static void setAutoShowKeyboard(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).autoShowKeyboard = arg1;
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.search.SearchView) self).setUpBackgroundViewElevationOverlay(Float.intBitsToFloat(bits1));
        return;
    }

    /** setHint(I)V */
    public static void setHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        ((api.android.widget.TextView) o0).setHint(arg1);
        return;
    }

    /** setHint(Ljava/lang/CharSequence;)V */
    public static void setHint$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        ((api.android.widget.TextView) o0).setHint(arg1);
        return;
    }

    /** setMenuItemsAnimated(Z)V */
    public static void setMenuItemsAnimated(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).animatedMenuItems = arg1;
        return;
    }

    /** setModalForAccessibility(Z)V */
    public static void setModalForAccessibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getRootView();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.util.HashMap.$allocate();
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    ((api.java.util.HashMap) o1).$init(i2);
                    ((api.com.google.android.material.search.SearchView) self).childImportantForAccessibilityMap = o1;
                case 2:
                    ((api.com.google.android.material.search.SearchView) self).updateChildImportantForAccessibility(o0, arg1);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.search.SearchView) self).childImportantForAccessibilityMap = oA1;
                case 4:
                    return;
            }
        }
    }

    /** setOnMenuItemClickListener(Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;)V */
    public static void setOnMenuItemClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
        ((api.androidx.appcompat.widget.Toolbar) o0).setOnMenuItemClickListener(arg1);
        return;
    }

    /** setSearchPrefixText(Ljava/lang/CharSequence;)V */
    public static void setSearchPrefixText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchPrefix;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchPrefix;
                    iA1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 8;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.android.view.View) o0).setVisibility(iA1);
                    return;
            }
        }
    }

    /** setStatusBarSpacerEnabled(Z)V */
    public static void setStatusBarSpacerEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.search.SearchView) self).statusBarSpacerEnabledOverride = i0;
        ((api.com.google.android.material.search.SearchView) self).setStatusBarSpacerEnabledInternal(arg1);
        return;
    }

    /** setText(I)V */
    public static void setText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).editText;
        ((api.android.widget.TextView) o0).setText(arg1);
        return;
    }

    /** setToolbarTouchscreenBlocksFocus(Z)V */
    public static void setToolbarTouchscreenBlocksFocus(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchView) self).toolbar;
        ((api.android.view.ViewGroup) o0).setTouchscreenBlocksFocus(arg1);
        return;
    }

    /** setTransitionState(Lcom/google/android/material/search/SearchView$TransitionState;)V */
    public static void setTransitionState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    i0 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    ((api.com.google.android.material.search.SearchView) self).currentTransitionState = arg1;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    o2 = ((api.com.google.android.material.search.SearchView) self).transitionListeners;
                    ((api.java.util.LinkedHashSet) o1).$init(o2);
                    o1 = ((api.java.util.Set) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.search.SearchView$TransitionListener.class);
                    ((api.com.google.android.material.search.SearchView$TransitionListener) o2).onStateChanged(self, o0, arg1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** setUseWindowInsetsController(Z)V */
    public static void setUseWindowInsetsController(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchView) self).useWindowInsetsController = arg1;
        return;
    }

    /** setVisible(Z)V */
    public static void setVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).rootView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = ((api.com.google.android.material.search.SearchView) self).rootView;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 8;
                case 6:
                    ((api.android.view.View) o2).setVisibility(i1);
                    ((api.com.google.android.material.search.SearchView) self).updateNavigationIconProgressIfNeeded();
                    if (i0 == arg1) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.search.SearchView) self).setModalForAccessibility(arg1);
                case 8:
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    oA1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWN;
                    block = 11; continue;
                case 10:
                    oA1 = api.com.google.android.material.search.SearchView$TransitionState.HIDDEN;
                case 11:
                    ((api.com.google.android.material.search.SearchView) self).setTransitionState(oA1);
                    return;
            }
        }
    }

    /** setupWithSearchBar(Lcom/google/android/material/search/SearchBar;)V */
    public static void setupWithSearchBar(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.search.SearchView) self).searchBar = arg1;
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchViewAnimationHelper;
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) o0).setSearchBar(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.search.m.$allocate();
                    ((api.com.google.android.material.search.m) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                case 2:
                    ((api.com.google.android.material.search.SearchView) self).updateNavigationIconIfNeeded();
                    ((api.com.google.android.material.search.SearchView) self).setUpBackgroundViewElevationOverlay();
                    return;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWN;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchView) self).currentTransitionState;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWING;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchView) self).searchViewAnimationHelper;
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) o0).show();
                    i0 = 1;
                    ((api.com.google.android.material.search.SearchView) self).setModalForAccessibility(i0);
                case 4:
                    return;
            }
        }
    }

    /** updateSoftInputMode()V */
    public static void updateSoftInputMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchView) self).getActivityWindow();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.Window) o0).getAttributes();
                    i0 = ((api.android.view.WindowManager$LayoutParams) o0).softInputMode;
                    ((api.com.google.android.material.search.SearchView) self).softInputMode = i0;
                case 2:
                    return;
            }
        }
    }
}
