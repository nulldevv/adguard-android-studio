package lowered.androidx.browser.customtabs;

/** CustomTabsService.java (androidx.browser.customtabs.CustomTabsService$1) */
public final class CustomTabsService$1 {
    /** Landroidx/browser/customtabs/CustomTabsService; */
    public Object this$0;

    /** <init>(Landroidx/browser/customtabs/CustomTabsService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0 = arg1;
        ((api.android.support.customtabs.ICustomTabsService$a) self).$init();
        return;
    }

    /** getSessionIdFromBundle(Landroid/os/Bundle;)Landroid/app/PendingIntent; */
    public static Object getSessionIdFromBundle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "android.support.customtabs.extra.SESSION_ID";
                    o1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o1 = bridge.Runtime.cast(o1, api.android.app.PendingIntent.class);
                    ((api.android.os.Bundle) arg1).remove(o0);
                    return o1;
            }
        }
    }

    /** lambda$newSessionInternal$0(Landroidx/browser/customtabs/CustomTabsSessionToken;)V */
    public static void lambda$newSessionInternal$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        ((api.androidx.browser.customtabs.CustomTabsService) o0).cleanUpSession(arg1);
        return;
    }

    /** n0(Landroidx/browser/customtabs/CustomTabsService$1;Landroidx/browser/customtabs/CustomTabsSessionToken;)V */
    public static void n0(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.browser.customtabs.CustomTabsService$1) arg1).lambda$newSessionInternal$0(arg2);
        return;
    }

    /** newSessionInternal(Landroid/support/customtabs/a;Landroid/app/PendingIntent;)Z */
    public static int newSessionInternal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsSessionToken) o0).$init(arg1, arg2);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    try {
                        o1 = api.androidx.browser.customtabs.a.$allocate();
                        ((api.androidx.browser.customtabs.a) o1).$init(self, o0);
                        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
                        o2 = ((api.androidx.browser.customtabs.CustomTabsService) o2).mDeathRecipientMap;
                        bridge.Runtime.lock(o2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.android.os.IInterface) arg1).asBinder();
                        ((api.android.os.IBinder) o3).linkToDeath(o1, iA2);
                        o3 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
                        o3 = ((api.androidx.browser.customtabs.CustomTabsService) o3).mDeathRecipientMap;
                        arg1 = ((api.android.os.IInterface) arg1).asBinder();
                        ((api.androidx.collection.SimpleArrayMap) o3).put(arg1, o1);
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
                        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) arg1).newSession(o0);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    return iA1;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    return iA2;
            }
        }
    }

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object extraCommand(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        arg1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).extraCommand(arg1, arg2);
        return arg1;
    }

    /** mayLaunchUrl(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z */
    public static int mayLaunchUrl(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg3);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).mayLaunchUrl(o1, arg2, arg3, arg4);
        return iA1;
    }

    /** newSession(Landroid/support/customtabs/a;)Z */
    public static int newSession(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).newSessionInternal(arg1, o0);
        return iA1;
    }

    /** newSessionWithExtras(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public static int newSessionWithExtras(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).newSessionInternal(arg1, arg2);
        return iA1;
    }

    /** postMessage(Landroid/support/customtabs/a;Ljava/lang/String;Landroid/os/Bundle;)I */
    public static int postMessage(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg3);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).postMessage(o1, arg2, arg3);
        return iA1;
    }

    /** receiveFile(Landroid/support/customtabs/a;Landroid/net/Uri;ILandroid/os/Bundle;)Z */
    public static int receiveFile(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg4);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).receiveFile(o1, arg2, arg3, arg4);
        return iA1;
    }

    /** requestPostMessageChannel(Landroid/support/customtabs/a;Landroid/net/Uri;)Z */
    public static int requestPostMessageChannel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        i2 = 0;
        o2 = null;
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).requestPostMessageChannel(o1, arg2);
        return iA1;
    }

    /** requestPostMessageChannelWithExtras(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;)Z */
    public static int requestPostMessageChannelWithExtras(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        arg3 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg3);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, arg3);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).requestPostMessageChannel(o1, arg2);
        return iA1;
    }

    /** updateVisuals(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public static int updateVisuals(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg2);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).updateVisuals(o1, arg2);
        return iA1;
    }

    /** validateRelationship(Landroid/support/customtabs/a;ILandroid/net/Uri;Landroid/os/Bundle;)Z */
    public static int validateRelationship(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        o1 = api.androidx.browser.customtabs.CustomTabsSessionToken.$allocate();
        o2 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).getSessionIdFromBundle(arg4);
        ((api.androidx.browser.customtabs.CustomTabsSessionToken) o1).$init(arg1, o2);
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).validateRelationship(o1, arg2, arg3, arg4);
        return iA1;
    }

    /** warmup(J)Z */
    public static int warmup(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.browser.customtabs.CustomTabsService$1) self).this$0;
        iA1 = ((api.androidx.browser.customtabs.CustomTabsService) o0).warmup(arg1);
        return iA1;
    }
}
