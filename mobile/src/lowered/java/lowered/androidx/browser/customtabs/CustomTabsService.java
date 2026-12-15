package lowered.androidx.browser.customtabs;

/** CustomTabsService.java (androidx.browser.customtabs.CustomTabsService) */
public abstract class CustomTabsService {
    public static final String ACTION_CUSTOM_TABS_CONNECTION = "android.support.customtabs.action.CustomTabsService";
    public static final String CATEGORY_COLOR_SCHEME_CUSTOMIZATION = "androidx.browser.customtabs.category.ColorSchemeCustomization";
    public static final String CATEGORY_NAVBAR_COLOR_CUSTOMIZATION = "androidx.browser.customtabs.category.NavBarColorCustomization";
    public static final String CATEGORY_TRUSTED_WEB_ACTIVITY_IMMERSIVE_MODE = "androidx.browser.trusted.category.ImmersiveMode";
    public static final String CATEGORY_WEB_SHARE_TARGET_V2 = "androidx.browser.trusted.category.WebShareTargetV2";
    public static final int FILE_PURPOSE_TRUSTED_WEB_ACTIVITY_SPLASH_IMAGE = 1;
    public static final String KEY_SUCCESS = "androidx.browser.customtabs.SUCCESS";
    public static final String KEY_URL = "android.support.customtabs.otherurls.URL";
    public static final int RELATION_HANDLE_ALL_URLS = 2;
    public static final int RELATION_USE_AS_ORIGIN = 1;
    public static final int RESULT_FAILURE_DISALLOWED = -1;
    public static final int RESULT_FAILURE_MESSAGING_ERROR = -3;
    public static final int RESULT_FAILURE_REMOTE_ERROR = -2;
    public static final int RESULT_SUCCESS = 0;
    public static final String TRUSTED_WEB_ACTIVITY_CATEGORY = "androidx.browser.trusted.category.TrustedWebActivities";
    /** Landroid/support/customtabs/b$a; */
    public Object mBinder;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mDeathRecipientMap;

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public abstract Object extraCommand(String arg1, Object arg2);

    /** mayLaunchUrl(Landroidx/browser/customtabs/CustomTabsSessionToken;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z */
    public abstract boolean mayLaunchUrl(Object arg1, Object arg2, Object arg3, Object arg4);

    /** newSession(Landroidx/browser/customtabs/CustomTabsSessionToken;)Z */
    public abstract boolean newSession(Object arg1);

    /** postMessage(Landroidx/browser/customtabs/CustomTabsSessionToken;Ljava/lang/String;Landroid/os/Bundle;)I */
    public abstract int postMessage(Object arg1, String arg2, Object arg3);

    /** receiveFile(Landroidx/browser/customtabs/CustomTabsSessionToken;Landroid/net/Uri;ILandroid/os/Bundle;)Z */
    public abstract boolean receiveFile(Object arg1, Object arg2, int arg3, Object arg4);

    /** requestPostMessageChannel(Landroidx/browser/customtabs/CustomTabsSessionToken;Landroid/net/Uri;)Z */
    public abstract boolean requestPostMessageChannel(Object arg1, Object arg2);

    /** updateVisuals(Landroidx/browser/customtabs/CustomTabsSessionToken;Landroid/os/Bundle;)Z */
    public abstract boolean updateVisuals(Object arg1, Object arg2);

    /** validateRelationship(Landroidx/browser/customtabs/CustomTabsSessionToken;ILandroid/net/Uri;Landroid/os/Bundle;)Z */
    public abstract boolean validateRelationship(Object arg1, int arg2, Object arg3, Object arg4);

    /** warmup(J)Z */
    public abstract boolean warmup(long arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Service) self).$init();
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.browser.customtabs.CustomTabsService) self).mDeathRecipientMap = o0;
        o0 = api.androidx.browser.customtabs.CustomTabsService$1.$allocate();
        ((api.androidx.browser.customtabs.CustomTabsService$1) o0).$init(self);
        ((api.androidx.browser.customtabs.CustomTabsService) self).mBinder = o0;
        return;
    }

    /** cleanUpSession(Landroidx/browser/customtabs/CustomTabsSessionToken;)Z */
    public static int cleanUpSession(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.browser.customtabs.CustomTabsService) self).mDeathRecipientMap;
                        bridge.Runtime.lock(o1);
                    } catch (caught.api.java.util.NoSuchElementException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) arg1).getCallbackBinder();
                        if (arg1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        bridge.Runtime.unlock(o1);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.androidx.browser.customtabs.CustomTabsService) self).mDeathRecipientMap;
                        o2 = ((api.androidx.collection.SimpleArrayMap) o2).get(arg1);
                        o2 = bridge.Runtime.cast(o2, api.android.os.IBinder$DeathRecipient.class);
                        ((api.android.os.IBinder) arg1).unlinkToDeath(o2, i0);
                        o2 = ((api.androidx.browser.customtabs.CustomTabsService) self).mDeathRecipientMap;
                        ((api.androidx.collection.SimpleArrayMap) o2).remove(arg1);
                        bridge.Runtime.unlock(o1);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.util.NoSuchElementException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    return i0;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.browser.customtabs.CustomTabsService) self).mBinder;
        return arg1;
    }
}
