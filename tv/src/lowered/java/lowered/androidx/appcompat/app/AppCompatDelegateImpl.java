package lowered.androidx.appcompat.app;

/** AppCompatDelegateImpl.java (androidx.appcompat.app.AppCompatDelegateImpl) */
public final class AppCompatDelegateImpl {
    public static final String EXCEPTION_HANDLER_MESSAGE_SUFFIX = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
    public static boolean IS_PRE_LOLLIPOP;
    public static boolean sCanReturnDifferentContext;
    public static boolean sInstalledExceptionHandler;
    /** Landroidx/collection/SimpleArrayMap; */
    public static Object sLocalNightModes;
    /** [I */
    public static int[] sWindowBackgroundStyleable;
    /** Landroidx/appcompat/app/ActionBar; */
    public Object mActionBar;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$ActionMenuPresenterCallback; */
    public Object mActionMenuPresenterCallback;
    /** Landroidx/appcompat/view/ActionMode; */
    public Object mActionMode;
    /** Landroid/widget/PopupWindow; */
    public Object mActionModePopup;
    /** Landroidx/appcompat/widget/ActionBarContextView; */
    public Object mActionModeView;
    public int mActivityHandlesConfigFlags;
    public boolean mActivityHandlesConfigFlagsChecked;
    /** Landroidx/appcompat/app/AppCompatCallback; */
    public Object mAppCompatCallback;
    /** Landroidx/appcompat/app/AppCompatViewInflater; */
    public Object mAppCompatViewInflater;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$AppCompatWindowCallback; */
    public Object mAppCompatWindowCallback;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public Object mAutoBatteryNightModeManager;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public Object mAutoTimeNightModeManager;
    /** Landroid/window/OnBackInvokedCallback; */
    public Object mBackCallback;
    public boolean mBaseContextAttached;
    public boolean mClosingActionMenu;
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mCreated;
    /** Landroidx/appcompat/widget/DecorContentParent; */
    public Object mDecorContentParent;
    public boolean mDestroyed;
    /** Landroid/window/OnBackInvokedDispatcher; */
    public Object mDispatcher;
    /** Landroid/content/res/Configuration; */
    public Object mEffectiveConfiguration;
    public boolean mEnableDefaultActionBarUp;
    /** Landroidx/core/view/ViewPropertyAnimatorCompat; */
    public Object mFadeAnim;
    public boolean mFeatureIndeterminateProgress;
    public boolean mFeatureProgress;
    public boolean mHandleNativeActionModes;
    public boolean mHasActionBar;
    /** Ljava/lang/Object; */
    public Object mHost;
    public int mInvalidatePanelMenuFeatures;
    public boolean mInvalidatePanelMenuPosted;
    /** Ljava/lang/Runnable; */
    public Object mInvalidatePanelMenuRunnable;
    public boolean mIsFloating;
    /** Landroidx/appcompat/app/LayoutIncludeDetector; */
    public Object mLayoutIncludeDetector;
    public int mLocalNightMode;
    public boolean mLongPressBackDown;
    /** Landroid/view/MenuInflater; */
    public Object mMenuInflater;
    public boolean mOverlayActionBar;
    public boolean mOverlayActionMode;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$PanelMenuPresenterCallback; */
    public Object mPanelMenuPresenterCallback;
    /** [Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState; */
    public Object[] mPanels;
    /** Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState; */
    public Object mPreparedPanel;
    /** Ljava/lang/Runnable; */
    public Object mShowActionModePopup;
    /** Landroid/view/View; */
    public Object mStatusGuard;
    /** Landroid/view/ViewGroup; */
    public Object mSubDecor;
    public boolean mSubDecorInstalled;
    /** Landroid/graphics/Rect; */
    public Object mTempRect1;
    /** Landroid/graphics/Rect; */
    public Object mTempRect2;
    public int mThemeResId;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    /** Landroid/widget/TextView; */
    public Object mTitleView;
    /** Landroid/view/Window; */
    public Object mWindow;
    public boolean mWindowNoTitle;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        api.androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes = o0;
        i0 = 0;
        o0 = null;
        api.androidx.appcompat.app.AppCompatDelegateImpl.IS_PRE_LOLLIPOP = i0;
        i0 = 0x1010054;
        o0 = new int[] {i0};
        api.androidx.appcompat.app.AppCompatDelegateImpl.sWindowBackgroundStyleable = o0;
        o0 = "robolectric";
        o1 = api.android.os.Build.FINGERPRINT;
        i0 = ((api.java.lang.String) o0).$equals(o1);
        i0 = i0 ^ 1;
        api.androidx.appcompat.app.AppCompatDelegateImpl.sCanReturnDifferentContext = i0;
        return;
    }

    /** <init>(Landroid/app/Activity;Landroidx/appcompat/app/AppCompatCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).$init(arg1, o0, arg2, arg1);
        return;
    }

    /** <init>(Landroid/app/Dialog;Landroidx/appcompat/app/AppCompatCallback;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.app.Dialog) arg1).getContext();
        o1 = ((api.android.app.Dialog) arg1).getWindow();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).$init(o0, o1, arg2, arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/app/Activity;Landroidx/appcompat/app/AppCompatCallback;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).$init(arg1, o0, arg3, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/Window;Landroidx/appcompat/app/AppCompatCallback;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).$init(arg1, arg2, arg3, arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/Window;Landroidx/appcompat/app/AppCompatCallback;Ljava/lang/Object;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegate) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFadeAnim = o0;
                    i0 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHandleNativeActionModes = i0;
                    i0 = -100;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode = i0;
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl$2.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$2) o1).$init(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuRunnable = o1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext = arg1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatCallback = arg3;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost = arg4;
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    if (iA1 != i0) { block = 4; continue; }
                case 1:
                    iA1 = (arg4 instanceof api.android.app.Dialog ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).tryUnwrapContext();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) arg1).getDelegate();
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegate) arg1).getLocalNightMode();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode = iA1;
                case 4:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    if (iA1 != i0) { block = 7; continue; }
                case 5:
                    arg1 = api.androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes;
                    arg3 = ((api.java.lang.Object) arg4).$getClass();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    arg3 = ((api.androidx.collection.SimpleArrayMap) arg1).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    iA3 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode = iA3;
                    arg3 = ((api.java.lang.Object) arg4).$getClass();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.androidx.collection.SimpleArrayMap) arg1).remove(arg3);
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).attachToWindow(arg2);
                case 9:
                    api.androidx.appcompat.widget.AppCompatDrawableManager.preload();
                    return;
            }
        }
    }

    /** applyApplicationSpecificConfig(Z)Z */
    public static int applyApplicationSpecificConfig(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(arg1, i0);
        return arg1;
    }

    /** applyApplicationSpecificConfig(ZZ)Z */
    public static int applyApplicationSpecificConfig$2(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).calculateNightMode();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mapNightMode(o1, i0);
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 33;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).calculateApplicationLocales(o2);
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (arg2 != 0) { block = 8; continue; }
                case 6:
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA2 = ((api.android.content.Context) oA2).getResources();
                    oA2 = ((api.android.content.res.Resources) oA2).getConfiguration();
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getConfigurationLocales(oA2);
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateAppConfiguration(i1, o2, arg1);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getAutoTimeNightModeManager(oA2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) oA2).setup();
                    block = 12; continue;
                case 10:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoTimeNightModeManager;
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) oA2).cleanup();
                case 12:
                    arg2 = 3;
                    if (i0 != arg2) { block = 14; continue; }
                case 13:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getAutoBatteryNightModeManager(oA2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) oA2).setup();
                    block = 16; continue;
                case 14:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoBatteryNightModeManager;
                    if (oA2 == null) { block = 16; continue; }
                case 15:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) oA2).cleanup();
                case 16:
                    return arg1;
            }
        }
    }

    /** applyFixedSizeWindow()V */
    public static void applyFixedSizeWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    i1 = 0x1020002;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ContentFrameLayout.class);
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o1 = ((api.android.view.Window) o1).getDecorView();
                    i2 = ((api.android.view.View) o1).getPaddingLeft();
                    i3 = ((api.android.view.View) o1).getPaddingTop();
                    i4 = ((api.android.view.View) o1).getPaddingRight();
                    i1 = ((api.android.view.View) o1).getPaddingBottom();
                    ((api.androidx.appcompat.widget.ContentFrameLayout) o0).setDecorPadding(i2, i3, i4, i1);
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o2 = api.androidx.appcompat.R$styleable.AppCompatTheme;
                    o1 = ((api.android.content.Context) o1).obtainStyledAttributes(o2);
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowMinWidthMajor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getMinWidthMajor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowMinWidthMinor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getMinWidthMinor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMajor;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMajor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getFixedWidthMajor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                case 2:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMinor;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMinor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getFixedWidthMinor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                case 4:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMajor;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMajor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getFixedHeightMajor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                case 6:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMinor;
                    i2 = ((api.android.content.res.TypedArray) o1).hasValue(i2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMinor;
                    o3 = ((api.androidx.appcompat.widget.ContentFrameLayout) o0).getFixedHeightMinor();
                    ((api.android.content.res.TypedArray) o1).getValue(i2, o3);
                case 8:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** attachToWindow(Landroid/view/Window;)V */
    public static void attachToWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o1 = "AppCompat has already installed itself into the Window";
                    if (o0 != null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.Window) arg1).getCallback();
                    i2 = (o0 instanceof api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback ? 1 : 0);
                    if (i2 != 0) { block = 8; continue; }
                case 2:
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) o1).$init(self, o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback = o1;
                    ((api.android.view.Window) arg1).setCallback(o1);
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl.sWindowBackgroundStyleable;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, o2, o1);
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawableIfKnown(i1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.Window) arg1).setBackgroundDrawable(o1);
                case 4:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow = arg1;
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 33;
                    if (iA1 < i0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).setOnBackInvokedDispatcher(o2);
                case 7:
                    return;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o1);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** calculateNightMode()I */
    public static int calculateNightMode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    i1 = -100;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = api.androidx.appcompat.app.AppCompatDelegate.getDefaultNightMode();
                case 3:
                    return i0;
            }
        }
    }

    /** cleanupAutoManagers()V */
    public static void cleanupAutoManagers(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoTimeNightModeManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) o0).cleanup();
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoBatteryNightModeManager;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) o0).cleanup();
                case 4:
                    return;
            }
        }
    }

    /** createOverrideAppConfiguration(Landroid/content/Context;ILandroidx/core/os/LocaleListCompat;Landroid/content/res/Configuration;Z)Landroid/content/res/Configuration; */
    public static Object createOverrideAppConfiguration(Object self, Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object oA2 = null, oA5 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg2 == i0) { block = 5; continue; }
                case 2:
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 4:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    iA1 = ((api.android.content.res.Configuration) arg1).uiMode;
                    iA1 = iA1 & 48;
                    block = 7; continue;
                case 5:
                    iA1 = 32;
                    block = 7; continue;
                case 6:
                    iA1 = 16;
                case 7:
                    oA2 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) oA2).$init();
                    arg5 = 0;
                    oA5 = null;
                    ((api.android.content.res.Configuration) oA2).fontScale = Float.intBitsToFloat(arg5);
                    if (arg4 == null) { block = 9; continue; }
                case 8:
                    ((api.android.content.res.Configuration) oA2).setTo(arg4);
                case 9:
                    iA4 = ((api.android.content.res.Configuration) oA2).uiMode;
                    iA4 = iA4 & -49;
                    iA1 = iA1 | iA4;
                    ((api.android.content.res.Configuration) oA2).uiMode = iA1;
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).setConfigurationLocales(oA2, arg3);
                case 11:
                    return oA2;
            }
        }
    }

    /** createSubDecor()Landroid/view/ViewGroup; */
    public static Object createSubDecor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = api.androidx.appcompat.R$styleable.AppCompatTheme;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o1);
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowActionBar;
                    i1 = ((api.android.content.res.TypedArray) o0).hasValue(i1);
                    if (i1 == 0) { block = 36; continue; }
                case 1:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowNoTitle;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    i3 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).requestWindowFeature(i3);
                    block = 5; continue;
                case 3:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowActionBar;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 108;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).requestWindowFeature(i1);
                case 5:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowActionBarOverlay;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    i4 = 109;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).requestWindowFeature(i4);
                case 7:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowActionModeOverlay;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = 10;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).requestWindowFeature(i1);
                case 9:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_android_windowIsFloating;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mIsFloating = i1;
                    ((api.android.content.res.TypedArray) o0).recycle();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureWindow();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    ((api.android.view.Window) o0).getDecorView();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindowNoTitle;
                    i5 = 0;
                    o5 = null;
                    if (i1 != 0) { block = 23; continue; }
                case 10:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mIsFloating;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    i1 = api.androidx.appcompat.R$layout.abc_dialog_title_material;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o5);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar = i2;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar = i2;
                    block = 26; continue;
                case 12:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    if (i0 == 0) { block = 22; continue; }
                case 13:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i6 = api.androidx.appcompat.R$attr.actionBarTheme;
                    ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i6, o0, i3);
                    i1 = ((api.android.util.TypedValue) o0).resourceId;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i0 = ((api.android.util.TypedValue) o0).resourceId;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o1).$init(o3, i0);
                    block = 16; continue;
                case 15:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                case 16:
                    o0 = api.android.view.LayoutInflater.from(o1);
                    i1 = api.androidx.appcompat.R$layout.abc_screen_toolbar;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o5);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = api.androidx.appcompat.R$id.decor_content_parent;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.DecorContentParent.class);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent = o1;
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    ((api.androidx.appcompat.widget.DecorContentParent) o1).setWindowCallback(o3);
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    ((api.androidx.appcompat.widget.DecorContentParent) o1).initFeature(i4);
                case 18:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureProgress;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i3 = 2;
                    ((api.androidx.appcompat.widget.DecorContentParent) o1).initFeature(i3);
                case 20:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureIndeterminateProgress;
                    if (i1 == 0) { block = 26; continue; }
                case 21:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i3 = 5;
                    ((api.androidx.appcompat.widget.DecorContentParent) o1).initFeature(i3);
                    block = 26; continue;
                case 22:
                    o0 = o5;
                    block = 26; continue;
                case 23:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionMode;
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    i1 = api.androidx.appcompat.R$layout.abc_screen_simple_overlay_action_mode;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o5);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 26; continue;
                case 25:
                    i1 = api.androidx.appcompat.R$layout.abc_screen_simple;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o5);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                case 26:
                    if (o0 == null) { block = 35; continue; }
                case 27:
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl$3.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$3) o1).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o1 != null) { block = 29; continue; }
                case 28:
                    i1 = api.androidx.appcompat.R$id.title;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTitleView = o1;
                case 29:
                    api.androidx.appcompat.widget.ViewUtils.makeOptionalFitsSystemWindows(o0);
                    i1 = api.androidx.appcompat.R$id.action_bar_activity_content;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ContentFrameLayout.class);
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    i4 = 0x1020002;
                    o3 = ((api.android.view.Window) o3).findViewById(i4);
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    if (o3 == null) { block = 34; continue; }
                case 30:
                    i6 = ((api.android.view.ViewGroup) o3).getChildCount();
                    if (i6 <= 0) { block = 32; continue; }
                case 31:
                    o6 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    ((api.android.view.ViewGroup) o3).removeViewAt(i2);
                    ((api.android.view.ViewGroup) o1).addView(o6);
                    block = 30; continue;
                case 32:
                    i2 = -1;
                    ((api.android.view.View) o3).setId(i2);
                    ((api.android.view.View) o1).setId(i4);
                    i2 = (o3 instanceof api.android.widget.FrameLayout ? 1 : 0);
                    if (i2 == 0) { block = 34; continue; }
                case 33:
                    o3 = bridge.Runtime.cast(o3, api.android.widget.FrameLayout.class);
                    ((api.android.view.View) o3).setForeground(o5);
                case 34:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    ((api.android.view.Window) o2).setContentView(o0);
                    o2 = api.androidx.appcompat.app.AppCompatDelegateImpl$5.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$5) o2).$init(self);
                    ((api.androidx.appcompat.widget.ContentFrameLayout) o1).setAttachListener(o2);
                    return o0;
                case 35:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "AppCompat does not support the current theme features: { windowActionBar: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = ", windowActionBarOverlay: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = ", android:windowIsFloating: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mIsFloating;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = ", windowActionModeOverlay: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionMode;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = ", windowNoTitle: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindowNoTitle;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = " }";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 36:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You need to use a Theme.AppCompat theme (or descendant) with this activity.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** ensureSubDecor()V */
    public static void ensureSubDecor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecorInstalled;
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).createSubDecor();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor = o0;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getTitle();
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    if (i1 != 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.DecorContentParent) o1).setWindowTitle(o0);
                    block = 8; continue;
                case 4:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    ((api.androidx.appcompat.app.ActionBar) o1).setWindowTitle(o0);
                    block = 8; continue;
                case 6:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTitleView;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.android.widget.TextView) o1).setText(o0);
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyFixedSizeWindow();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onSubDecorInstalled(o0);
                    i0 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecorInstalled = i0;
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i0, i0);
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i1 != 0) { block = 12; continue; }
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).menu;
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    i0 = 108;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).invalidatePanelMenu(i0);
                case 12:
                    return;
            }
        }
    }

    /** ensureWindow()V */
    public static void ensureWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).attachToWindow(o0);
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "We have not been given a Window";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** generateConfigDelta(Landroid/content/res/Configuration;Landroid/content/res/Configuration;)Landroid/content/res/Configuration; */
    public static Object generateConfigDelta(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.android.content.res.Configuration) o0).fontScale = Float.intBitsToFloat(i1);
                    if (arg2 == null) { block = 41; continue; }
                case 1:
                    i1 = ((api.android.content.res.Configuration) arg1).diff(arg2);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 41; continue;
                case 3:
                    i1 = Float.floatToRawIntBits(((api.android.content.res.Configuration) arg1).fontScale);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Configuration) arg2).fontScale);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.content.res.Configuration) o0).fontScale = Float.intBitsToFloat(i2);
                case 5:
                    i1 = ((api.android.content.res.Configuration) arg1).mcc;
                    i2 = ((api.android.content.res.Configuration) arg2).mcc;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    ((api.android.content.res.Configuration) o0).mcc = i2;
                case 7:
                    i1 = ((api.android.content.res.Configuration) arg1).mnc;
                    i2 = ((api.android.content.res.Configuration) arg2).mnc;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    ((api.android.content.res.Configuration) o0).mnc = i2;
                case 9:
                    api.androidx.appcompat.app.AppCompatDelegateImpl$Api24Impl.generateConfigDelta_locale(arg1, arg2, o0);
                    i1 = ((api.android.content.res.Configuration) arg1).touchscreen;
                    i2 = ((api.android.content.res.Configuration) arg2).touchscreen;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    ((api.android.content.res.Configuration) o0).touchscreen = i2;
                case 11:
                    i1 = ((api.android.content.res.Configuration) arg1).keyboard;
                    i2 = ((api.android.content.res.Configuration) arg2).keyboard;
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    ((api.android.content.res.Configuration) o0).keyboard = i2;
                case 13:
                    i1 = ((api.android.content.res.Configuration) arg1).keyboardHidden;
                    i2 = ((api.android.content.res.Configuration) arg2).keyboardHidden;
                    if (i1 == i2) { block = 15; continue; }
                case 14:
                    ((api.android.content.res.Configuration) o0).keyboardHidden = i2;
                case 15:
                    i1 = ((api.android.content.res.Configuration) arg1).navigation;
                    i2 = ((api.android.content.res.Configuration) arg2).navigation;
                    if (i1 == i2) { block = 17; continue; }
                case 16:
                    ((api.android.content.res.Configuration) o0).navigation = i2;
                case 17:
                    i1 = ((api.android.content.res.Configuration) arg1).navigationHidden;
                    i2 = ((api.android.content.res.Configuration) arg2).navigationHidden;
                    if (i1 == i2) { block = 19; continue; }
                case 18:
                    ((api.android.content.res.Configuration) o0).navigationHidden = i2;
                case 19:
                    i1 = ((api.android.content.res.Configuration) arg1).orientation;
                    i2 = ((api.android.content.res.Configuration) arg2).orientation;
                    if (i1 == i2) { block = 21; continue; }
                case 20:
                    ((api.android.content.res.Configuration) o0).orientation = i2;
                case 21:
                    i1 = ((api.android.content.res.Configuration) arg1).screenLayout;
                    i1 = i1 & 15;
                    i2 = ((api.android.content.res.Configuration) arg2).screenLayout;
                    i3 = i2 & 15;
                    if (i1 == i3) { block = 23; continue; }
                case 22:
                    i1 = ((api.android.content.res.Configuration) o0).screenLayout;
                    i2 = i2 & 15;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).screenLayout = i1;
                case 23:
                    i1 = ((api.android.content.res.Configuration) arg1).screenLayout;
                    i1 = i1 & 192;
                    i2 = ((api.android.content.res.Configuration) arg2).screenLayout;
                    i3 = i2 & 192;
                    if (i1 == i3) { block = 25; continue; }
                case 24:
                    i1 = ((api.android.content.res.Configuration) o0).screenLayout;
                    i2 = i2 & 192;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).screenLayout = i1;
                case 25:
                    i1 = ((api.android.content.res.Configuration) arg1).screenLayout;
                    i1 = i1 & 48;
                    i2 = ((api.android.content.res.Configuration) arg2).screenLayout;
                    i3 = i2 & 48;
                    if (i1 == i3) { block = 27; continue; }
                case 26:
                    i1 = ((api.android.content.res.Configuration) o0).screenLayout;
                    i2 = i2 & 48;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).screenLayout = i1;
                case 27:
                    i1 = ((api.android.content.res.Configuration) arg1).screenLayout;
                    i1 = i1 & 768;
                    i2 = ((api.android.content.res.Configuration) arg2).screenLayout;
                    i3 = i2 & 768;
                    if (i1 == i3) { block = 29; continue; }
                case 28:
                    i1 = ((api.android.content.res.Configuration) o0).screenLayout;
                    i2 = i2 & 768;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).screenLayout = i1;
                case 29:
                    api.androidx.appcompat.app.AppCompatDelegateImpl$Api26Impl.generateConfigDelta_colorMode(arg1, arg2, o0);
                    i1 = ((api.android.content.res.Configuration) arg1).uiMode;
                    i1 = i1 & 15;
                    i2 = ((api.android.content.res.Configuration) arg2).uiMode;
                    i3 = i2 & 15;
                    if (i1 == i3) { block = 31; continue; }
                case 30:
                    i1 = ((api.android.content.res.Configuration) o0).uiMode;
                    i2 = i2 & 15;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).uiMode = i1;
                case 31:
                    i1 = ((api.android.content.res.Configuration) arg1).uiMode;
                    i1 = i1 & 48;
                    i2 = ((api.android.content.res.Configuration) arg2).uiMode;
                    i3 = i2 & 48;
                    if (i1 == i3) { block = 33; continue; }
                case 32:
                    i1 = ((api.android.content.res.Configuration) o0).uiMode;
                    i2 = i2 & 48;
                    i1 = i1 | i2;
                    ((api.android.content.res.Configuration) o0).uiMode = i1;
                case 33:
                    i1 = ((api.android.content.res.Configuration) arg1).screenWidthDp;
                    i2 = ((api.android.content.res.Configuration) arg2).screenWidthDp;
                    if (i1 == i2) { block = 35; continue; }
                case 34:
                    ((api.android.content.res.Configuration) o0).screenWidthDp = i2;
                case 35:
                    i1 = ((api.android.content.res.Configuration) arg1).screenHeightDp;
                    i2 = ((api.android.content.res.Configuration) arg2).screenHeightDp;
                    if (i1 == i2) { block = 37; continue; }
                case 36:
                    ((api.android.content.res.Configuration) o0).screenHeightDp = i2;
                case 37:
                    i1 = ((api.android.content.res.Configuration) arg1).smallestScreenWidthDp;
                    i2 = ((api.android.content.res.Configuration) arg2).smallestScreenWidthDp;
                    if (i1 == i2) { block = 39; continue; }
                case 38:
                    ((api.android.content.res.Configuration) o0).smallestScreenWidthDp = i2;
                case 39:
                    iA0 = ((api.android.content.res.Configuration) arg1).densityDpi;
                    iA1 = ((api.android.content.res.Configuration) arg2).densityDpi;
                    if (iA0 == iA1) { block = 41; continue; }
                case 40:
                    ((api.android.content.res.Configuration) o0).densityDpi = iA1;
                case 41:
                    return o0;
            }
        }
    }

    /** getActivityHandlesConfigChangesFlags(Landroid/content/Context;)I */
    public static int getActivityHandlesConfigChangesFlags(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActivityHandlesConfigFlagsChecked;
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i0 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    o0 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    try {
                        i2 = api.android.os.Build$VERSION.SDK_INT;
                        i3 = 29;
                        if (i2 < i3) { block = 6; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i2 = 0x100c0000;
                        block = 7; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        i2 = 0xc0000;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        o3 = api.android.content.ComponentName.$allocate();
                        o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                        o4 = ((api.java.lang.Object) o4).$getClass();
                        ((api.android.content.ComponentName) o3).$init$2(arg1, o4);
                        arg1 = ((api.android.content.pm.PackageManager) o0).getActivityInfo(o3, i2);
                        if (arg1 == null) { block = 11; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        iA1 = ((api.android.content.pm.ActivityInfo) arg1).configChanges;
                        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActivityHandlesConfigFlags = iA1;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    o0 = "AppCompatDelegate";
                    o2 = "Exception while getting ActivityInfo";
                    api.android.util.Log.d(o0, o2, arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActivityHandlesConfigFlags = i1;
                case 11:
                    iA1 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActivityHandlesConfigFlagsChecked = iA1;
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActivityHandlesConfigFlags;
                    return iA1;
            }
        }
    }

    /** getAutoBatteryNightModeManager(Landroid/content/Context;)Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public static Object getAutoBatteryNightModeManager(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoBatteryNightModeManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoBatteryNightModeManager) o0).$init(self, arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoBatteryNightModeManager = o0;
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoBatteryNightModeManager;
                    return arg1;
            }
        }
    }

    /** getAutoTimeNightModeManager(Landroid/content/Context;)Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public static Object getAutoTimeNightModeManager(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoTimeNightModeManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager.$allocate();
                    arg1 = api.androidx.appcompat.app.TwilightManager.getInstance(arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoTimeNightModeManager) o0).$init(self, arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoTimeNightModeManager = o0;
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAutoTimeNightModeManager;
                    return arg1;
            }
        }
    }

    /** initWindowDecorActionBar()V */
    public static void initWindowDecorActionBar(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    o1 = bridge.Runtime.cast(o1, api.android.app.Activity.class);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar;
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o0).$init(o1, i2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar = o0;
                    block = 7; continue;
                case 5:
                    i0 = (o0 instanceof api.android.app.Dialog ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.appcompat.app.WindowDecorActionBar.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    o1 = bridge.Runtime.cast(o1, api.android.app.Dialog.class);
                    ((api.androidx.appcompat.app.WindowDecorActionBar) o0).$init(o1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar = o0;
                case 7:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mEnableDefaultActionBarUp;
                    ((api.androidx.appcompat.app.ActionBar) o0).setDefaultDisplayHomeAsUpEnabled(i1);
                case 9:
                    return;
            }
        }
    }

    /** initializePanelContent(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;)Z */
    public static int initializePanelContent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).createdPanelView;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView = o0;
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanelMenuPresenterCallback;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback) o0).$init(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanelMenuPresenterCallback = o0;
                case 6:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanelMenuPresenterCallback;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).getListMenuView(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView = o0;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
            }
        }
    }

    /** initializePanelDecor(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;)Z */
    public static int initializePanelDecor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getActionBarThemedContext();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).setStyle(o0);
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView.$allocate();
        o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).listPresenterContext;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView) o0).$init(self, o1);
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView = o0;
        i0 = 81;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).gravity = i0;
        iA1 = 1;
        return iA1;
    }

    /** initializePanelMenu(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;)Z */
    public static int initializePanelMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i3 = 108;
                    if (i1 != i3) { block = 12; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o1 == null) { block = 12; continue; }
                case 3:
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    o3 = ((api.android.content.Context) o0).getTheme();
                    i4 = api.androidx.appcompat.R$attr.actionBarTheme;
                    ((api.android.content.res.Resources$Theme) o3).resolveAttribute(i4, o1, i2);
                    i4 = ((api.android.util.TypedValue) o1).resourceId;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.android.content.Context) o0).getResources();
                    o4 = ((api.android.content.res.Resources) o4).newTheme();
                    ((api.android.content.res.Resources$Theme) o4).setTo(o3);
                    i5 = ((api.android.util.TypedValue) o1).resourceId;
                    ((api.android.content.res.Resources$Theme) o4).applyStyle(i5, i2);
                    i5 = api.androidx.appcompat.R$attr.actionBarWidgetTheme;
                    ((api.android.content.res.Resources$Theme) o4).resolveAttribute(i5, o1, i2);
                    block = 6; continue;
                case 5:
                    i4 = api.androidx.appcompat.R$attr.actionBarWidgetTheme;
                    ((api.android.content.res.Resources$Theme) o3).resolveAttribute(i4, o1, i2);
                    i4 = 0;
                    o4 = null;
                case 6:
                    i5 = ((api.android.util.TypedValue) o1).resourceId;
                    if (i5 == 0) { block = 10; continue; }
                case 7:
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    o4 = ((api.android.content.Context) o0).getResources();
                    o4 = ((api.android.content.res.Resources) o4).newTheme();
                    ((api.android.content.res.Resources$Theme) o4).setTo(o3);
                case 9:
                    i1 = ((api.android.util.TypedValue) o1).resourceId;
                    ((api.android.content.res.Resources$Theme) o4).applyStyle(i1, i2);
                case 10:
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    o1 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o1).$init(o0, i3);
                    o0 = ((api.android.content.Context) o1).getTheme();
                    ((api.android.content.res.Resources$Theme) o0).setTo(o4);
                    o0 = o1;
                case 12:
                    o1 = api.androidx.appcompat.view.menu.MenuBuilder.$allocate();
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).$init(o0);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o1).setCallback(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).setMenu(o1);
                    return i2;
            }
        }
    }

    /** invalidatePanelMenu(I)V */
    public static void invalidatePanelMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuFeatures;
                    i1 = 1;
                    arg1 = i1 << arg1;
                    arg1 = arg1 | i0;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuFeatures = arg1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuPosted;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    oA1 = ((api.android.view.Window) oA1).getDecorView();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuRunnable;
                    api.androidx.core.view.ViewCompat.postOnAnimation(oA1, o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuPosted = i1;
                case 2:
                    return;
            }
        }
    }

    /** onKeyDownPanel(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDownPanel(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg2).getRepeatCount();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, i0);
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).isOpen;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(oA1, arg2);
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onKeyUpPanel(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUpPanel(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 1;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, i0);
                    if (arg1 != 0) { block = 11; continue; }
                case 3:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (oA1 == null) { block = 11; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.DecorContentParent) oA1).canShowOverflowMenu();
                    if (arg1 == 0) { block = 11; continue; }
                case 5:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA1 = api.android.view.ViewConfiguration.get(oA1);
                    arg1 = ((api.android.view.ViewConfiguration) oA1).hasPermanentMenuKey();
                    if (arg1 != 0) { block = 11; continue; }
                case 6:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    arg1 = ((api.androidx.appcompat.widget.DecorContentParent) oA1).isOverflowMenuShowing();
                    if (arg1 != 0) { block = 10; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (arg1 != 0) { block = 18; continue; }
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(o2, arg2);
                    if (arg1 == 0) { block = 18; continue; }
                case 9:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i0 = ((api.androidx.appcompat.widget.DecorContentParent) oA1).showOverflowMenu();
                    block = 20; continue;
                case 10:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i0 = ((api.androidx.appcompat.widget.DecorContentParent) oA1).hideOverflowMenu();
                    block = 20; continue;
                case 11:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).isOpen;
                    if (arg1 != 0) { block = 19; continue; }
                case 12:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).isHandled;
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).isPrepared;
                    if (arg1 == 0) { block = 18; continue; }
                case 15:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).refreshMenuContent;
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).isPrepared = i1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(o2, arg2);
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).openPanel(o2, arg2);
                    block = 20; continue;
                case 18:
                    i0 = i1;
                    block = 20; continue;
                case 19:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(o2, i0);
                    i0 = arg1;
                case 20:
                    if (i0 == 0) { block = 24; continue; }
                case 21:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA1 = ((api.android.content.Context) oA1).getApplicationContext();
                    arg2 = "audio";
                    oA1 = ((api.android.content.Context) oA1).getSystemService(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.media.AudioManager.class);
                    if (oA1 == null) { block = 23; continue; }
                case 22:
                    ((api.android.media.AudioManager) oA1).playSoundEffect(i1);
                    block = 24; continue;
                case 23:
                    oA1 = "AppCompatDelegate";
                    arg2 = "Couldn\'t get audio manager";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, arg2);
                case 24:
                    return i0;
            }
        }
    }

    /** openPanel(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;Landroid/view/KeyEvent;)V */
    public static void openPanel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isOpen;
                    if (i0 != 0) { block = 41; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 41; continue;
                case 3:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).screenLayout;
                    i0 = i0 & 15;
                    i1 = 4;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    i1 = 1;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    i0 = ((api.android.view.Window$Callback) o0).onMenuOpened(i2, o3);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(arg1, i1);
                    return;
                case 9:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o2 = "window";
                    o0 = ((api.android.content.Context) o0).getSystemService(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.view.WindowManager.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(arg1, arg2);
                    if (iA2 != 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    i2 = -2;
                    if (arg2 == null) { block = 20; continue; }
                case 14:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshDecorView;
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 20; continue;
                case 16:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).createdPanelView;
                    if (arg2 == null) { block = 36; continue; }
                case 17:
                    arg2 = ((api.android.view.View) arg2).getLayoutParams();
                    if (arg2 == null) { block = 36; continue; }
                case 18:
                    iA2 = ((api.android.view.ViewGroup$LayoutParams) arg2).width;
                    i3 = -1;
                    if (iA2 != i3) { block = 36; continue; }
                case 19:
                    i4 = i3;
                    block = 37; continue;
                case 20:
                    if (arg2 != null) { block = 24; continue; }
                case 21:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).initializePanelDecor(arg1);
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    if (arg2 != null) { block = 27; continue; }
                case 23:
                    return;
                case 24:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshDecorView;
                    if (i3 == 0) { block = 27; continue; }
                case 25:
                    iA2 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    if (iA2 <= 0) { block = 27; continue; }
                case 26:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    ((api.android.view.ViewGroup) arg2).removeAllViews();
                case 27:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).initializePanelContent(arg1);
                    if (iA2 == 0) { block = 40; continue; }
                case 28:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).hasPanelItems();
                    if (iA2 != 0) { block = 30; continue; }
                case 29:
                    block = 40; continue;
                case 30:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    arg2 = ((api.android.view.View) arg2).getLayoutParams();
                    if (arg2 != null) { block = 32; continue; }
                case 31:
                    arg2 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    ((api.android.view.ViewGroup$LayoutParams) arg2).$init(i2, i2);
                case 32:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).background;
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    ((api.android.view.View) o4).setBackgroundResource(i3);
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    o3 = ((api.android.view.View) o3).getParent();
                    i4 = (o3 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i4 == 0) { block = 34; continue; }
                case 33:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    ((api.android.view.ViewGroup) o3).removeView(o4);
                case 34:
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    ((api.android.view.ViewGroup) o3).addView(o4, arg2);
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    iA2 = ((api.android.view.View) arg2).hasFocus();
                    if (iA2 != 0) { block = 36; continue; }
                case 35:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView;
                    ((api.android.view.View) arg2).requestFocus();
                case 36:
                    i4 = i2;
                case 37:
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isHandled = iA2;
                    arg2 = api.android.view.WindowManager$LayoutParams.$allocate();
                    i6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).x;
                    i7 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).y;
                    i9 = 0x820000;
                    i10 = -3;
                    i5 = -2;
                    i8 = 1002;
                    o3 = arg2;
                    ((api.android.view.WindowManager$LayoutParams) o3).$init(i4, i5, i6, i7, i8, i9, i10);
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).gravity;
                    ((api.android.view.WindowManager$LayoutParams) arg2).gravity = i2;
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).windowAnimations;
                    ((api.android.view.WindowManager$LayoutParams) arg2).windowAnimations = i2;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    ((api.android.view.ViewManager) o0).addView(o2, arg2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isOpen = i1;
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    if (iA1 != 0) { block = 39; continue; }
                case 38:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateBackInvokedCallbackState();
                case 39:
                    return;
                case 40:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshDecorView = i1;
                case 41:
                    return;
            }
        }
    }

    /** performPanelShortcut(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;ILandroid/view/KeyEvent;I)Z */
    public static int performPanelShortcut(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg3).isSystem();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isPrepared;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(arg1, arg3);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).performShortcut(arg2, arg3, arg4);
                case 6:
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    arg2 = 1;
                    iA3 = arg4 & 1;
                    if (iA3 != 0) { block = 10; continue; }
                case 8:
                    arg3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (arg3 != null) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(arg1, arg2);
                case 10:
                    return i1;
            }
        }
    }

    /** preparePanel(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;Landroid/view/KeyEvent;)Z */
    public static int preparePanel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isPrepared;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    if (o0 == arg1) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(o0, i1);
                case 7:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    o3 = ((api.android.view.Window$Callback) o0).onCreatePanelView(i3);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).createdPanelView = o3;
                case 9:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    if (i3 == 0) { block = 13; continue; }
                case 10:
                    i4 = 108;
                    if (i3 != i4) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i3 = i1;
                    block = 14; continue;
                case 13:
                    i3 = i2;
                case 14:
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o4 == null) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.widget.DecorContentParent) o4).setMenuPrepared();
                case 17:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).createdPanelView;
                    if (o4 != null) { block = 51; continue; }
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    i4 = (o4 instanceof api.androidx.appcompat.app.ToolbarActionBar ? 1 : 0);
                    if (i4 != 0) { block = 51; continue; }
                case 20:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    i5 = 0;
                    o5 = null;
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    i6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshMenuContent;
                    if (i6 == 0) { block = 37; continue; }
                case 22:
                    if (o4 != null) { block = 26; continue; }
                case 23:
                    i4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).initializePanelMenu(arg1);
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    if (o4 != null) { block = 26; continue; }
                case 25:
                    return i1;
                case 26:
                    if (i3 == 0) { block = 31; continue; }
                case 27:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o4 == null) { block = 31; continue; }
                case 28:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMenuPresenterCallback;
                    if (o4 != null) { block = 30; continue; }
                case 29:
                    o4 = api.androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback) o4).$init(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMenuPresenterCallback = o4;
                case 30:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    o7 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMenuPresenterCallback;
                    ((api.androidx.appcompat.widget.DecorContentParent) o4).setMenu(o6, o7);
                case 31:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o4).stopDispatchingItemsChanged();
                    i4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    i4 = ((api.android.view.Window$Callback) o0).onCreatePanelMenu(i4, o6);
                    if (i4 != 0) { block = 36; continue; }
                case 32:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).setMenu(o5);
                    if (i3 == 0) { block = 35; continue; }
                case 33:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (arg1 == null) { block = 35; continue; }
                case 34:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMenuPresenterCallback;
                    ((api.androidx.appcompat.widget.DecorContentParent) arg1).setMenu(o5, arg2);
                case 35:
                    return i1;
                case 36:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshMenuContent = i1;
                case 37:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o4).stopDispatchingItemsChanged();
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).frozenActionViewState;
                    if (o4 == null) { block = 39; continue; }
                case 38:
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o6).restoreActionViewStates(o4);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).frozenActionViewState = o5;
                case 39:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).createdPanelView;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    i0 = ((api.android.view.Window$Callback) o0).onPreparePanel(i1, o4, o6);
                    if (i0 != 0) { block = 44; continue; }
                case 40:
                    if (i3 == 0) { block = 43; continue; }
                case 41:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (arg2 == null) { block = 43; continue; }
                case 42:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMenuPresenterCallback;
                    ((api.androidx.appcompat.widget.DecorContentParent) arg2).setMenu(o5, o0);
                case 43:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).startDispatchingItemsChanged();
                    return i1;
                case 44:
                    if (arg2 == null) { block = 46; continue; }
                case 45:
                    iA2 = ((api.android.view.KeyEvent) arg2).getDeviceId();
                    block = 47; continue;
                case 46:
                    iA2 = -1;
                case 47:
                    arg2 = api.android.view.KeyCharacterMap.load(iA2);
                    iA2 = ((api.android.view.KeyCharacterMap) arg2).getKeyboardType();
                    if (iA2 == i2) { block = 49; continue; }
                case 48:
                    iA2 = i2;
                    block = 50; continue;
                case 49:
                    iA2 = i1;
                case 50:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).qwertyMode = iA2;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).setQwertyMode(iA2);
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) arg2).startDispatchingItemsChanged();
                case 51:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isPrepared = i2;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isHandled = i1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel = arg1;
                    return i2;
            }
        }
    }

    /** reopenMenu(Z)V */
    public static void reopenMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 19; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.DecorContentParent) o0).canShowOverflowMenu();
                    if (i0 == 0) { block = 19; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = api.android.view.ViewConfiguration.get(o0);
                    i0 = ((api.android.view.ViewConfiguration) o0).hasPermanentMenuKey();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i0 = ((api.androidx.appcompat.widget.DecorContentParent) o0).isOverflowMenuShowPending();
                    if (i0 == 0) { block = 19; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    i3 = ((api.androidx.appcompat.widget.DecorContentParent) o3).isOverflowMenuShowing();
                    i4 = 108;
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    ((api.androidx.appcompat.widget.DecorContentParent) oA1).hideOverflowMenu();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (arg1 != 0) { block = 18; continue; }
                case 8:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i2, i1);
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).menu;
                    ((api.android.view.Window$Callback) o0).onPanelClosed(i4, oA1);
                    block = 18; continue;
                case 9:
                    if (o0 == null) { block = 18; continue; }
                case 10:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (arg1 != 0) { block = 18; continue; }
                case 11:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuPosted;
                    if (arg1 == 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuFeatures;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    oA1 = ((api.android.view.Window) oA1).getDecorView();
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuRunnable;
                    ((api.android.view.View) oA1).removeCallbacks(o3);
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuRunnable;
                    ((api.java.lang.Runnable) oA1).run();
                case 14:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i2, i1);
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).menu;
                    if (o1 == null) { block = 18; continue; }
                case 15:
                    i3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).refreshMenuContent;
                    if (i3 != 0) { block = 18; continue; }
                case 16:
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).createdPanelView;
                    i1 = ((api.android.view.Window$Callback) o0).onPreparePanel(i2, o3, o1);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).menu;
                    ((api.android.view.Window$Callback) o0).onMenuOpened(i4, oA1);
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    ((api.androidx.appcompat.widget.DecorContentParent) oA1).showOverflowMenu();
                case 18:
                    return;
                case 19:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i2, i1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).refreshDecorView = i1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(oA1, i2);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).openPanel(oA1, o0);
                    return;
            }
        }
    }

    /** sanitizeWindowFeatureId(I)I */
    public static int sanitizeWindowFeatureId(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    o1 = "AppCompatDelegate";
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.";
                    api.android.util.Log.i(o1, oA1);
                    arg1 = 108;
                    return arg1;
                case 2:
                    i0 = 9;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.";
                    api.android.util.Log.i(o1, oA1);
                    arg1 = 109;
                case 4:
                    return arg1;
            }
        }
    }

    /** shouldInheritContext(Landroid/view/ViewParent;)Z */
    public static int shouldInheritContext(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o1 = ((api.android.view.Window) o1).getDecorView();
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    if (arg1 == o1) { block = 10; continue; }
                case 6:
                    i2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i2 = ((api.android.view.View) o2).isAttachedToWindow();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = ((api.android.view.ViewParent) arg1).getParent();
                    block = 3; continue;
                case 10:
                    return i0;
            }
        }
    }

    /** throwFeatureRequestIfSubDecorInstalled()V */
    public static void throwFeatureRequestIfSubDecorInstalled(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecorInstalled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.util.AndroidRuntimeException.$allocate();
                    o1 = "Window feature must be requested before adding content";
                    ((api.android.util.AndroidRuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** tryUnwrapContext()Landroidx/appcompat/app/AppCompatActivity; */
    public static Object tryUnwrapContext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i2 = (o0 instanceof api.androidx.appcompat.app.AppCompatActivity ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.app.AppCompatActivity.class);
                    return o0;
                case 4:
                    i2 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.content.ContextWrapper.class);
                    o0 = ((api.android.content.ContextWrapper) o0).getBaseContext();
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** updateActivityConfiguration(Landroid/content/res/Configuration;)V */
    public static void updateActivityConfiguration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    i1 = (o0 instanceof api.androidx.lifecycle.LifecycleOwner ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleOwner.class);
                    o1 = ((api.androidx.lifecycle.LifecycleOwner) o1).getLifecycle();
                    o1 = ((api.androidx.lifecycle.Lifecycle) o1).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i1 = ((api.androidx.lifecycle.Lifecycle$State) o1).isAtLeast(o2);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    ((api.android.app.Activity) o0).onConfigurationChanged(arg1);
                    block = 6; continue;
                case 3:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mCreated;
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.android.app.Activity) o0).onConfigurationChanged(arg1);
                case 6:
                    return;
            }
        }
    }

    /** updateAppConfiguration(ILandroidx/core/os/LocaleListCompat;Z)Z */
    public static int updateAppConfiguration(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = arg1;
                    o3 = arg2;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).createOverrideAppConfiguration(o1, i2, o3, o4, i5);
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getActivityHandlesConfigChangesFlags(o1);
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mEffectiveConfiguration;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                case 2:
                    i3 = ((api.android.content.res.Configuration) o2).uiMode;
                    i3 = i3 & 48;
                    i4 = ((api.android.content.res.Configuration) o0).uiMode;
                    i4 = i4 & 48;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getConfigurationLocales(o2);
                    i5 = 0;
                    o5 = null;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    o6 = o5;
                    block = 5; continue;
                case 4:
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getConfigurationLocales(o0);
                case 5:
                    i7 = 0;
                    o7 = null;
                    if (i3 == i4) { block = 7; continue; }
                case 6:
                    i3 = 512;
                    block = 8; continue;
                case 7:
                    i3 = i7;
                case 8:
                    if (o6 == null) { block = 11; continue; }
                case 9:
                    i2 = ((api.androidx.core.os.LocaleListCompat) o2).$equals(o6);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    i3 = i3 | 8196;
                case 11:
                    i2 = ~i1;
                    i2 = i2 & i3;
                    i8 = 1;
                    if (i2 == 0) { block = 22; continue; }
                case 12:
                    if (arg3 == 0) { block = 22; continue; }
                case 13:
                    arg3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBaseContextAttached;
                    if (arg3 == 0) { block = 22; continue; }
                case 14:
                    arg3 = api.androidx.appcompat.app.AppCompatDelegateImpl.sCanReturnDifferentContext;
                    if (arg3 != 0) { block = 16; continue; }
                case 15:
                    arg3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mCreated;
                    if (arg3 == 0) { block = 22; continue; }
                case 16:
                    oA3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i2 = (oA3 instanceof api.android.app.Activity ? 1 : 0);
                    if (i2 == 0) { block = 22; continue; }
                case 17:
                    oA3 = bridge.Runtime.cast(oA3, api.android.app.Activity.class);
                    arg3 = ((api.android.app.Activity) oA3).isChild();
                    if (arg3 != 0) { block = 22; continue; }
                case 18:
                    arg3 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 31;
                    if (arg3 < i2) { block = 21; continue; }
                case 19:
                    arg3 = i3 & 8192;
                    if (arg3 == 0) { block = 21; continue; }
                case 20:
                    oA3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    oA3 = bridge.Runtime.cast(oA3, api.android.app.Activity.class);
                    oA3 = ((api.android.app.Activity) oA3).getWindow();
                    oA3 = ((api.android.view.Window) oA3).getDecorView();
                    i0 = ((api.android.content.res.Configuration) o0).getLayoutDirection();
                    ((api.android.view.View) oA3).setLayoutDirection(i0);
                case 21:
                    oA3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    oA3 = bridge.Runtime.cast(oA3, api.android.app.Activity.class);
                    api.androidx.core.app.ActivityCompat.recreate(oA3);
                    arg3 = i8;
                    block = 23; continue;
                case 22:
                    arg3 = i7;
                case 23:
                    if (arg3 != 0) { block = 28; continue; }
                case 24:
                    if (i3 == 0) { block = 28; continue; }
                case 25:
                    arg3 = i3 & i1;
                    if (arg3 != i3) { block = 27; continue; }
                case 26:
                    i7 = i8;
                case 27:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateResourcesConfiguration(i4, o6, i7, o5);
                    block = 29; continue;
                case 28:
                    i8 = arg3;
                case 29:
                    if (i8 == 0) { block = 35; continue; }
                case 30:
                    oA3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i0 = (oA3 instanceof api.androidx.appcompat.app.AppCompatActivity ? 1 : 0);
                    if (i0 == 0) { block = 35; continue; }
                case 31:
                    i0 = i3 & 512;
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.appcompat.app.AppCompatActivity.class);
                    ((api.androidx.appcompat.app.AppCompatActivity) oA3).onNightModeChanged(arg1);
                case 33:
                    arg1 = i3 & 4;
                    if (arg1 == 0) { block = 35; continue; }
                case 34:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.app.AppCompatActivity.class);
                    ((api.androidx.appcompat.app.AppCompatActivity) oA1).onLocalesChanged(arg2);
                case 35:
                    if (o6 == null) { block = 37; continue; }
                case 36:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA1 = ((api.android.content.Context) oA1).getResources();
                    oA1 = ((api.android.content.res.Resources) oA1).getConfiguration();
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getConfigurationLocales(oA1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).setDefaultLocalesForLocaleList(oA1);
                case 37:
                    return i8;
            }
        }
    }

    /** updateResourcesConfiguration(ILandroidx/core/os/LocaleListCompat;ZLandroid/content/res/Configuration;)V */
    public static void updateResourcesConfiguration(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = api.android.content.res.Configuration.$allocate();
                    o2 = ((api.android.content.res.Resources) o0).getConfiguration();
                    ((api.android.content.res.Configuration) o1).$init(o2);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.res.Configuration) o1).updateFrom(arg4);
                case 2:
                    arg4 = ((api.android.content.res.Resources) o0).getConfiguration();
                    iA4 = ((api.android.content.res.Configuration) arg4).uiMode;
                    iA4 = iA4 & -49;
                    arg1 = arg1 | iA4;
                    ((api.android.content.res.Configuration) o1).uiMode = arg1;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).setConfigurationLocales(o1, arg2);
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.content.res.Resources) o0).updateConfiguration(o1, oA1);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mThemeResId;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    ((api.android.content.Context) arg2).setTheme(arg1);
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    oA1 = ((api.android.content.Context) oA1).getTheme();
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mThemeResId;
                    iA4 = 1;
                    ((api.android.content.res.Resources$Theme) oA1).applyStyle(iA2, iA4);
                case 6:
                    if (arg3 == 0) { block = 9; continue; }
                case 7:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    arg1 = (oA1 instanceof api.android.app.Activity ? 1 : 0);
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateActivityConfiguration(o1);
                case 9:
                    return;
            }
        }
    }

    /** updateStatusGuardColor(Landroid/view/View;)V */
    public static void updateStatusGuardColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getWindowSystemUiVisibility(arg1);
                    i0 = i0 & 8192;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i1 = api.androidx.appcompat.R$color.abc_decor_view_status_guard_light;
                    i0 = api.androidx.core.content.ContextCompat.getColor(o0, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i1 = api.androidx.appcompat.R$color.abc_decor_view_status_guard;
                    i0 = api.androidx.core.content.ContextCompat.getColor(o0, i1);
                case 3:
                    ((api.android.view.View) arg1).setBackgroundColor(i0);
                    return;
            }
        }
    }

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addContentView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
        i1 = 0x1020002;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        ((api.android.view.ViewGroup) o0).addView(arg1, arg2);
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
        arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        arg2 = ((api.android.view.Window) arg2).getCallback();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) arg1).bypassOnContentChanged(arg2);
        return;
    }

    /** applyAppLocales()Z */
    public static int applyAppLocales(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    i0 = api.androidx.appcompat.app.AppCompatDelegate.isAutoStorageOptedIn(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.getRequestedAppLocales();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.getRequestedAppLocales();
                    o1 = api.androidx.appcompat.app.AppCompatDelegate.getStoredAppLocales();
                    i0 = ((api.androidx.core.os.LocaleListCompat) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    ((api.androidx.appcompat.app.AppCompatDelegate) self).asyncExecuteSyncRequestedAndStoredLocales(o0);
                case 4:
                    i0 = 1;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(i0);
                    return i0;
            }
        }
    }

    /** applyDayNight()Z */
    public static int applyDayNight(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(i0);
        return i0;
    }

    /** attachBaseContext2(Landroid/content/Context;)Landroid/content/Context; */
    public static Object attachBaseContext2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBaseContextAttached = i0;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).calculateNightMode();
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mapNightMode(arg1, i0);
                    i1 = api.androidx.appcompat.app.AppCompatDelegate.isAutoStorageOptedIn(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.app.AppCompatDelegate.syncRequestedAndStoredLocales(arg1);
                case 2:
                    o7 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).calculateApplicationLocales(arg1);
                    i1 = (arg1 instanceof api.android.view.ContextThemeWrapper ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    i3 = i0;
                    o4 = o7;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).createOverrideAppConfiguration(o2, i3, o4, o5, i6);
                case 4:
                    try {
                        o2 = arg1;
                        o2 = bridge.Runtime.cast(o2, api.android.view.ContextThemeWrapper.class);
                        ((api.android.view.ContextThemeWrapper) o2).applyOverrideConfiguration(o1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    i1 = (arg1 instanceof api.androidx.appcompat.view.ContextThemeWrapper ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    i3 = i0;
                    o4 = o7;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).createOverrideAppConfiguration(o2, i3, o4, o5, i6);
                case 8:
                    try {
                        o2 = arg1;
                        o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.view.ContextThemeWrapper.class);
                        ((api.androidx.appcompat.view.ContextThemeWrapper) o2).applyOverrideConfiguration(o1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    i1 = api.androidx.appcompat.app.AppCompatDelegateImpl.sCanReturnDifferentContext;
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) self).$parent$attachBaseContext2(arg1);
                    return arg1;
                case 12:
                    o1 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) o1).$init();
                    i2 = -1;
                    ((api.android.content.res.Configuration) o1).uiMode = i2;
                    i2 = 0;
                    o2 = null;
                    ((api.android.content.res.Configuration) o1).fontScale = Float.intBitsToFloat(i2);
                    o1 = ((api.android.content.Context) arg1).createConfigurationContext(o1);
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                    o2 = ((api.android.content.Context) arg1).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                    i3 = ((api.android.content.res.Configuration) o2).uiMode;
                    ((api.android.content.res.Configuration) o1).uiMode = i3;
                    i3 = ((api.android.content.res.Configuration) o1).$equals(o2);
                    if (i3 != 0) { block = 15; continue; }
                case 13:
                    o1 = api.androidx.appcompat.app.AppCompatDelegateImpl.generateConfigDelta(o1, o2);
                case 14:
                    o5 = o1;
                    block = 16; continue;
                case 15:
                    i1 = 0;
                    o1 = null;
                    block = 14; continue;
                case 16:
                    i6 = 1;
                    o1 = self;
                    o2 = arg1;
                    i3 = i0;
                    o4 = o7;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) o1).createOverrideAppConfiguration(o2, i3, o4, o5, i6);
                    o1 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    i2 = api.androidx.appcompat.R$style.Theme_AppCompat_Empty;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o1).$init(arg1, i2);
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o1).applyOverrideConfiguration(o0);
                case 17:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getTheme();
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    arg1 = ((api.androidx.appcompat.view.ContextThemeWrapper) o1).getTheme();
                    api.androidx.core.content.res.ResourcesCompat$ThemeCompat.rebase(arg1);
                case 20:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) self).$parent$attachBaseContext2(o1);
                    return arg1;
            }
        }
    }

    /** calculateApplicationLocales(Landroid/content/Context;)Landroidx/core/os/LocaleListCompat; */
    public static Object calculateApplicationLocales(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.getRequestedAppLocales();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getConfigurationLocales(arg1);
                    o0 = api.androidx.appcompat.app.LocaleOverlayHelper.combineLocalesIfOverlayExists(o0, arg1);
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    return arg1;
            }
        }
    }

    /** callOnPanelClosed(ILandroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;Landroid/view/Menu;)V */
    public static void callOnPanelClosed(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 7; continue; }
                case 1:
                    if (arg2 != null) { block = 5; continue; }
                case 2:
                    if (arg1 < 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanels;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 5; continue; }
                case 4:
                    arg2 = ((Object[]) o0)[arg1];
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg2).menu;
                case 7:
                    if (arg2 == null) { block = 10; continue; }
                case 8:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg2).isOpen;
                    if (iA2 != 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (iA2 != 0) { block = 12; continue; }
                case 11:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o0 = ((api.android.view.Window) o0).getCallback();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) arg2).bypassOnPanelClosed(o0, arg1, arg3);
                case 12:
                    return;
            }
        }
    }

    /** checkCloseActionMenu(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void checkCloseActionMenu(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mClosingActionMenu;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mClosingActionMenu = i0;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    ((api.androidx.appcompat.widget.DecorContentParent) o0).dismissPopups();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = 108;
                    ((api.android.view.Window$Callback) o0).onPanelClosed(i1, arg1);
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mClosingActionMenu = iA1;
                    return;
            }
        }
    }

    /** closePanel(I)V */
    public static void closePanel(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = 1;
        oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, i0);
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(oA1, i0);
        return;
    }

    /** closePanel(Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState;Z)V */
    public static void closePanel$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.DecorContentParent) o0).isOverflowMenuShowing();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).menu;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).checkCloseActionMenu(arg1);
                    return;
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = "window";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.WindowManager.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isOpen;
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).decorView;
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    ((api.android.view.ViewManager) o0).removeView(o2);
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).callOnPanelClosed(arg2, arg1, o1);
                case 10:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isPrepared = arg2;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isHandled = arg2;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).isOpen = arg2;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).shownPanelView = o1;
                    arg2 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).refreshDecorView = arg2;
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel;
                    if (oA2 != arg1) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel = o1;
                case 12:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateBackInvokedCallbackState();
                case 14:
                    return;
            }
        }
    }

    /** createView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object createView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatViewInflater;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = api.androidx.appcompat.R$styleable.AppCompatTheme;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o1);
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTheme_viewInflaterClass;
                    o1 = ((api.android.content.res.TypedArray) o0).getString(i1);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.$allocate();
                    ((api.androidx.appcompat.app.AppCompatViewInflater) o0).$init();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatViewInflater = o0;
                    block = 6; continue;
                case 3:
                    try {
                        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                        o0 = ((api.android.content.Context) o0).getClassLoader();
                        o0 = ((api.java.lang.ClassLoader) o0).loadClass(o1);
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getDeclaredConstructor(o2);
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o2);
                        o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.app.AppCompatViewInflater.class);
                        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatViewInflater = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to instantiate custom view inflater ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ". Falling back to default.";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "AppCompatDelegate";
                    api.android.util.Log.i(o2, o1, o0);
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.$allocate();
                    ((api.androidx.appcompat.app.AppCompatViewInflater) o0).$init();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatViewInflater = o0;
                case 6:
                    i7 = api.androidx.appcompat.app.AppCompatDelegateImpl.IS_PRE_LOLLIPOP;
                    i0 = 0;
                    o0 = null;
                    if (i7 == 0) { block = 15; continue; }
                case 7:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLayoutIncludeDetector;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.androidx.appcompat.app.LayoutIncludeDetector.$allocate();
                    ((api.androidx.appcompat.app.LayoutIncludeDetector) o1).$init();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLayoutIncludeDetector = o1;
                case 9:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLayoutIncludeDetector;
                    i1 = ((api.androidx.appcompat.app.LayoutIncludeDetector) o1).detect(arg4);
                    i2 = 1;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i6 = i2;
                    block = 16; continue;
                case 11:
                    i1 = (arg4 instanceof api.org.xmlpull.v1.XmlPullParser ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = arg4;
                    o1 = bridge.Runtime.cast(o1, api.org.xmlpull.v1.XmlPullParser.class);
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) o1).getDepth();
                    if (i1 <= i2) { block = 15; continue; }
                case 13:
                    i0 = i2;
                    block = 15; continue;
                case 14:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewParent.class);
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).shouldInheritContext(o0);
                case 15:
                    i6 = i0;
                case 16:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatViewInflater;
                    i8 = 1;
                    i9 = api.androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) o1).createView(o2, o3, o4, o5, i6, i7, i8, i9);
                    return arg1;
            }
        }
    }

    /** dismissPopups()V */
    public static void dismissPopups(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.DecorContentParent) o0).dismissPopups();
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mShowActionModePopup;
                    ((api.android.view.View) o0).removeCallbacks(o1);
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    i0 = ((api.android.widget.PopupWindow) o0).isShowing();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    try {
                        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                        ((api.android.widget.PopupWindow) o0).dismiss();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup = o0;
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).endOnGoingFadeAnimation();
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i0, i0);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).menu;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).close();
                case 9:
                    return;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.androidx.core.view.KeyEventDispatcher$Component ? 1 : 0);
                    i2 = 1;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = (o0 instanceof api.androidx.appcompat.app.AppCompatDialog ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = api.androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(o0, arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i1 = 82;
                    if (i0 != i1) { block = 8; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o1 = ((api.android.view.Window) o1).getCallback();
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) o0).bypassDispatchKeyEvent(o1, arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i1 = ((api.android.view.KeyEvent) arg1).getAction();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onKeyDown(i0, arg1);
                    block = 11; continue;
                case 10:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onKeyUp(i0, arg1);
                case 11:
                    return iA1;
            }
        }
    }

    /** doInvalidatePanelMenu(I)V */
    public static void doInvalidatePanelMenu(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, i0);
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).menu;
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o3).saveActionViewStates(o2);
                    i3 = ((api.android.os.BaseBundle) o2).size();
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).frozenActionViewState = o2;
                case 3:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o2).stopDispatchingItemsChanged();
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).menu;
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o2).clear();
                case 4:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).refreshMenuContent = i0;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o1).refreshDecorView = i0;
                    i0 = 108;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    if (arg1 != 0) { block = 9; continue; }
                case 6:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (oA1 == null) { block = 9; continue; }
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, arg1);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).isPrepared = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(o0, oA1);
                case 9:
                    return;
            }
        }
    }

    /** endOnGoingFadeAnimation()V */
    public static void endOnGoingFadeAnimation(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFadeAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) o0).cancel();
                case 2:
                    return;
            }
        }
    }

    /** findMenuPanel(Landroid/view/Menu;)Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState; */
    public static Object findMenuPanel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanels;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    if (i1 >= i2) { block = 8; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i1];
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o3).menu;
                    if (o4 != arg1) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findViewById(I)Landroid/view/View; */
    public static Object findViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        oA1 = ((api.android.view.Window) o0).findViewById(arg1);
        return oA1;
    }

    /** getActionBarThemedContext()Landroid/content/Context; */
    public static Object getActionBarThemedContext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ActionBar) o0).getThemedContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                case 5:
                    return o0;
            }
        }
    }

    /** getAutoTimeNightModeManager()Landroidx/appcompat/app/AppCompatDelegateImpl$AutoNightModeManager; */
    public static Object getAutoTimeNightModeManager$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getAutoTimeNightModeManager(o0);
        return o0;
    }

    /** getConfigurationLocales(Landroid/content/res/Configuration;)Landroidx/core/os/LocaleListCompat; */
    public static Object getConfigurationLocales(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.appcompat.app.AppCompatDelegateImpl$Api24Impl.getLocales(arg1);
        return arg1;
    }

    /** getContextForDelegate()Landroid/content/Context; */
    public static Object getContextForDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
        return o0;
    }

    /** getDrawerToggleDelegate()Landroidx/appcompat/app/ActionBarDrawerToggle$Delegate; */
    public static Object getDrawerToggleDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$ActionBarDrawableToggleImpl.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionBarDrawableToggleImpl) o0).$init(self);
        return o0;
    }

    /** getLocalNightMode()I */
    public static int getLocalNightMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
        return i0;
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mMenuInflater;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).initWindowDecorActionBar();
                    o0 = api.androidx.appcompat.view.SupportMenuInflater.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.app.ActionBar) o1).getThemedContext();
                    block = 4; continue;
                case 3:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                case 4:
                    ((api.androidx.appcompat.view.SupportMenuInflater) o0).$init(o1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mMenuInflater = o0;
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mMenuInflater;
                    return o0;
            }
        }
    }

    /** getPanelState(IZ)Landroidx/appcompat/app/AppCompatDelegateImpl$PanelFeatureState; */
    public static Object getPanelState(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanels;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (i0 > arg1) { block = 5; continue; }
                case 2:
                    i0 = arg1 + 1;
                    o0 = new api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[i0];
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(oA2);
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(oA2, i2, o0, i2, i1);
                case 4:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPanels = o0;
                    oA2 = o0;
                case 5:
                    o0 = ((Object[]) oA2)[arg1];
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).$init(arg1);
                    ((Object[]) oA2)[arg1] = o0;
                case 7:
                    return o0;
            }
        }
    }

    /** getSubDecor()Landroid/view/ViewGroup; */
    public static Object getSubDecor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
        return o0;
    }

    /** getSupportActionBar()Landroidx/appcompat/app/ActionBar; */
    public static Object getSupportActionBar(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).initWindowDecorActionBar();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    o0 = ((api.android.app.Activity) o0).getTitle();
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTitle;
                    return o0;
            }
        }
    }

    /** getWindowCallback()Landroid/view/Window$Callback; */
    public static Object getWindowCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        o0 = ((api.android.view.Window) o0).getCallback();
        return o0;
    }

    /** hasWindowFeature(I)Z */
    public static int hasWindowFeature(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).sanitizeWindowFeatureId(arg1);
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 11; continue; }
                case 2:
                    i2 = 5;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i2 = 10;
                    if (i0 == i2) { block = 9; continue; }
                case 4:
                    i2 = 108;
                    if (i0 == i2) { block = 8; continue; }
                case 5:
                    i2 = 109;
                    if (i0 == i2) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar;
                    block = 13; continue;
                case 8:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    block = 13; continue;
                case 9:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionMode;
                    block = 13; continue;
                case 10:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureIndeterminateProgress;
                    block = 13; continue;
                case 11:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureProgress;
                    block = 13; continue;
                case 12:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindowNoTitle;
                case 13:
                    if (i0 != 0) { block = 17; continue; }
                case 14:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    arg1 = ((api.android.view.Window) o0).hasFeature(arg1);
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = 0;
                    o1 = null;
                case 17:
                    return i1;
            }
        }
    }

    /** installViewFactory()V */
    public static void installViewFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = ((api.android.view.LayoutInflater) o0).getFactory();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.LayoutInflaterCompat.setFactory2(o0, self);
                    block = 4; continue;
                case 2:
                    o0 = ((api.android.view.LayoutInflater) o0).getFactory2();
                    i0 = (o0 instanceof api.androidx.appcompat.app.AppCompatDelegateImpl ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "AppCompatDelegate";
                    o1 = "The Activity\'s LayoutInflater already has a Factory installed so we can not install AppCompat\'s";
                    api.android.util.Log.i(o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** invalidateOptionsMenu()V */
    public static void invalidateOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    i0 = ((api.androidx.appcompat.app.ActionBar) o0).invalidateOptionsMenu();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).invalidatePanelMenu(i0);
                case 4:
                    return;
            }
        }
    }

    /** isHandleNativeActionModesEnabled()Z */
    public static int isHandleNativeActionModesEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHandleNativeActionModes;
        return i0;
    }

    /** mapNightMode(Landroid/content/Context;I)I */
    public static int mapNightMode(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -100;
                    i1 = -1;
                    if (arg2 == i0) { block = 12; continue; }
                case 1:
                    if (arg2 == i1) { block = 11; continue; }
                case 2:
                    if (arg2 == 0) { block = 8; continue; }
                case 3:
                    i0 = 1;
                    if (arg2 == i0) { block = 11; continue; }
                case 4:
                    i0 = 2;
                    if (arg2 == i0) { block = 11; continue; }
                case 5:
                    i0 = 3;
                    if (arg2 != i0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getAutoBatteryNightModeManager(arg1);
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) arg1).getApplyableNightMode();
                    return iA1;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 8:
                    oA2 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = "uimode";
                    oA2 = ((api.android.content.Context) oA2).getSystemService(o0);
                    oA2 = bridge.Runtime.cast(oA2, api.android.app.UiModeManager.class);
                    arg2 = ((api.android.app.UiModeManager) oA2).getNightMode();
                    if (arg2 != 0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getAutoTimeNightModeManager(arg1);
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager) arg1).getApplyableNightMode();
                    return iA1;
                case 11:
                    return arg2;
                case 12:
                    return i1;
            }
        }
    }

    /** onBackPressed()Z */
    public static int onBackPressed(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLongPressBackDown;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLongPressBackDown = i1;
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i1, i1);
                    i3 = 1;
                    if (o2 == null) { block = 5; continue; }
                case 1:
                    i4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o2).isOpen;
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(o2, i3);
                case 4:
                    return i3;
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.view.ActionMode) o0).finish();
                    return i3;
                case 7:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    i0 = ((api.androidx.appcompat.app.ActionBar) o0).collapseActionView();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return i3;
                case 10:
                    return i1;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecorInstalled;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.ActionBar) o0).onConfigurationChanged(arg1);
                case 4:
                    arg1 = api.androidx.appcompat.widget.AppCompatDrawableManager.get();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager) arg1).onConfigurationChanged(o0);
                    arg1 = api.android.content.res.Configuration.$allocate();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    ((api.android.content.res.Configuration) arg1).$init(o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mEffectiveConfiguration = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(iA1, iA1);
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBaseContextAttached = iA1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(i0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureWindow();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 1:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                        o0 = api.androidx.core.app.NavUtils.getParentActivityName(o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mEnableDefaultActionBarUp = iA1;
                    block = 8; continue;
                case 7:
                    ((api.androidx.appcompat.app.ActionBar) o0).setDefaultDisplayHomeAsUpEnabled(iA1);
                case 8:
                    api.androidx.appcompat.app.AppCompatDelegate.addActiveDelegate(self);
                case 9:
                    o0 = api.android.content.res.Configuration.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                    ((api.android.content.res.Configuration) o0).$init(o1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mEffectiveConfiguration = o0;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mCreated = iA1;
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).createView(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object onCreateView$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onCreateView(o0, arg1, arg2, arg3);
        return arg1;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i0 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.app.AppCompatDelegate.removeActivityDelegate(self);
                case 2:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuPosted;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mInvalidatePanelMenuRunnable;
                    ((api.android.view.View) o0).removeCallbacks(o1);
                case 4:
                    i0 = 1;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed = i0;
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    i1 = -100;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    i0 = ((api.android.app.Activity) o0).isChangingConfigurations();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.androidx.collection.SimpleArrayMap) o0).put(o1, o2);
                    block = 9; continue;
                case 8:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.sLocalNightModes;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.androidx.collection.SimpleArrayMap) o0).remove(o1);
                case 9:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.app.ActionBar) o0).onDestroy();
                case 11:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).cleanupAutoManagers();
                    return;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 82;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onKeyDownPanel(i2, arg2);
                    return i1;
                case 4:
                    arg1 = ((api.android.view.KeyEvent) arg2).getFlags();
                    arg1 = arg1 & 128;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i2;
                case 7:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLongPressBackDown = i1;
                case 8:
                    return i2;
            }
        }
    }

    /** onKeyShortcut(ILandroid/view/KeyEvent;)Z */
    public static int onKeyShortcut(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.app.ActionBar) o0).onKeyShortcut(arg1, arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel;
                    if (oA1 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).performPanelShortcut(oA1, i0, arg2, i1);
                    if (arg1 == 0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel;
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).isHandled = i1;
                case 7:
                    return i1;
                case 8:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mPreparedPanel;
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 11; continue; }
                case 9:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i0, i1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).preparePanel(oA1, arg2);
                    i2 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    iA2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).performPanelShortcut(oA1, i2, arg2, i1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).isPrepared = i0;
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    return i0;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 82;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onKeyUpPanel(i2, arg2);
                    return i1;
                case 4:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).onBackPressed();
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    return i2;
            }
        }
    }

    /** onMenuItemSelected(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getWindowCallback();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.appcompat.view.menu.MenuBuilder) arg1).getRootMenu();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).findMenuPanel(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) arg1).featureId;
                    iA1 = ((api.android.view.Window$Callback) o0).onMenuItemSelected(iA1, arg2);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onMenuModeChange(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void onMenuModeChange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).reopenMenu(iA1);
        return;
    }

    /** onMenuOpened(I)V */
    public static void onMenuOpened(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 108;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.app.ActionBar) oA1).dispatchMenuVisibilityChanged(i0);
                case 3:
                    return;
            }
        }
    }

    /** onPanelClosed(I)V */
    public static void onPanelClosed(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 108;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (oA1 == null) { block = 6; continue; }
                case 2:
                    ((api.androidx.appcompat.app.ActionBar) oA1).dispatchMenuVisibilityChanged(i1);
                    block = 6; continue;
                case 3:
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    i0 = 1;
                    oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(arg1, i0);
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) oA1).isOpen;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).closePanel(oA1, i1);
                case 6:
                    return;
            }
        }
    }

    /** onPostCreate(Landroid/os/Bundle;)V */
    public static void onPostCreate(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        return;
    }

    /** onPostResume()V */
    public static void onPostResume(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.androidx.appcompat.app.ActionBar) o0).setShowHideAnimationEnabled(i1);
                case 2:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyApplicationSpecificConfig(i0, i1);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.app.ActionBar) o0).setShowHideAnimationEnabled(i1);
                case 2:
                    return;
            }
        }
    }

    /** onSubDecorInstalled(Landroid/view/ViewGroup;)V */
    public static void onSubDecorInstalled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** peekSupportActionBar()Landroidx/appcompat/app/ActionBar; */
    public static Object peekSupportActionBar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar;
        return o0;
    }

    /** requestWindowFeature(I)Z */
    public static int requestWindowFeature(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).sanitizeWindowFeatureId(arg1);
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindowNoTitle;
                    i1 = 0;
                    o1 = null;
                    i2 = 108;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 != i2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar;
                    i3 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    if (arg1 != i3) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar = i1;
                case 6:
                    if (arg1 == i3) { block = 18; continue; }
                case 7:
                    i0 = 2;
                    if (arg1 == i0) { block = 17; continue; }
                case 8:
                    i0 = 5;
                    if (arg1 == i0) { block = 16; continue; }
                case 9:
                    i0 = 10;
                    if (arg1 == i0) { block = 15; continue; }
                case 10:
                    if (arg1 == i2) { block = 14; continue; }
                case 11:
                    i0 = 109;
                    if (arg1 == i0) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    arg1 = ((api.android.view.Window) o0).requestFeature(arg1);
                    return arg1;
                case 13:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionBar = i3;
                    return i3;
                case 14:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHasActionBar = i3;
                    return i3;
                case 15:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionMode = i3;
                    return i3;
                case 16:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureIndeterminateProgress = i3;
                    return i3;
                case 17:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFeatureProgress = i3;
                    return i3;
                case 18:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).throwFeatureRequestIfSubDecorInstalled();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindowNoTitle = i3;
                    return i3;
            }
        }
    }

    /** setConfigurationLocales(Landroid/content/res/Configuration;Landroidx/core/os/LocaleListCompat;)V */
    public static void setConfigurationLocales(Object self, Object arg1, Object arg2) throws Throwable {
        api.androidx.appcompat.app.AppCompatDelegateImpl$Api24Impl.setLocales(arg1, arg2);
        return;
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
        i1 = 0x1020002;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        ((api.android.view.ViewGroup) o0).removeAllViews();
        o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
        o1 = api.android.view.LayoutInflater.from(o1);
        ((api.android.view.LayoutInflater) o1).inflate(arg1, o0);
        oA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        o0 = ((api.android.view.Window) o0).getCallback();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) oA1).bypassOnContentChanged(o0);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
        i1 = 0x1020002;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        ((api.android.view.ViewGroup) o0).removeAllViews();
        ((api.android.view.ViewGroup) o0).addView(arg1);
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        o0 = ((api.android.view.Window) o0).getCallback();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) arg1).bypassOnContentChanged(o0);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).ensureSubDecor();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
        i1 = 0x1020002;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
        ((api.android.view.ViewGroup) o0).removeAllViews();
        ((api.android.view.ViewGroup) o0).addView(arg1, arg2);
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
        arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
        arg2 = ((api.android.view.Window) arg2).getCallback();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) arg1).bypassOnContentChanged(arg2);
        return;
    }

    /** setDefaultLocalesForLocaleList(Landroidx/core/os/LocaleListCompat;)V */
    public static void setDefaultLocalesForLocaleList(Object self, Object arg1) throws Throwable {
        api.androidx.appcompat.app.AppCompatDelegateImpl$Api24Impl.setDefaultLocales(arg1);
        return;
    }

    /** setHandleNativeActionModesEnabled(Z)V */
    public static void setHandleNativeActionModesEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHandleNativeActionModes = arg1;
        return;
    }

    /** setLocalNightMode(I)V */
    public static void setLocalNightMode(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mLocalNightMode = arg1;
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBaseContextAttached;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).applyDayNight();
                case 3:
                    return;
            }
        }
    }

    /** setOnBackInvokedDispatcher(Landroid/window/OnBackInvokedDispatcher;)V */
    public static void setOnBackInvokedDispatcher(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegate) self).$parent$setOnBackInvokedDispatcher(arg1);
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    api.androidx.appcompat.app.AppCompatDelegateImpl$Api33Impl.unregisterOnBackInvokedCallback(o0, o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback = o0;
                case 3:
                    if (arg1 != null) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i1 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    arg1 = api.androidx.appcompat.app.AppCompatDelegateImpl$Api33Impl.getOnBackInvokedDispatcher(arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher = arg1;
                    block = 8; continue;
                case 7:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher = arg1;
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateBackInvokedCallbackState();
                    return;
            }
        }
    }

    /** setSupportActionBar(Landroidx/appcompat/widget/Toolbar;)V */
    public static void setSupportActionBar(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mHost;
                    i0 = (o0 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    i1 = (o0 instanceof api.androidx.appcompat.app.WindowDecorActionBar ? 1 : 0);
                    if (i1 != 0) { block = 9; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mMenuInflater = o1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.app.ActionBar) o0).onDestroy();
                case 5:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar = o1;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.appcompat.app.ToolbarActionBar.$allocate();
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getTitle();
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
                    ((api.androidx.appcompat.app.ToolbarActionBar) o0).$init(arg1, o1, o2);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionBar = o0;
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
                    o0 = ((api.androidx.appcompat.app.ToolbarActionBar) o0).mMenuCallback;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) o1).setActionBarCallback(o0);
                    i0 = 1;
                    ((api.androidx.appcompat.widget.Toolbar) arg1).setBackInvokedCallbackEnabled(i0);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatWindowCallback;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) arg1).setActionBarCallback(o1);
                case 8:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).invalidateOptionsMenu();
                    return;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setTheme(I)V */
    public static void setTheme(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mThemeResId = arg1;
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTitle = arg1;
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDecorContentParent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.DecorContentParent) o0).setWindowTitle(arg1);
                    block = 6; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).peekSupportActionBar();
                    ((api.androidx.appcompat.app.ActionBar) o0).setWindowTitle(arg1);
                    block = 6; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTitleView;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 6:
                    return;
            }
        }
    }

    /** shouldAnimateActionModeView()Z */
    public static int shouldAnimateActionModeView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecorInstalled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.View) o0).isLaidOut();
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

    /** shouldRegisterBackInvokedCallback()Z */
    public static int shouldRegisterBackInvokedCallback(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getPanelState(i1, i1);
                    i2 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState) o0).isOpen;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    return i1;
            }
        }
    }

    /** startSupportActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object startSupportActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.view.ActionMode) o0).finish();
                case 3:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) o0).$init(self, arg1);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getSupportActionBar();
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.app.ActionBar) arg1).startActionMode(o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode = arg1;
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatCallback;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AppCompatCallback) o1).onSupportActionModeStarted(arg1);
                case 7:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).startSupportActionModeFromWindow(o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode = arg1;
                case 9:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateBackInvokedCallbackState();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    return arg1;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "ActionMode callback can not be null.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** startSupportActionModeFromWindow(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object startSupportActionModeFromWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).endOnGoingFadeAnimation();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ActionMode) o0).finish();
                case 2:
                    i0 = (arg1 instanceof api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9 ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) o0).$init(self, arg1);
                    arg1 = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatCallback;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDestroyed;
                    if (i2 != 0) { block = 8; continue; }
                case 6:
                    try {
                        o0 = ((api.androidx.appcompat.app.AppCompatCallback) o0).onWindowStartingSupportActionMode(arg1);
                    } catch (caught.api.java.lang.AbstractMethodError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode = o0;
                    block = 31; continue;
                case 11:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != null) { block = 19; continue; }
                case 12:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mIsFloating;
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o4 = ((api.android.content.Context) o4).getTheme();
                    i5 = api.androidx.appcompat.R$attr.actionBarTheme;
                    ((api.android.content.res.Resources$Theme) o4).resolveAttribute(i5, o0, i3);
                    i5 = ((api.android.util.TypedValue) o0).resourceId;
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    o5 = ((api.android.content.Context) o5).getResources();
                    o5 = ((api.android.content.res.Resources) o5).newTheme();
                    ((api.android.content.res.Resources$Theme) o5).setTo(o4);
                    i4 = ((api.android.util.TypedValue) o0).resourceId;
                    ((api.android.content.res.Resources$Theme) o5).applyStyle(i4, i3);
                    o4 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o4).$init(o6, i2);
                    o6 = ((api.android.content.Context) o4).getTheme();
                    ((api.android.content.res.Resources$Theme) o6).setTo(o5);
                    block = 16; continue;
                case 15:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                case 16:
                    o5 = api.androidx.appcompat.widget.ActionBarContextView.$allocate();
                    ((api.androidx.appcompat.widget.ActionBarContextView) o5).$init(o4);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView = o5;
                    o5 = api.android.widget.PopupWindow.$allocate();
                    i6 = api.androidx.appcompat.R$attr.actionModePopupWindowStyle;
                    ((api.android.widget.PopupWindow) o5).$init(o4, o1, i6);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup = o5;
                    i6 = 2;
                    api.androidx.core.widget.PopupWindowCompat.setWindowLayoutType(o5, i6);
                    o5 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.android.widget.PopupWindow) o5).setContentView(o6);
                    o5 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    i6 = -1;
                    ((api.android.widget.PopupWindow) o5).setWidth(i6);
                    o5 = ((api.android.content.Context) o4).getTheme();
                    i6 = api.androidx.appcompat.R$attr.actionBarSize;
                    ((api.android.content.res.Resources$Theme) o5).resolveAttribute(i6, o0, i3);
                    i0 = ((api.android.util.TypedValue) o0).data;
                    o4 = ((api.android.content.Context) o4).getResources();
                    o4 = ((api.android.content.res.Resources) o4).getDisplayMetrics();
                    i0 = api.android.util.TypedValue.complexToDimensionPixelSize(i0, o4);
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) o4).setContentHeight(i0);
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    i4 = -2;
                    ((api.android.widget.PopupWindow) o0).setHeight(i4);
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$6.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$6) o0).$init(self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mShowActionModePopup = o0;
                    block = 19; continue;
                case 17:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    i4 = api.androidx.appcompat.R$id.action_mode_bar_stub;
                    o0 = ((api.android.view.View) o0).findViewById(i4);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ViewStubCompat.class);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).getActionBarThemedContext();
                    o4 = api.android.view.LayoutInflater.from(o4);
                    ((api.androidx.appcompat.widget.ViewStubCompat) o0).setLayoutInflater(o4);
                    o0 = ((api.androidx.appcompat.widget.ViewStubCompat) o0).inflate();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ActionBarContextView.class);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView = o0;
                case 19:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    if (o0 == null) { block = 31; continue; }
                case 20:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).endOnGoingFadeAnimation();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) o0).killMode();
                    o0 = api.androidx.appcompat.view.StandaloneActionMode.$allocate();
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    o4 = ((api.android.view.View) o4).getContext();
                    o5 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    if (o6 != null) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i3 = i2;
                case 23:
                    ((api.androidx.appcompat.view.StandaloneActionMode) o0).$init(o4, o5, arg1, i3);
                    o3 = ((api.androidx.appcompat.view.ActionMode) o0).getMenu();
                    iA1 = ((api.androidx.appcompat.view.ActionMode$Callback) arg1).onCreateActionMode(o0, o3);
                    if (iA1 == 0) { block = 30; continue; }
                case 24:
                    ((api.androidx.appcompat.view.ActionMode) o0).invalidate();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).initForMode(o0);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode = o0;
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).shouldAnimateActionModeView();
                    i0 = 0x3f800000;
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    arg1 = api.androidx.core.view.ViewCompat.animate(arg1);
                    arg1 = ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).alpha(Float.intBitsToFloat(i0));
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mFadeAnim = arg1;
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$7.$allocate();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl$7) o0).$init(self);
                    ((api.androidx.core.view.ViewPropertyAnimatorCompat) arg1).setListener(o0);
                    block = 28; continue;
                case 26:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.androidx.appcompat.widget.ActionBarContextView) arg1).setVisibility(i2);
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    iA1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg1);
                case 28:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModePopup;
                    if (arg1 == null) { block = 31; continue; }
                case 29:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mWindow;
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mShowActionModePopup;
                    ((api.android.view.View) arg1).post(o0);
                    block = 31; continue;
                case 30:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode = o1;
                case 31:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    if (arg1 == null) { block = 34; continue; }
                case 32:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mAppCompatCallback;
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    ((api.androidx.appcompat.app.AppCompatCallback) o0).onSupportActionModeStarted(arg1);
                case 34:
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateBackInvokedCallbackState();
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionMode;
                    return arg1;
            }
        }
    }

    /** updateBackInvokedCallbackState()V */
    public static void updateBackInvokedCallbackState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).shouldRegisterBackInvokedCallback();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher;
                    o0 = api.androidx.appcompat.app.AppCompatDelegateImpl$Api33Impl.registerOnBackPressedCallback(o0, self);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback = o0;
                    block = 7; continue;
                case 4:
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mDispatcher;
                    api.androidx.appcompat.app.AppCompatDelegateImpl$Api33Impl.unregisterOnBackInvokedCallback(o1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mBackCallback = o0;
                case 7:
                    return;
            }
        }
    }

    /** updateStatusGuard(Landroidx/core/view/WindowInsetsCompat;Landroid/graphics/Rect;)I */
    public static int updateStatusGuard(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    block = 5; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) arg2).top;
                    block = 5; continue;
                case 4:
                    i1 = i0;
                case 5:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    i3 = 8;
                    if (o2 == null) { block = 48; continue; }
                case 6:
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    i2 = (o2 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 48; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup$MarginLayoutParams.class);
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    i4 = ((api.android.view.View) o4).isShown();
                    i5 = 1;
                    if (i4 == 0) { block = 43; continue; }
                case 8:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTempRect1;
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o4 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o4).$init();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTempRect1 = o4;
                    o4 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o4).$init();
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTempRect2 = o4;
                case 10:
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTempRect1;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mTempRect2;
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    ((api.android.graphics.Rect) o4).set(arg2);
                    block = 13; continue;
                case 12:
                    iA2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetLeft();
                    i7 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    i8 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetRight();
                    iA1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetBottom();
                    ((api.android.graphics.Rect) o4).set(iA2, i7, i8, iA1);
                case 13:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    api.androidx.appcompat.widget.ViewUtils.computeFitSystemWindows(arg1, o4, o6);
                    iA1 = ((api.android.graphics.Rect) o4).top;
                    iA2 = ((api.android.graphics.Rect) o4).left;
                    i4 = ((api.android.graphics.Rect) o4).right;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    o6 = api.androidx.core.view.ViewCompat.getRootWindowInsets(o6);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    i7 = i0;
                    block = 16; continue;
                case 15:
                    i7 = ((api.androidx.core.view.WindowInsetsCompat) o6).getSystemWindowInsetLeft();
                case 16:
                    if (o6 != null) { block = 18; continue; }
                case 17:
                    i6 = i0;
                    block = 19; continue;
                case 18:
                    i6 = ((api.androidx.core.view.WindowInsetsCompat) o6).getSystemWindowInsetRight();
                case 19:
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    if (i8 != iA1) { block = 24; continue; }
                case 20:
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).leftMargin;
                    if (i8 != iA2) { block = 24; continue; }
                case 21:
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).rightMargin;
                    if (i8 == i4) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    iA2 = i0;
                    block = 25; continue;
                case 24:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin = iA1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).leftMargin = iA2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).rightMargin = i4;
                    iA2 = i5;
                case 25:
                    if (iA1 <= 0) { block = 28; continue; }
                case 26:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    if (arg1 != null) { block = 28; continue; }
                case 27:
                    arg1 = api.android.view.View.$allocate();
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mContext;
                    ((api.android.view.View) arg1).$init(o4);
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard = arg1;
                    ((api.android.view.View) arg1).setVisibility(i3);
                    arg1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    i8 = 51;
                    i9 = -1;
                    ((api.android.widget.FrameLayout$LayoutParams) arg1).$init(i9, i4, i8);
                    ((api.android.widget.FrameLayout$LayoutParams) arg1).leftMargin = i7;
                    ((api.android.widget.FrameLayout$LayoutParams) arg1).rightMargin = i6;
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mSubDecor;
                    o6 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    ((api.android.view.ViewGroup) o4).addView(o6, i9, arg1);
                    block = 33; continue;
                case 28:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    if (arg1 == null) { block = 33; continue; }
                case 29:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).height;
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    if (i4 != i8) { block = 32; continue; }
                case 30:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                    if (i4 != i7) { block = 32; continue; }
                case 31:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                    if (i4 == i6) { block = 33; continue; }
                case 32:
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).height = i8;
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin = i7;
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin = i6;
                    o4 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    ((api.android.view.View) o4).setLayoutParams(arg1);
                case 33:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    if (arg1 == null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    i5 = i0;
                case 36:
                    if (i5 == 0) { block = 39; continue; }
                case 37:
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    if (iA1 == 0) { block = 39; continue; }
                case 38:
                    arg1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).updateStatusGuardColor(arg1);
                case 39:
                    iA1 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mOverlayActionMode;
                    if (iA1 != 0) { block = 42; continue; }
                case 40:
                    if (i5 == 0) { block = 42; continue; }
                case 41:
                    i1 = i0;
                case 42:
                    iA1 = i5;
                    i5 = iA2;
                    block = 46; continue;
                case 43:
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin;
                    if (iA1 == 0) { block = 45; continue; }
                case 44:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o2).topMargin = i0;
                    iA1 = i0;
                    block = 46; continue;
                case 45:
                    iA1 = i0;
                    i5 = iA1;
                case 46:
                    if (i5 == 0) { block = 49; continue; }
                case 47:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mActionModeView;
                    ((api.android.view.View) arg2).setLayoutParams(o2);
                    block = 49; continue;
                case 48:
                    iA1 = i0;
                case 49:
                    arg2 = ((api.androidx.appcompat.app.AppCompatDelegateImpl) self).mStatusGuard;
                    if (arg2 == null) { block = 54; continue; }
                case 50:
                    if (iA1 == 0) { block = 52; continue; }
                case 51:
                    block = 53; continue;
                case 52:
                    i0 = i3;
                case 53:
                    ((api.android.view.View) arg2).setVisibility(i0);
                case 54:
                    return i1;
            }
        }
    }
}
