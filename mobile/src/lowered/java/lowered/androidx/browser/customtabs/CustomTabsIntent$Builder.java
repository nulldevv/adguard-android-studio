package lowered.androidx.browser.customtabs;

/** CustomTabsIntent.java (androidx.browser.customtabs.CustomTabsIntent$Builder) */
public final class CustomTabsIntent$Builder {
    /** Ljava/util/ArrayList; */
    public Object mActionButtons;
    /** Landroid/util/SparseArray; */
    public Object mColorSchemeParamBundles;
    /** Landroidx/browser/customtabs/CustomTabColorSchemeParams$Builder; */
    public Object mDefaultColorSchemeBuilder;
    /** Landroid/os/Bundle; */
    public Object mDefaultColorSchemeBundle;
    public boolean mInstantAppsEnabled;
    /** Landroid/content/Intent; */
    public Object mIntent;
    /** Ljava/util/ArrayList; */
    public Object mMenuItems;
    public int mShareState;
    /** Landroid/os/Bundle; */
    public Object mStartAnimationBundle;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.content.Intent.$allocate();
        o1 = "android.intent.action.VIEW";
        ((api.android.content.Intent) o0).$init(o1);
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent = o0;
        o0 = api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder.$allocate();
        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).$init();
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mShareState = i0;
        i0 = 1;
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mInstantAppsEnabled = i0;
        return;
    }

    /** <init>(Landroidx/browser/customtabs/CustomTabsSession;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init(o1);
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent = o0;
                    o0 = api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).$init();
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mShareState = i0;
                    i0 = 1;
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mInstantAppsEnabled = i0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setSession(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSessionParameters(Landroid/os/IBinder;Landroid/app/PendingIntent;)V */
    public static void setSessionParameters(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.extra.SESSION";
                    api.androidx.core.app.BundleCompat.putBinder(o0, o1, arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = "android.support.customtabs.extra.SESSION_ID";
                    ((api.android.os.Bundle) o0).putParcelable(arg1, arg2);
                case 2:
                    arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    ((api.android.content.Intent) arg1).putExtras(o0);
                    return;
            }
        }
    }

    /** addDefaultShareMenuItem()Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object addDefaultShareMenuItem(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setShareState(i0);
        return self;
    }

    /** addMenuItem(Ljava/lang/String;Landroid/app/PendingIntent;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object addMenuItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mMenuItems;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mMenuItems = o0;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
                    ((api.android.os.BaseBundle) o0).putString(o1, arg1);
                    arg1 = "android.support.customtabs.customaction.PENDING_INTENT";
                    ((api.android.os.Bundle) o0).putParcelable(arg1, arg2);
                    arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mMenuItems;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    return self;
            }
        }
    }

    /** addToolbarItem(ILandroid/graphics/Bitmap;Ljava/lang/String;Landroid/app/PendingIntent;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object addToolbarItem(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mActionButtons;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mActionButtons = o0;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mActionButtons;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 5;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.customaction.ID";
                    ((api.android.os.BaseBundle) o0).putInt(o1, arg1);
                    oA1 = "android.support.customtabs.customaction.ICON";
                    ((api.android.os.Bundle) o0).putParcelable(oA1, arg2);
                    oA1 = "android.support.customtabs.customaction.DESCRIPTION";
                    ((api.android.os.BaseBundle) o0).putString(oA1, arg3);
                    oA1 = "android.support.customtabs.customaction.PENDING_INTENT";
                    ((api.android.os.Bundle) o0).putParcelable(oA1, arg4);
                    oA1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mActionButtons;
                    ((api.java.util.ArrayList) oA1).add(o0);
                    return self;
                case 4:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Exceeded maximum toolbar item count of 5";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** build()Landroidx/browser/customtabs/CustomTabsIntent; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o1 = "android.support.customtabs.extra.SESSION";
                    i0 = ((api.android.content.Intent) o0).hasExtra(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setSessionParameters(o0, o0);
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mMenuItems;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o2 = "android.support.customtabs.extra.MENU_ITEMS";
                    ((api.android.content.Intent) o1).putParcelableArrayListExtra(o2, o0);
                case 4:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mActionButtons;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o2 = "android.support.customtabs.extra.TOOLBAR_ITEMS";
                    ((api.android.content.Intent) o1).putParcelableArrayListExtra(o2, o0);
                case 6:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o1 = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
                    i2 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mInstantAppsEnabled;
                    ((api.android.content.Intent) o0).putExtra$2(o1, i2);
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder;
                    o1 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o1).build();
                    o1 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams) o1).toBundle();
                    ((api.android.content.Intent) o0).putExtras(o1);
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBundle;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    ((api.android.content.Intent) o1).putExtras(o0);
                case 8:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mColorSchemeParamBundles;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
                    o2 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mColorSchemeParamBundles;
                    ((api.android.os.Bundle) o0).putSparseParcelableArray(o1, o2);
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    ((api.android.content.Intent) o1).putExtras(o0);
                case 10:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o1 = "androidx.browser.customtabs.extra.SHARE_STATE";
                    i2 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mShareState;
                    ((api.android.content.Intent) o0).putExtra(o1, i2);
                    o0 = api.androidx.browser.customtabs.CustomTabsIntent.$allocate();
                    o1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o2 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mStartAnimationBundle;
                    ((api.androidx.browser.customtabs.CustomTabsIntent) o0).$init(o1, o2);
                    return o0;
            }
        }
    }

    /** enableUrlBarHiding()Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object enableUrlBarHiding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
        i2 = 1;
        ((api.android.content.Intent) o0).putExtra$2(o1, i2);
        return self;
    }

    /** setActionButton(Landroid/graphics/Bitmap;Ljava/lang/String;Landroid/app/PendingIntent;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setActionButton(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setActionButton(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** setActionButton(Landroid/graphics/Bitmap;Ljava/lang/String;Landroid/app/PendingIntent;Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setActionButton$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "android.support.customtabs.customaction.ID";
        i2 = 0;
        o2 = null;
        ((api.android.os.BaseBundle) o0).putInt(o1, i2);
        o1 = "android.support.customtabs.customaction.ICON";
        ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
        arg1 = "android.support.customtabs.customaction.DESCRIPTION";
        ((api.android.os.BaseBundle) o0).putString(arg1, arg2);
        arg1 = "android.support.customtabs.customaction.PENDING_INTENT";
        ((api.android.os.Bundle) o0).putParcelable(arg1, arg3);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        arg2 = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
        ((api.android.content.Intent) arg1).putExtra$8(arg2, o0);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        arg2 = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
        ((api.android.content.Intent) arg1).putExtra$2(arg2, arg4);
        return self;
    }

    /** setCloseButtonIcon(Landroid/graphics/Bitmap;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setCloseButtonIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
        ((api.android.content.Intent) o0).putExtra$6(o1, arg1);
        return self;
    }

    /** setColorScheme(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setColorScheme(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    o1 = "androidx.browser.customtabs.extra.COLOR_SCHEME";
                    ((api.android.content.Intent) o0).putExtra(o1, arg1);
                    return self;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Invalid value for the colorScheme argument";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setColorSchemeParams(ILandroidx/browser/customtabs/CustomTabColorSchemeParams;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setColorSchemeParams(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mColorSchemeParamBundles;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mColorSchemeParamBundles = o0;
                case 5:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mColorSchemeParamBundles;
                    arg2 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams) arg2).toBundle();
                    ((api.android.util.SparseArray) o0).put(arg1, arg2);
                    return self;
                case 6:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid colorScheme: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** setDefaultColorSchemeParams(Landroidx/browser/customtabs/CustomTabColorSchemeParams;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setDefaultColorSchemeParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams) arg1).toBundle();
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBundle = arg1;
        return self;
    }

    /** setDefaultShareMenuItemEnabled(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setDefaultShareMenuItemEnabled(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setShareState(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 2;
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setShareState(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** setExitAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setExitAnimations(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null, oA3 = null;
        arg1 = api.androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(arg1, arg2, arg3);
        arg1 = ((api.androidx.core.app.ActivityOptionsCompat) arg1).toBundle();
        oA2 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        oA3 = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
        ((api.android.content.Intent) oA2).putExtra$8(oA3, arg1);
        return self;
    }

    /** setInstantAppsEnabled(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setInstantAppsEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mInstantAppsEnabled = arg1;
        return self;
    }

    /** setNavigationBarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setNavigationBarColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder;
        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).setNavigationBarColor(arg1);
        return self;
    }

    /** setNavigationBarDividerColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setNavigationBarDividerColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder;
        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).setNavigationBarDividerColor(arg1);
        return self;
    }

    /** setPendingSession(Landroidx/browser/customtabs/CustomTabsSession$PendingSession;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setPendingSession(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.browser.customtabs.CustomTabsSession$PendingSession) arg1).getId();
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setSessionParameters(o0, arg1);
        return self;
    }

    /** setSecondaryToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setSecondaryToolbarColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder;
        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).setSecondaryToolbarColor(arg1);
        return self;
    }

    /** setSecondaryToolbarViews(Landroid/widget/RemoteViews;[ILandroid/app/PendingIntent;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setSecondaryToolbarViews(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
        ((api.android.content.Intent) o0).putExtra$6(o1, arg1);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o0 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
        ((api.android.content.Intent) arg1).putExtra$5(o0, arg2);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        arg2 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
        ((api.android.content.Intent) arg1).putExtra$6(arg2, arg3);
        return self;
    }

    /** setSession(Landroidx/browser/customtabs/CustomTabsSession;)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setSession(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) arg1).getComponentName();
        o1 = ((api.android.content.ComponentName) o1).getPackageName();
        ((api.android.content.Intent) o0).setPackage(o1);
        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) arg1).getBinder();
        arg1 = ((api.androidx.browser.customtabs.CustomTabsSession) arg1).getId();
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).setSessionParameters(o0, arg1);
        return self;
    }

    /** setShareState(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setShareState(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 > i0) { block = 8; continue; }
                case 2:
                    ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mShareState = arg1;
                    i1 = 1;
                    o2 = "android.support.customtabs.extra.SHARE_MENU_ITEM";
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    ((api.android.content.Intent) oA1).putExtra$2(o2, i1);
                    block = 7; continue;
                case 4:
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    i0 = 0;
                    o0 = null;
                    ((api.android.content.Intent) oA1).putExtra$2(o2, i0);
                    block = 7; continue;
                case 6:
                    oA1 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
                    ((api.android.content.Intent) oA1).removeExtra(o2);
                case 7:
                    return self;
                case 8:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Invalid value for the shareState argument";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setShowTitle(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setShowTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = "android.support.customtabs.extra.TITLE_VISIBILITY";
        ((api.android.content.Intent) o0).putExtra(o1, arg1);
        return self;
    }

    /** setStartAnimations(Landroid/content/Context;II)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setStartAnimations(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.androidx.core.app.ActivityOptionsCompat.makeCustomAnimation(arg1, arg2, arg3);
        arg1 = ((api.androidx.core.app.ActivityOptionsCompat) arg1).toBundle();
        ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mStartAnimationBundle = arg1;
        return self;
    }

    /** setToolbarColor(I)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setToolbarColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mDefaultColorSchemeBuilder;
        ((api.androidx.browser.customtabs.CustomTabColorSchemeParams$Builder) o0).setToolbarColor(arg1);
        return self;
    }

    /** setUrlBarHidingEnabled(Z)Landroidx/browser/customtabs/CustomTabsIntent$Builder; */
    public static Object setUrlBarHidingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent$Builder) self).mIntent;
        o1 = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
        ((api.android.content.Intent) o0).putExtra$2(o1, arg1);
        return self;
    }
}
