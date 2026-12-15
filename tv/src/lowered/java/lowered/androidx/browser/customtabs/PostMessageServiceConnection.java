package lowered.androidx.browser.customtabs;

/** PostMessageServiceConnection.java (androidx.browser.customtabs.PostMessageServiceConnection) */
public final class PostMessageServiceConnection {
    public static final String TAG = "PostMessageServConn";
    /** Ljava/lang/Object; */
    public Object mLock;
    public boolean mMessageChannelCreated;
    public String mPackageName;
    /** Landroid/support/customtabs/c; */
    public Object mService;
    /** Landroid/support/customtabs/a; */
    public Object mSessionBinder;

    /** <init>(Landroidx/browser/customtabs/CustomTabsSessionToken;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mLock = o0;
                    arg1 = ((api.androidx.browser.customtabs.CustomTabsSessionToken) arg1).getCallbackBinder();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(arg1);
                    ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mSessionBinder = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Provided session must have binder.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isBoundToService()Z */
    public static int isBoundToService(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService;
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

    /** notifyMessageChannelReadyInternal(Landroid/os/Bundle;)Z */
    public static int notifyMessageChannelReadyInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mLock;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o2 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService;
                        o3 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mSessionBinder;
                        ((api.android.support.customtabs.IPostMessageService) o2).onMessageChannelReady(o3, arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** bindSessionToPostMessageService(Landroid/content/Context;)Z */
    public static int bindSessionToPostMessageService(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mPackageName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).bindSessionToPostMessageService(arg1, o0);
                    return iA1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setPackageName must be called before bindSessionToPostMessageService.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** bindSessionToPostMessageService(Landroid/content/Context;Ljava/lang/String;)Z */
    public static int bindSessionToPostMessageService$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = api.androidx.browser.customtabs.PostMessageService.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.android.content.Intent) o0).setClassName(arg2, o1);
                    iA2 = 1;
                    iA1 = ((api.android.content.Context) arg1).bindService(o0, self, iA2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = "PostMessageServConn";
                    o0 = "Could not bind to PostMessageService in client.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, o0);
                case 2:
                    return iA1;
            }
        }
    }

    /** cleanup(Landroid/content/Context;)V */
    public static void cleanup(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).isBoundToService();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).unbindFromContext(arg1);
                case 2:
                    return;
            }
        }
    }

    /** notifyMessageChannelReady(Landroid/os/Bundle;)Z */
    public static int notifyMessageChannelReady(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 1;
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mMessageChannelCreated = i0;
        iA1 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).notifyMessageChannelReadyInternal(arg1);
        return iA1;
    }

    /** onDisconnectChannel(Landroid/content/Context;)V */
    public static void onDisconnectChannel(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).unbindFromContext(arg1);
        return;
    }

    /** onNotifyMessageChannelReady(Landroid/os/Bundle;)Z */
    public static int onNotifyMessageChannelReady(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).notifyMessageChannelReady(arg1);
        return iA1;
    }

    /** onPostMessage(Ljava/lang/String;Landroid/os/Bundle;)Z */
    public static int onPostMessage(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).postMessage(arg1, arg2);
        return iA1;
    }

    /** onPostMessageServiceConnected()V */
    public static void onPostMessageServiceConnected(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mMessageChannelCreated;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).notifyMessageChannelReadyInternal(o0);
                case 2:
                    return;
            }
        }
    }

    /** onPostMessageServiceDisconnected()V */
    public static void onPostMessageServiceDisconnected(Object self) throws Throwable {
        return;
    }

    /** onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void onServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.support.customtabs.IPostMessageService$a.asInterface(arg2);
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService = arg1;
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).onPostMessageServiceConnected();
        return;
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService = arg1;
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).onPostMessageServiceDisconnected();
        return;
    }

    /** postMessage(Ljava/lang/String;Landroid/os/Bundle;)Z */
    public static int postMessage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mLock;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o2 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService;
                        o3 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mSessionBinder;
                        ((api.android.support.customtabs.IPostMessageService) o2).onPostMessage(o3, arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** setPackageName(Ljava/lang/String;)V */
    public static void setPackageName(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mPackageName = arg1;
        return;
    }

    /** unbindFromContext(Landroid/content/Context;)V */
    public static void unbindFromContext(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).isBoundToService();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.Context) arg1).unbindService(self);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.browser.customtabs.PostMessageServiceConnection) self).mService = arg1;
                case 2:
                    return;
            }
        }
    }
}
