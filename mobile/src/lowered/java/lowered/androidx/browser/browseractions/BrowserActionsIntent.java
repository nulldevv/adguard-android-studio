package lowered.androidx.browser.browseractions;

/** BrowserActionsIntent.java (androidx.browser.browseractions.BrowserActionsIntent) */
public final class BrowserActionsIntent {
    public static final String ACTION_BROWSER_ACTIONS_OPEN = "androidx.browser.browseractions.browser_action_open";
    public static final String EXTRA_APP_ID = "androidx.browser.browseractions.APP_ID";
    public static final String EXTRA_MENU_ITEMS = "androidx.browser.browseractions.extra.MENU_ITEMS";
    public static final String EXTRA_SELECTED_ACTION_PENDING_INTENT = "androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT";
    public static final String EXTRA_TYPE = "androidx.browser.browseractions.extra.TYPE";
    public static final int ITEM_COPY = 3;
    public static final int ITEM_DOWNLOAD = 2;
    public static final int ITEM_INVALID_ITEM = -1;
    public static final int ITEM_OPEN_IN_INCOGNITO = 1;
    public static final int ITEM_OPEN_IN_NEW_TAB = 0;
    public static final int ITEM_SHARE = 4;
    public static final String KEY_ACTION = "androidx.browser.browseractions.ACTION";
    public static final String KEY_ICON_ID = "androidx.browser.browseractions.ICON_ID";
    public static final String KEY_ICON_URI = "androidx.browser.browseractions.ICON_URI";
    public static final String KEY_TITLE = "androidx.browser.browseractions.TITLE";
    public static final int MAX_CUSTOM_ITEMS = 5;
    public static final String TAG = "BrowserActions";
    public static final String TEST_URL = "https://www.example.com";
    public static final int URL_TYPE_AUDIO = 3;
    public static final int URL_TYPE_FILE = 4;
    public static final int URL_TYPE_IMAGE = 1;
    public static final int URL_TYPE_NONE = 0;
    public static final int URL_TYPE_PLUGIN = 5;
    public static final int URL_TYPE_VIDEO = 2;
    /** Landroidx/browser/browseractions/BrowserActionsIntent$BrowserActionsFallDialogListener; */
    public static Object sDialogListenter;
    /** Landroid/content/Intent; */
    public Object mIntent;

    /** <init>(Landroid/content/Intent;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.browseractions.BrowserActionsIntent) self).mIntent = arg1;
        return;
    }

    /** getBrowserActionsIntentHandlers(Landroid/content/Context;)Ljava/util/List; */
    public static Object getBrowserActionsIntentHandlers(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = "https://www.example.com";
        o1 = api.android.net.Uri.parse(o1);
        o2 = "androidx.browser.browseractions.browser_action_open";
        ((api.android.content.Intent) o0).$init$2(o2, o1);
        arg1 = ((api.android.content.Context) arg1).getPackageManager();
        i1 = 0x20000;
        arg1 = ((api.android.content.pm.PackageManager) arg1).queryIntentActivities(o0, i1);
        return arg1;
    }

    /** getCreatorPackageName(Landroid/content/Intent;)Ljava/lang/String; */
    public static Object getCreatorPackageName(Object arg1) throws Throwable {
        arg1 = api.androidx.browser.browseractions.BrowserActionsIntent.getUntrustedCreatorPackageName(arg1);
        return arg1;
    }

    /** getUntrustedCreatorPackageName(Landroid/content/Intent;)Ljava/lang/String; */
    public static Object getUntrustedCreatorPackageName(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.browser.browseractions.APP_ID";
                    arg1 = ((api.android.content.Intent) arg1).getParcelableExtra(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.PendingIntent.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.app.PendingIntent) arg1).getCreatorPackage();
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** launchIntent(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void launchIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.browseractions.BrowserActionsIntent.getBrowserActionsIntentHandlers(arg1);
        api.androidx.browser.browseractions.BrowserActionsIntent.launchIntent(arg1, arg2, o0);
        return;
    }

