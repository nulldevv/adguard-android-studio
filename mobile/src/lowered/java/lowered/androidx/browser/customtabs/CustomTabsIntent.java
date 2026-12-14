package lowered.androidx.browser.customtabs;

/** androidx.browser.customtabs.CustomTabsIntent */
public final class CustomTabsIntent {
    public static final int COLOR_SCHEME_DARK = 2;
    public static final int COLOR_SCHEME_LIGHT = 1;
    public static final int COLOR_SCHEME_MAX = 2;
    public static final int COLOR_SCHEME_SYSTEM = 0;
    public static final String EXTRA_ACTION_BUTTON_BUNDLE = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
    public static final String EXTRA_CLOSE_BUTTON_ICON = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
    public static final String EXTRA_COLOR_SCHEME = "androidx.browser.customtabs.extra.COLOR_SCHEME";
    public static final String EXTRA_COLOR_SCHEME_PARAMS = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
    public static final String EXTRA_DEFAULT_SHARE_MENU_ITEM = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String EXTRA_ENABLE_INSTANT_APPS = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String EXTRA_ENABLE_URLBAR_HIDING = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
    public static final String EXTRA_EXIT_ANIMATION_BUNDLE = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
    public static final String EXTRA_MENU_ITEMS = "android.support.customtabs.extra.MENU_ITEMS";
    public static final String EXTRA_NAVIGATION_BAR_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String EXTRA_NAVIGATION_BAR_DIVIDER_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";
    public static final String EXTRA_REMOTEVIEWS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String EXTRA_REMOTEVIEWS_CLICKED_ID = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String EXTRA_REMOTEVIEWS_PENDINGINTENT = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String EXTRA_REMOTEVIEWS_VIEW_IDS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String EXTRA_SECONDARY_TOOLBAR_COLOR = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";
    public static final String EXTRA_SESSION = "android.support.customtabs.extra.SESSION";
    public static final String EXTRA_SESSION_ID = "android.support.customtabs.extra.SESSION_ID";
    public static final String EXTRA_SHARE_STATE = "androidx.browser.customtabs.extra.SHARE_STATE";
    public static final String EXTRA_TINT_ACTION_BUTTON = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
    public static final String EXTRA_TITLE_VISIBILITY_STATE = "android.support.customtabs.extra.TITLE_VISIBILITY";
    public static final String EXTRA_TOOLBAR_COLOR = "android.support.customtabs.extra.TOOLBAR_COLOR";
    public static final String EXTRA_TOOLBAR_ITEMS = "android.support.customtabs.extra.TOOLBAR_ITEMS";
    public static final String EXTRA_USER_OPT_OUT_FROM_CUSTOM_TABS = "android.support.customtabs.extra.user_opt_out";
    public static final String KEY_DESCRIPTION = "android.support.customtabs.customaction.DESCRIPTION";
    public static final String KEY_ICON = "android.support.customtabs.customaction.ICON";
    public static final String KEY_ID = "android.support.customtabs.customaction.ID";
    public static final String KEY_MENU_ITEM_TITLE = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
    public static final String KEY_PENDING_INTENT = "android.support.customtabs.customaction.PENDING_INTENT";
    public static final int MAX_TOOLBAR_ITEMS = 5;
    public static final int NO_TITLE = 0;
    public static final int SHARE_STATE_DEFAULT = 0;
    public static final int SHARE_STATE_MAX = 2;
    public static final int SHARE_STATE_OFF = 2;
    public static final int SHARE_STATE_ON = 1;
    public static final int SHOW_PAGE_TITLE = 1;
    public static int TOOLBAR_ACTION_BUTTON_ID;
    /** Landroid/content/Intent; */
    public Object intent;
    /** Landroid/os/Bundle; */
    public Object startAnimationBundle;

    /** <init>(Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.customtabs.CustomTabsIntent) self).intent = arg1;
        ((api.androidx.browser.customtabs.CustomTabsIntent) self).startAnimationBundle = arg2;
        return;
    }

    /** getColorSchemeParams(Landroid/content/Intent;I)Landroidx/browser/customtabs/CustomTabColorSchemeParams; */
    public static Object getColorSchemeParams(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 9; continue; }
                case 1:
                    i0 = 2;
                    if (arg2 > i0) { block = 9; continue; }
                case 2:
                    if (arg2 == 0) { block = 9; continue; }
                case 3:
                    arg1 = ((api.android.content.Intent) arg1).getExtras();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = api.androidx.browser.customtabs.CustomTabColorSchemeParams.fromBundle(arg1);
                    return arg1;
                case 5:
                    o0 = api.androidx.browser.customtabs.CustomTabColorSchemeParams.fromBundle(arg1);
                    o1 = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
                    arg1 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o1);
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.android.util.SparseArray) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.browser.customtabs.CustomTabColorSchemeParams.fromBundle(arg1);
                    arg1 = ((api.androidx.browser.customtabs.CustomTabColorSchemeParams) arg1).withDefaults(o0);
                    return arg1;
                case 8:
                    return o0;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid colorScheme: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getMaxToolbarItems()I */
    public static int getMaxToolbarItems() throws Throwable {
        int i0 = 0;
        i0 = 5;
        return i0;
    }

    /** setAlwaysUseBrowserUI(Landroid/content/Intent;)Landroid/content/Intent; */
    public static Object setAlwaysUseBrowserUI(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.content.Intent.$allocate();
                    o0 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) arg1).$init(o0);
                case 2:
                    i0 = 0x10000000;
                    ((api.android.content.Intent) arg1).addFlags(i0);
                    o0 = "android.support.customtabs.extra.user_opt_out";
                    i1 = 1;
                    ((api.android.content.Intent) arg1).putExtra$2(o0, i1);
                    return arg1;
            }
        }
    }

    /** shouldAlwaysUseBrowserUI(Landroid/content/Intent;)Z */
    public static int shouldAlwaysUseBrowserUI(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.support.customtabs.extra.user_opt_out";
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.Intent) arg1).getBooleanExtra(o0, i1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.content.Intent) arg1).getFlags();
                    i0 = 0x10000000;
                    iA0 = iA0 & i0;
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** launchUrl(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void launchUrl(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent) self).intent;
        ((api.android.content.Intent) o0).setData(arg2);
        arg2 = ((api.androidx.browser.customtabs.CustomTabsIntent) self).intent;
        o0 = ((api.androidx.browser.customtabs.CustomTabsIntent) self).startAnimationBundle;
        api.androidx.core.content.ContextCompat.startActivity(arg1, arg2, o0);
        return;
    }
}
