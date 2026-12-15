package lowered.androidx.appcompat.app;

/** WindowDecorActionBar.java (androidx.appcompat.app.WindowDecorActionBar) */
public final class WindowDecorActionBar {
    public static final long FADE_IN_DURATION_MS = 200L;
    public static final long FADE_OUT_DURATION_MS = 100L;
    public static final int INVALID_POSITION = -1;
    public static final String TAG = "WindowDecorActionBar";
    /** Landroid/view/animation/Interpolator; */
    public static Object sHideInterpolator;
    /** Landroid/view/animation/Interpolator; */
    public static Object sShowInterpolator;
    /** Landroidx/appcompat/app/WindowDecorActionBar$ActionModeImpl; */
    public Object mActionMode;
    /** Landroid/app/Activity; */
    public Object mActivity;
    /** Landroidx/appcompat/widget/ActionBarContainer; */
    public Object mContainerView;
    public boolean mContentAnimations;
    /** Landroid/view/View; */
    public Object mContentView;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/appcompat/widget/ActionBarContextView; */
    public Object mContextView;
    public int mCurWindowVisibility;
    /** Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public Object mCurrentShowAnim;
    /** Landroidx/appcompat/widget/DecorToolbar; */
    public Object mDecorToolbar;
    /** Landroidx/appcompat/view/ActionMode; */
    public Object mDeferredDestroyActionMode;
    /** Landroidx/appcompat/view/ActionMode$Callback; */
    public Object mDeferredModeDestroyCallback;
    public boolean mDisplayHomeAsUpSet;
    public boolean mHasEmbeddedTabs;
    public boolean mHiddenByApp;
    public boolean mHiddenBySystem;
    /** Landroidx/core/view/ViewPropertyAnimatorListener; */
    public Object mHideListener;
    public boolean mHideOnContentScroll;
    public boolean mLastMenuVisibility;
    /** Ljava/util/ArrayList; */
    public Object mMenuVisibilityListeners;
    public boolean mNowShowing;
    /** Landroidx/appcompat/widget/ActionBarOverlayLayout; */
    public Object mOverlayLayout;
    public int mSavedTabPosition;
    /** Landroidx/appcompat/app/WindowDecorActionBar$TabImpl; */
    public Object mSelectedTab;
    public boolean mShowHideAnimationEnabled;
    /** Landroidx/core/view/ViewPropertyAnimatorListener; */
    public Object mShowListener;
    public boolean mShowingForMode;
    /** Landroidx/appcompat/widget/ScrollingTabContainerView; */
    public Object mTabScrollView;
    /** Ljava/util/ArrayList; */
    public Object mTabs;
    /** Landroid/content/Context; */
    public Object mThemedContext;
    /** Landroidx/core/view/ViewPropertyAnimatorUpdateListener; */
    public Object mUpdateListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.view.animation.AccelerateInterpolator.$allocate();
        ((api.android.view.animation.AccelerateInterpolator) o0).$init();
        api.androidx.appcompat.app.WindowDecorActionBar.sHideInterpolator = o0;
        o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
        ((api.android.view.animation.DecelerateInterpolator) o0).$init();
        api.androidx.appcompat.app.WindowDecorActionBar.sShowInterpolator = o0;
        return;
    }

    /** <init>(Landroid/app/Activity;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.ActionBar) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs = o0;
                    i0 = -1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility = i0;
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations = i0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing = i0;
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar$1.$allocate();
                    ((api.androidx.appcompat.app.WindowDecorActionBar$1) o0).$init(self);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideListener = o0;
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar$2.$allocate();
                    ((api.androidx.appcompat.app.WindowDecorActionBar$2) o0).$init(self);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowListener = o0;
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar$3.$allocate();
                    ((api.androidx.appcompat.app.WindowDecorActionBar$3) o0).$init(self);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mUpdateListener = o0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActivity = arg1;
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).init(arg1);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = 0x1020002;
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentView = arg1;
                case 2:
                    return;
            }
        }
    }

    /** <init>(Landroid/app/Dialog;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.app.ActionBar) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs = o0;
        i0 = -1;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility = i0;
        i0 = 1;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations = i0;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing = i0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$1.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$1) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideListener = o0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$2.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$2) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowListener = o0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$3.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$3) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mUpdateListener = o0;
        arg1 = ((api.android.app.Dialog) arg1).getWindow();
        arg1 = ((api.android.view.Window) arg1).getDecorView();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).init(arg1);
        return;
    }

    /** <init>(Landroid/view/View;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.app.ActionBar) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs = o0;
        i0 = -1;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility = i0;
        i0 = 1;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations = i0;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing = i0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$1.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$1) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideListener = o0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$2.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$2) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowListener = o0;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$3.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$3) o0).$init(self);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mUpdateListener = o0;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).init(arg1);
        return;
    }

    /** checkShowingFlags(ZZZ)Z */
    public static int checkShowingFlags(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg1 != 0) { block = 6; continue; }
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return i0;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
            }
        }
    }

    /** cleanupTabs()V */
    public static void cleanupTabs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(o0);
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).removeAllTabs();
                case 4:
                    i0 = -1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i0;
                    return;
            }
        }
    }

    /** configureTab(Landroidx/appcompat/app/ActionBar$Tab;I)V */
    public static void configureTab(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.class);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) arg1).getCallback();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) arg1).setPosition(arg2);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    ((api.java.util.ArrayList) o0).add(arg2, arg1);
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                case 2:
                    arg2 = arg2 + 1;
                    if (arg2 >= iA1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o0).setPosition(arg2);
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Action Bar Tab must have a Callback";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** ensureTabsExist()V */
    public static void ensureTabsExist(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.appcompat.widget.ScrollingTabContainerView.$allocate();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).$init(o1);
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).setVisibility(i2);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o1).setEmbeddedTabView(o0);
                    block = 9; continue;
                case 4:
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getNavigationMode();
                    i3 = 2;
                    if (i1 != i3) { block = 7; continue; }
                case 5:
                    ((api.android.view.View) o0).setVisibility(i2);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(o1);
                    block = 8; continue;
                case 7:
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 8:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.androidx.appcompat.widget.ActionBarContainer) o1).setTabContainer(o0);
                case 9:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView = o0;
                    return;
            }
        }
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
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    block = 7; continue;
                case 6:
                    arg1 = "null";
                case 7:
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hideForActionMode()V */
    public static void hideForActionMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowingForMode;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowingForMode = i0;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o1).setShowingForActionMode(i0);
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 4:
                    return;
            }
        }
    }

    /** init(Landroid/view/View;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$id.decor_content_parent;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarOverlayLayout.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).setActionBarVisibilityCallback(self);
                case 2:
                    i0 = api.androidx.appcompat.R$id.action_bar;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getDecorToolbar(o0);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar = o0;
                    i0 = api.androidx.appcompat.R$id.action_context_bar;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarContextView.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView = o0;
                    i0 = api.androidx.appcompat.R$id.action_bar_container;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActionBarContainer.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView = arg1;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    if (o0 == null) { block = 20; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    if (o1 == null) { block = 20; continue; }
                case 4:
                    if (arg1 == null) { block = 20; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getContext();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext = arg1;
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    iA1 = ((api.androidx.appcompat.widget.DecorToolbar) arg1).getDisplayOptions();
                    iA1 = iA1 & 4;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = i0;
                    block = 8; continue;
                case 7:
                    iA1 = i1;
                case 8:
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDisplayHomeAsUpSet = i0;
                case 10:
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    o2 = api.androidx.appcompat.view.ActionBarPolicy.get(o2);
                    i3 = ((api.androidx.appcompat.view.ActionBarPolicy) o2).enableHomeButtonByDefault();
                    if (i3 != 0) { block = 14; continue; }
                case 11:
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    iA1 = i1;
                    block = 15; continue;
                case 14:
                    iA1 = i0;
                case 15:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setHomeButtonEnabled(iA1);
                    iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) o2).hasEmbeddedTabs();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setHasEmbeddedTabs(iA1);
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    o2 = api.androidx.appcompat.R$styleable.ActionBar;
                    i3 = api.androidx.appcompat.R$attr.actionBarStyle;
                    i4 = 0;
                    o4 = null;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o4, o2, i3, i1);
                    i2 = api.androidx.appcompat.R$styleable.ActionBar_hideOnContentScroll;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i1);
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setHideOnContentScrollEnabled(i0);
                case 17:
                    i0 = api.androidx.appcompat.R$styleable.ActionBar_elevation;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setElevation(Float.intBitsToFloat(i0));
                case 19:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
                case 20:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " can only be used with a compatible window decor layout";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setHasEmbeddedTabs(Z)V */
    public static void setHasEmbeddedTabs(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).setEmbeddedTabView(o0);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.androidx.appcompat.widget.ActionBarContainer) oA1).setTabContainer(o0);
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.androidx.appcompat.widget.ActionBarContainer) oA1).setTabContainer(o0);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).setEmbeddedTabView(o0);
                case 3:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getNavigationMode();
                    i0 = 2;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = i1;
                    block = 6; continue;
                case 5:
                    arg1 = i2;
                case 6:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    if (arg1 == 0) { block = 10; continue; }
                case 8:
                    ((api.android.view.View) o0).setVisibility(i2);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(o0);
                    block = 11; continue;
                case 10:
                    i3 = 8;
                    ((api.android.view.View) o0).setVisibility(i3);
                case 11:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i3 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    if (i3 != 0) { block = 14; continue; }
                case 12:
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    i3 = i1;
                    block = 15; continue;
                case 14:
                    i3 = i2;
                case 15:
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setCollapsible(i3);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    i3 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    if (i3 != 0) { block = 18; continue; }
                case 16:
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i1 = i2;
                case 19:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).setHasNonEmbeddedTabs(i1);
                    return;
            }
        }
    }

    /** shouldAnimateContextView()Z */
    public static int shouldAnimateContextView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        i0 = ((api.android.view.View) o0).isLaidOut();
        return i0;
    }

    /** showForActionMode()V */
    public static void showForActionMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowingForMode;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowingForMode = i0;
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o1).setShowingForActionMode(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 4:
                    return;
            }
        }
    }

    /** updateVisibility(Z)V */
    public static void updateVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenByApp;
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenBySystem;
                    i2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowingForMode;
                    i0 = api.androidx.appcompat.app.WindowDecorActionBar.checkShowingFlags(i0, i1, i2);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing = i0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).doShow(arg1);
                    block = 5; continue;
                case 3:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing = i0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).doHide(arg1);
                case 5:
                    return;
            }
        }
    }

    /** addOnMenuVisibilityListener(Landroidx/appcompat/app/ActionBar$OnMenuVisibilityListener;)V */
    public static void addOnMenuVisibilityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void addTab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).addTab(arg1, i0);
        return;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;I)V */
    public static void addTab$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).addTab(arg1, arg2, i0);
        return;
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;IZ)V */
    public static void addTab$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).ensureTabsExist();
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).addTab(arg1, arg2, arg3);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).configureTab(arg1, arg2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;Z)V */
    public static void addTab$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).ensureTabsExist();
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o0).addTab(arg1, arg2);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).configureTab(arg1, i0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(arg1);
                case 2:
                    return;
            }
        }
    }

    /** animateToMode(Z)V */
    public static void animateToMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).showForActionMode();
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).hideForActionMode();
                case 3:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).shouldAnimateContextView();
                    i1 = 8;
                    i2 = 4;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    l4 = 200L;
                    l6 = 100L;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    oA1 = ((api.androidx.appcompat.widget.DecorToolbar) oA1).setupAnimatorToVisibility(i2, l6);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    o0 = ((api.androidx.appcompat.widget.ActionBarContextView) o0).setupAnimatorToVisibility(i3, l4);
                    block = 7; continue;
                case 6:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.widget.DecorToolbar) oA1).setupAnimatorToVisibility(i3, l4);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    oA1 = ((api.androidx.appcompat.widget.ActionBarContextView) oA1).setupAnimatorToVisibility(i1, l6);
                case 7:
                    o1 = api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet.$allocate();
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o1).$init();
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o1).playSequentially(oA1, o0);
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o1).start();
                    block = 11; continue;
                case 8:
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).setVisibility(i2);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) oA1).setVisibility(i3);
                    block = 11; continue;
                case 10:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) oA1).setVisibility(i3);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) oA1).setVisibility(i1);
                case 11:
                    return;
            }
        }
    }

    /** collapseActionView()Z */
    public static int collapseActionView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasExpandedActionView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).collapseActionView();
                    i0 = 1;
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** completeDeferredDestroyActionMode()V */
    public static void completeDeferredDestroyActionMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDeferredModeDestroyCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDeferredDestroyActionMode;
                    ((api.androidx.appcompat.view.ActionMode$Callback) o0).onDestroyActionMode(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDeferredDestroyActionMode = o0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDeferredModeDestroyCallback = o0;
                case 2:
                    return;
            }
        }
    }

    /** dispatchMenuVisibilityChanged(Z)V */
    public static void dispatchMenuVisibilityChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mLastMenuVisibility;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mLastMenuVisibility = arg1;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.app.ActionBar$OnMenuVisibilityListener.class);
                    ((api.androidx.appcompat.app.ActionBar$OnMenuVisibilityListener) o2).onMenuVisibilityChanged(arg1);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** doHide(Z)V */
    public static void doHide(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).cancel();
                case 2:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility;
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowHideAnimationEnabled;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    if (arg1 == 0) { block = 11; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i1 = 0x3f800000;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.ActionBarContainer) o0).setTransitioning(i1);
                    o0 = api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet.$allocate();
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).$init();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i2 = ((api.android.view.View) o2).getHeight();
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = new int[] {arg1, arg1};
                    o3 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.android.view.View) o3).getLocationInWindow(oA1);
                    arg1 = ((int[]) oA1)[i1];
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(arg1));
                case 7:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    oA1 = api.androidx.core.view.ViewCompat.animate(oA1);
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).translationY(Float.intBitsToFloat(i2));
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mUpdateListener;
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).setUpdateListener(o1);
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).play(oA1);
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations;
                    if (arg1 == 0) { block = 10; continue; }
                case 8:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentView;
                    if (oA1 == null) { block = 10; continue; }
                case 9:
                    oA1 = api.androidx.core.view.ViewCompat.animate(oA1);
                    oA1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) oA1).translationY(Float.intBitsToFloat(i2));
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).play(oA1);
                case 10:
                    oA1 = api.androidx.appcompat.app.WindowDecorActionBar.sHideInterpolator;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).setInterpolator(oA1);
                    l1 = 250L;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).setDuration(l1);
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideListener;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).setListener(oA1);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim = o0;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).start();
                    block = 12; continue;
                case 11:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideListener;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.ViewPropertyAnimatorListener) oA1).onAnimationEnd(o0);
                case 12:
                    return;
            }
        }
    }

    /** doShow(Z)V */
    public static void doShow(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).cancel();
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.ActionBarContainer) o0).setVisibility(i1);
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowHideAnimationEnabled;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    if (arg1 == 0) { block = 11; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i2));
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i0 = ((api.android.view.View) o0).getHeight();
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = new int[] {i1, i1};
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.android.view.View) o1).getLocationInWindow(oA1);
                    i1 = 1;
                    arg1 = ((int[]) oA1)[i1];
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg1));
                case 7:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.android.view.View) oA1).setTranslationY(Float.intBitsToFloat(i0));
                    oA1 = api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet.$allocate();
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).$init();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    o1 = api.androidx.core.view.ViewCompat.animate(o1);
                    o1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).translationY(Float.intBitsToFloat(i2));
                    o3 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mUpdateListener;
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o1).setUpdateListener(o3);
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).play(o1);
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations;
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentView;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) o1).setTranslationY(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentView;
                    o0 = api.androidx.core.view.ViewCompat.animate(o0);
                    o0 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).translationY(Float.intBitsToFloat(i2));
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).play(o0);
                case 10:
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar.sShowInterpolator;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).setInterpolator(o0);
                    l0 = 250L;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).setDuration(l0);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowListener;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).setListener(o0);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim = oA1;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).start();
                    block = 15; continue;
                case 11:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    i0 = 0x3f800000;
                    ((api.android.view.View) oA1).setAlpha(Float.intBitsToFloat(i0));
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
                    ((api.android.view.View) oA1).setTranslationY(Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations;
                    if (arg1 == 0) { block = 14; continue; }
                case 12:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentView;
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) oA1).setTranslationY(Float.intBitsToFloat(i2));
                case 14:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowListener;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.ViewPropertyAnimatorListener) oA1).onAnimationEnd(o0);
                case 15:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (oA1 == null) { block = 17; continue; }
                case 16:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(oA1);
                case 17:
                    return;
            }
        }
    }

    /** enableContentAnimations(Z)V */
    public static void enableContentAnimations(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContentAnimations = arg1;
        return;
    }

    /** getCustomView()Landroid/view/View; */
    public static Object getCustomView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getCustomView();
        return o0;
    }

    /** getDisplayOptions()I */
    public static int getDisplayOptions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDisplayOptions();
        return i0;
    }

    /** getElevation()F */
    public static float getElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        i0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o0));
        return Float.intBitsToFloat(i0);
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        i0 = ((api.android.view.View) o0).getHeight();
        return i0;
    }

    /** getHideOffset()I */
    public static int getHideOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
        i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).getActionBarHideOffset();
        return i0;
    }

    /** getNavigationItemCount()I */
    public static int getNavigationItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 3:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    return i0;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDropdownItemCount();
                    return i0;
            }
        }
    }

    /** getNavigationMode()I */
    public static int getNavigationMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
        return i0;
    }

    /** getSelectedNavigationIndex()I */
    public static int getSelectedNavigationIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    i2 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o0).getPosition();
                case 5:
                    return i2;
                case 6:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDropdownSelectedPosition();
                    return i0;
            }
        }
    }

    /** getSelectedTab()Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object getSelectedTab(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
        return o0;
    }

    /** getSubtitle()Ljava/lang/CharSequence; */
    public static Object getSubtitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getSubtitle();
        return o0;
    }

    /** getTabAt(I)Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object getTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.ActionBar$Tab.class);
        return oA1;
    }

    /** getTabCount()I */
    public static int getTabCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getThemedContext()Landroid/content/Context; */
    public static Object getThemedContext(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mThemedContext;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.androidx.appcompat.R$attr.actionBarWidgetTheme;
                    i3 = 1;
                    ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    i0 = ((api.android.util.TypedValue) o0).resourceId;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.android.view.ContextThemeWrapper.$allocate();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    ((api.android.view.ContextThemeWrapper) o1).$init(o2, i0);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mThemedContext = o1;
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mThemedContext = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mThemedContext;
                    return o0;
            }
        }
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getTitle();
        return o0;
    }

    /** hasIcon()Z */
    public static int hasIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasIcon();
        return i0;
    }

    /** hasLogo()Z */
    public static int hasLogo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).hasLogo();
        return i0;
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenByApp;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenByApp = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** hideForSystem()V */
    public static void hideForSystem(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenBySystem;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenBySystem = i0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** isHideOnContentScrollEnabled()Z */
    public static int isHideOnContentScrollEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
        i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).isHideOnContentScrollEnabled();
        return i0;
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getHeight();
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mNowShowing;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getHideOffset();
                    if (i1 >= i0) { block = 4; continue; }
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

    /** isTitleTruncated()Z */
    public static int isTitleTruncated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).isTitleTruncated();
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

    /** newTab()Landroidx/appcompat/app/ActionBar$Tab; */
    public static Object newTab(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.$allocate();
        ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o0).$init(self);
        return o0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
        arg1 = api.androidx.appcompat.view.ActionBarPolicy.get(arg1);
        iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).hasEmbeddedTabs();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).setHasEmbeddedTabs(iA1);
        return;
    }

    /** onContentScrollStarted()V */
    public static void onContentScrollStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).cancel();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim = o0;
                case 2:
                    return;
            }
        }
    }

    /** onContentScrollStopped()V */
    public static void onContentScrollStopped(Object self) throws Throwable {
        return;
    }

    /** onKeyShortcut(ILandroid/view/KeyEvent;)Z */
    public static int onKeyShortcut(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActionMode;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) o0).getMenu();
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.view.KeyEvent) arg2).getDeviceId();
                    block = 6; continue;
                case 5:
                    i2 = -1;
                case 6:
                    o2 = api.android.view.KeyCharacterMap.load(i2);
                    i2 = ((api.android.view.KeyCharacterMap) o2).getKeyboardType();
                    i3 = 1;
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i3 = i1;
                case 9:
                    ((api.android.view.Menu) o0).setQwertyMode(i3);
                    arg1 = ((api.android.view.Menu) o0).performShortcut(arg1, arg2, i1);
                    return arg1;
                case 10:
                    return i1;
            }
        }
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurWindowVisibility = arg1;
        return;
    }

    /** removeAllTabs()V */
    public static void removeAllTabs(Object self) throws Throwable {
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).cleanupTabs();
        return;
    }

    /** removeOnMenuVisibilityListener(Landroidx/appcompat/app/ActionBar$OnMenuVisibilityListener;)V */
    public static void removeOnMenuVisibilityListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mMenuVisibilityListeners;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** removeTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void removeTab(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.appcompat.app.ActionBar$Tab) arg1).getPosition();
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).removeTabAt(iA1);
        return;
    }

    /** removeTabAt(I)V */
    public static void removeTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o0).getPosition();
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition;
                case 5:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o1).removeTabAt(arg1);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    o1 = ((api.java.util.ArrayList) o1).remove(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i2 = -1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o1).setPosition(i2);
                case 7:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = arg1;
                case 8:
                    if (i2 >= i1) { block = 10; continue; }
                case 9:
                    o3 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o3).setPosition(i2);
                    i2 = i2 + 1;
                    block = 8; continue;
                case 10:
                    if (i0 != arg1) { block = 15; continue; }
                case 11:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg1 = 0;
                    oA1 = null;
                    block = 14; continue;
                case 13:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    i1 = 0;
                    o1 = null;
                    arg1 = arg1 + -1;
                    arg1 = api.java.lang.Math.max(i1, arg1);
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.ActionBar$Tab.class);
                case 14:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(oA1);
                case 15:
                    return;
            }
        }
    }

    /** requestFocus()Z */
    public static int requestFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.ViewGroup) o0).hasFocus();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).requestFocus();
                    i0 = 1;
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** selectTab(Landroidx/appcompat/app/ActionBar$Tab;)V */
    public static void selectTab(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getNavigationMode();
                    i1 = 2;
                    i2 = -1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i2 = ((api.androidx.appcompat.app.ActionBar$Tab) arg1).getPosition();
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i2;
                    return;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActivity;
                    i0 = (o0 instanceof api.androidx.fragment.app.FragmentActivity ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    o0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getViewGroup();
                    i0 = ((api.android.view.View) o0).isInEditMode();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActivity;
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.FragmentActivity.class);
                    o0 = ((api.androidx.fragment.app.FragmentActivity) o0).getSupportFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) o0).disallowAddToBackStack();
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    if (o1 != arg1) { block = 11; continue; }
                case 9:
                    if (o1 == null) { block = 17; continue; }
                case 10:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o1).getCallback();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    ((api.androidx.appcompat.app.ActionBar$TabListener) o1).onTabReselected(o2, o0);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    iA1 = ((api.androidx.appcompat.app.ActionBar$Tab) arg1).getPosition();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o1).animateToTab(iA1);
                    block = 17; continue;
                case 11:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    i2 = ((api.androidx.appcompat.app.ActionBar$Tab) arg1).getPosition();
                case 13:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) o1).setTabSelected(i2);
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) o1).getCallback();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    ((api.androidx.appcompat.app.ActionBar$TabListener) o1).onTabUnselected(o2, o0);
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.app.WindowDecorActionBar$TabImpl.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab = arg1;
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar$TabImpl) arg1).getCallback();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSelectedTab;
                    ((api.androidx.appcompat.app.ActionBar$TabListener) arg1).onTabSelected(o1, o0);
                case 17:
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) o0).isEmpty();
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                case 20:
                    return;
            }
        }
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        ((api.androidx.appcompat.widget.ActionBarContainer) o0).setPrimaryBackground(arg1);
        return;
    }

    /** setCustomView(I)V */
    public static void setCustomView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i2 = 0;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getThemedContext();
        o0 = api.android.view.LayoutInflater.from(o0);
        o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        o1 = ((api.androidx.appcompat.widget.DecorToolbar) o1).getViewGroup();
        i2 = 0;
        o2 = null;
        oA1 = ((api.android.view.LayoutInflater) o0).inflate(arg1, o1, i2);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).setCustomView(oA1);
        return;
    }

    /** setCustomView(Landroid/view/View;)V */
    public static void setCustomView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setCustomView(arg1);
        return;
    }

    /** setCustomView(Landroid/view/View;Landroidx/appcompat/app/ActionBar$LayoutParams;)V */
    public static void setCustomView$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.view.View) arg1).setLayoutParams(arg2);
        arg2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) arg2).setCustomView(arg1);
        return;
    }

    /** setDefaultDisplayHomeAsUpEnabled(Z)V */
    public static void setDefaultDisplayHomeAsUpEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDisplayHomeAsUpSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayHomeAsUpEnabled(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setDisplayHomeAsUpEnabled(Z)V */
    public static void setDisplayHomeAsUpEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayOptions(I)V */
    public static void setDisplayOptions(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDisplayHomeAsUpSet = i0;
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setDisplayOptions(arg1);
                    return;
            }
        }
    }

    /** setDisplayOptions(II)V */
    public static void setDisplayOptions$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getDisplayOptions();
                    i1 = arg2 & 4;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDisplayHomeAsUpSet = i1;
                case 2:
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    arg1 = arg1 & arg2;
                    arg2 = ~arg2;
                    arg2 = arg2 & i0;
                    arg1 = arg1 | arg2;
                    ((api.androidx.appcompat.widget.DecorToolbar) o1).setDisplayOptions(arg1);
                    return;
            }
        }
    }

    /** setDisplayShowCustomEnabled(Z)V */
    public static void setDisplayShowCustomEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayShowHomeEnabled(Z)V */
    public static void setDisplayShowHomeEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayShowTitleEnabled(Z)V */
    public static void setDisplayShowTitleEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayOptions(arg1, i0);
                    return;
            }
        }
    }

    /** setDisplayUseLogoEnabled(Z)V */
    public static void setDisplayUseLogoEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).setDisplayOptions(arg1, i0);
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        api.androidx.core.view.ViewCompat.setElevation(o0, Float.intBitsToFloat(bits1));
        return;
    }

    /** setHideOffset(I)V */
    public static void setHideOffset(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).isInOverlayMode();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).setActionBarHideOffset(arg1);
                    return;
            }
        }
    }

    /** setHideOnContentScrollEnabled(Z)V */
    public static void setHideOnContentScrollEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    i0 = ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).isInOverlayMode();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHideOnContentScroll = arg1;
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).setHideOnContentScrollEnabled(arg1);
                    return;
            }
        }
    }

    /** setHomeActionContentDescription(I)V */
    public static void setHomeActionContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationContentDescription(arg1);
        return;
    }

    /** setHomeActionContentDescription(Ljava/lang/CharSequence;)V */
    public static void setHomeActionContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationContentDescription(arg1);
        return;
    }

    /** setHomeAsUpIndicator(I)V */
    public static void setHomeAsUpIndicator(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationIcon(arg1);
        return;
    }

    /** setHomeAsUpIndicator(Landroid/graphics/drawable/Drawable;)V */
    public static void setHomeAsUpIndicator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationIcon(arg1);
        return;
    }

    /** setHomeButtonEnabled(Z)V */
    public static void setHomeButtonEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setHomeButtonEnabled(arg1);
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setIcon(arg1);
        return;
    }

    /** setListNavigationCallbacks(Landroid/widget/SpinnerAdapter;Landroidx/appcompat/app/ActionBar$OnNavigationListener;)V */
    public static void setListNavigationCallbacks(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        o1 = api.androidx.appcompat.app.NavItemSelectedListener.$allocate();
        ((api.androidx.appcompat.app.NavItemSelectedListener) o1).$init(arg2);
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setDropdownParams(arg1, o1);
        return;
    }

    /** setLogo(I)V */
    public static void setLogo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setLogo(arg1);
        return;
    }

    /** setLogo(Landroid/graphics/drawable/Drawable;)V */
    public static void setLogo$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setLogo(arg1);
        return;
    }

    /** setNavigationMode(I)V */
    public static void setNavigationMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
                    i1 = 2;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).getSelectedNavigationIndex();
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i2;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(o2);
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    i3 = 8;
                    ((api.android.view.View) o2).setVisibility(i3);
                case 3:
                    if (i0 == arg1) { block = 7; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(o0);
                case 7:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setNavigationMode(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == i1) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).ensureTabsExist();
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabScrollView;
                    ((api.android.view.View) o2).setVisibility(i0);
                    i2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition;
                    i3 = -1;
                    if (i2 == i3) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).setSelectedNavigationItem(i2);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mSavedTabPosition = i3;
                case 11:
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i3 = 1;
                    if (arg1 != i1) { block = 14; continue; }
                case 12:
                    i4 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    i4 = i3;
                    block = 15; continue;
                case 14:
                    i4 = i0;
                case 15:
                    ((api.androidx.appcompat.widget.DecorToolbar) o2).setCollapsible(i4);
                    o2 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    if (arg1 != i1) { block = 18; continue; }
                case 16:
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHasEmbeddedTabs;
                    if (arg1 != 0) { block = 18; continue; }
                case 17:
                    i0 = i3;
                case 18:
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o2).setHasNonEmbeddedTabs(i0);
                    return;
            }
        }
    }

    /** setSelectedNavigationItem(I)V */
    public static void setSelectedNavigationItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    i0 = ((api.androidx.appcompat.widget.DecorToolbar) o0).getNavigationMode();
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mTabs;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.ActionBar$Tab.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).selectTab(oA1);
                    block = 5; continue;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setSelectedNavigationIndex not valid for current navigation mode";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
                    ((api.androidx.appcompat.widget.DecorToolbar) o0).setDropdownSelectedPosition(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setShowHideAnimationEnabled(Z)V */
    public static void setShowHideAnimationEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mShowHideAnimationEnabled = arg1;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mCurrentShowAnim;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) oA1).cancel();
                case 3:
                    return;
            }
        }
    }

    /** setSplitBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setSplitBackgroundDrawable(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setStackedBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setStackedBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContainerView;
        ((api.androidx.appcompat.widget.ActionBarContainer) o0).setStackedBackground(arg1);
        return;
    }

    /** setSubtitle(I)V */
    public static void setSubtitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).setSubtitle(oA1);
        return;
    }

    /** setSubtitle(Ljava/lang/CharSequence;)V */
    public static void setSubtitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setSubtitle(arg1);
        return;
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContext;
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.appcompat.app.WindowDecorActionBar) self).setTitle(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setTitle(arg1);
        return;
    }

    /** setWindowTitle(Ljava/lang/CharSequence;)V */
    public static void setWindowTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mDecorToolbar;
        ((api.androidx.appcompat.widget.DecorToolbar) o0).setWindowTitle(arg1);
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenByApp;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenByApp = i0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** showForSystem()V */
    public static void showForSystem(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenBySystem;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mHiddenBySystem = i0;
                    i0 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).updateVisibility(i0);
                case 2:
                    return;
            }
        }
    }

    /** startActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object startActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActionMode;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) o0).finish();
                case 2:
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mOverlayLayout;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.ActionBarOverlayLayout) o0).setHideOnContentScrollEnabled(i1);
                    o0 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) o0).killMode();
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.$allocate();
                    o1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    o1 = ((api.android.view.View) o1).getContext();
                    ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) o0).$init(self, o1, arg1);
                    iA1 = ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) o0).dispatchOnCreate();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).mActionMode = o0;
                    ((api.androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl) o0).invalidate();
                    arg1 = ((api.androidx.appcompat.app.WindowDecorActionBar) self).mContextView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).initForMode(o0);
                    iA1 = 1;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) self).animateToMode(iA1);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
