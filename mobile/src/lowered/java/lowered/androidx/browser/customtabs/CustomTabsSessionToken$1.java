package lowered.androidx.browser.customtabs;

/** CustomTabsSessionToken.java (androidx.browser.customtabs.CustomTabsSessionToken$1) */
public final class CustomTabsSessionToken$1 {
    /** Landroidx/browser/customtabs/CustomTabsSessionToken; */
    public Object this$0;

    /** <init>(Landroidx/browser/customtabs/CustomTabsSessionToken;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0 = arg1;
        ((api.androidx.browser.customtabs.CustomTabsCallback) self).$init();
        return;
    }

    /** extraCallback(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void extraCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        ((api.android.support.customtabs.ICustomTabsCallback) o0).extraCallback(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = "CustomTabsSessionToken";
                    arg2 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** extraCallbackWithResult(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object extraCallbackWithResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        arg1 = ((api.android.support.customtabs.ICustomTabsCallback) o0).extraCallbackWithResult(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = "CustomTabsSessionToken";
                    arg2 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onMessageChannelReady(Landroid/os/Bundle;)V */
    public static void onMessageChannelReady(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        ((api.android.support.customtabs.ICustomTabsCallback) o0).onMessageChannelReady(arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = "CustomTabsSessionToken";
                    o0 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o0);
                case 3:
                    return;
            }
        }
    }

    /** onNavigationEvent(ILandroid/os/Bundle;)V */
    public static void onNavigationEvent(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        ((api.android.support.customtabs.ICustomTabsCallback) o0).onNavigationEvent(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    oA1 = "CustomTabsSessionToken";
                    arg2 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** onPostMessage(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPostMessage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        ((api.android.support.customtabs.ICustomTabsCallback) o0).onPostMessage(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = "CustomTabsSessionToken";
                    arg2 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** onRelationshipValidationResult(ILandroid/net/Uri;ZLandroid/os/Bundle;)V */
    public static void onRelationshipValidationResult(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken$1) self).this$0;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).mCallbackBinder;
                        ((api.android.support.customtabs.ICustomTabsCallback) o0).onRelationshipValidationResult(arg1, arg2, arg3, arg4);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    oA1 = "CustomTabsSessionToken";
                    arg2 = "RemoteException during ICustomTabsCallback transaction";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, arg2);
                case 3:
                    return;
            }
        }
    }
}