    /** launchIntent(Landroid/content/Context;Landroid/content/Intent;Ljava/util/List;)V */
    public static void launchIntent$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg3).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    arg3 = ((api.java.util.List) arg3).get(i1);
                    arg3 = bridge.Runtime.cast(arg3, api.android.content.pm.ResolveInfo.class);
                    arg3 = ((api.android.content.pm.ResolveInfo) arg3).activityInfo;
                    arg3 = ((api.android.content.pm.ActivityInfo) arg3).packageName;
                    ((api.android.content.Intent) arg2).setPackage(arg3);
                    block = 11; continue;
                case 5:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = "https://www.example.com";
                    o2 = api.android.net.Uri.parse(o2);
                    o3 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o3, o2);
                    o2 = ((api.android.content.Context) arg1).getPackageManager();
                    i3 = 0x10000;
                    o0 = ((api.android.content.pm.PackageManager) o2).resolveActivity(o0, i3);
                    if (o0 == null) { block = 11; continue; }
                case 6:
                    o0 = ((api.android.content.pm.ResolveInfo) o0).activityInfo;
                    o0 = ((api.android.content.pm.ActivityInfo) o0).packageName;
                case 7:
                    i2 = ((api.java.util.List) arg3).size();
                    if (i1 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.java.util.List) arg3).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ResolveInfo.class);
                    o2 = ((api.android.content.pm.ResolveInfo) o2).activityInfo;
                    o2 = ((api.android.content.pm.ActivityInfo) o2).packageName;
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    ((api.android.content.Intent) arg2).setPackage(o0);
                    block = 11; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    iA2 = 0;
                    arg3 = null;
                    api.androidx.core.content.ContextCompat.startActivity(arg1, arg2, arg3);
                    return;
                case 12:
                    api.androidx.browser.browseractions.BrowserActionsIntent.openFallbackBrowserActionsMenu(arg1, arg2);
                    return;
            }
        }
    }

    /** openBrowserAction(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void openBrowserAction(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.browseractions.BrowserActionsIntent$Builder.$allocate();
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) o0).$init(arg1, arg2);
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) o0).build();
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent) arg2).getIntent();
        api.androidx.browser.browseractions.BrowserActionsIntent.launchIntent(arg1, arg2);
        return;
    }

    /** openBrowserAction(Landroid/content/Context;Landroid/net/Uri;ILjava/util/ArrayList;Landroid/app/PendingIntent;)V */
    public static void openBrowserAction$2(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.browseractions.BrowserActionsIntent$Builder.$allocate();
        ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) o0).$init(arg1, arg2);
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) o0).setUrlType(arg3);
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) arg2).setCustomItems(arg4);
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) arg2).setOnItemSelectedAction(arg5);
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent$Builder) arg2).build();
        arg2 = ((api.androidx.browser.browseractions.BrowserActionsIntent) arg2).getIntent();
        api.androidx.browser.browseractions.BrowserActionsIntent.launchIntent(arg1, arg2);
        return;
    }

    /** openFallbackBrowserActionsMenu(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void openFallbackBrowserActionsMenu(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) arg2).getData();
                    o1 = "androidx.browser.browseractions.extra.MENU_ITEMS";
                    arg2 = ((api.android.content.Intent) arg2).getParcelableArrayListExtra(o1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.browser.browseractions.BrowserActionsIntent.parseBrowserActionItems(arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    api.androidx.browser.browseractions.BrowserActionsIntent.openFallbackBrowserActionsMenu(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** openFallbackBrowserActionsMenu(Landroid/content/Context;Landroid/net/Uri;Ljava/util/List;)V */
    public static void openFallbackBrowserActionsMenu$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi.$allocate();
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) o0).$init(arg1, arg2, arg3);
                    ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuUi) o0).displayMenu();
                    arg1 = api.androidx.browser.browseractions.BrowserActionsIntent.sDialogListenter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.browser.browseractions.BrowserActionsIntent$BrowserActionsFallDialogListener) arg1).onDialogShown();
                case 2:
                    return;
            }
        }
    }

    /** parseBrowserActionItems(Ljava/util/ArrayList;)Ljava/util/List; */
    public static Object parseBrowserActionItems(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.ArrayList) arg1).size();
                    if (i1 >= i2) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    o3 = "androidx.browser.browseractions.TITLE";
                    o3 = ((api.android.os.BaseBundle) o2).getString(o3);
                    o4 = "androidx.browser.browseractions.ACTION";
                    o4 = ((api.android.os.Bundle) o2).getParcelable(o4);
                    o4 = bridge.Runtime.cast(o4, api.android.app.PendingIntent.class);
                    o5 = "androidx.browser.browseractions.ICON_ID";
                    i5 = ((api.android.os.BaseBundle) o2).getInt(o5);
                    o6 = "androidx.browser.browseractions.ICON_URI";
                    o2 = ((api.android.os.Bundle) o2).getParcelable(o6);
                    o2 = bridge.Runtime.cast(o2, api.android.net.Uri.class);
                    i6 = api.android.text.TextUtils.isEmpty(o3);
                    if (i6 != 0) { block = 8; continue; }
                case 3:
                    if (o4 == null) { block = 8; continue; }
                case 4:
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.browser.browseractions.BrowserActionItem.$allocate();
                    ((api.androidx.browser.browseractions.BrowserActionItem) o2).$init(o3, o4, i5);
                    block = 7; continue;
                case 6:
                    o5 = api.androidx.browser.browseractions.BrowserActionItem.$allocate();
                    ((api.androidx.browser.browseractions.BrowserActionItem) o5).$init(o3, o4, o2);
                    o2 = o5;
                case 7:
                    ((api.java.util.List) o0).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Custom item should contain a non-empty title and non-null intent.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** setDialogShownListenter(Landroidx/browser/browseractions/BrowserActionsIntent$BrowserActionsFallDialogListener;)V */
    public static void setDialogShownListenter(Object arg1) throws Throwable {
        api.androidx.browser.browseractions.BrowserActionsIntent.sDialogListenter = arg1;
        return;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.browseractions.BrowserActionsIntent) self).mIntent;
        return o0;
    }
}
