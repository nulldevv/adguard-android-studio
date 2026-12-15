package lowered.androidx.browser.customtabs;

/** CustomTabsClient.java (androidx.browser.customtabs.CustomTabsClient) */
public final class CustomTabsClient {
    public static final String TAG = "CustomTabsClient";
    /** Landroid/content/Context; */
    public Object mApplicationContext;
    /** Landroid/support/customtabs/b; */
    public Object mService;
    /** Landroid/content/ComponentName; */
    public Object mServiceComponentName;

    /** <init>(Landroid/support/customtabs/b;Landroid/content/ComponentName;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.customtabs.CustomTabsClient) self).mService = arg1;
        ((api.androidx.browser.customtabs.CustomTabsClient) self).mServiceComponentName = arg2;
        ((api.androidx.browser.customtabs.CustomTabsClient) self).mApplicationContext = arg3;
        return;
    }

    /** bindCustomTabsService(Landroid/content/Context;Ljava/lang/String;Landroidx/browser/customtabs/CustomTabsServiceConnection;)Z */
    public static int bindCustomTabsService(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    ((api.androidx.browser.customtabs.CustomTabsServiceConnection) arg3).setApplicationContext(o0);
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.support.customtabs.action.CustomTabsService";
                    ((api.android.content.Intent) o0).$init(o1);
                    i1 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.Intent) o0).setPackage(arg2);
                case 2:
                    iA1 = 33;
                    iA0 = ((api.android.content.Context) arg1).bindService(o0, arg3, iA1);
                    return iA0;
            }
        }
    }

    /** bindCustomTabsServicePreservePriority(Landroid/content/Context;Ljava/lang/String;Landroidx/browser/customtabs/CustomTabsServiceConnection;)Z */
    public static int bindCustomTabsServicePreservePriority(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    ((api.androidx.browser.customtabs.CustomTabsServiceConnection) arg3).setApplicationContext(o0);
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.support.customtabs.action.CustomTabsService";
                    ((api.android.content.Intent) o0).$init(o1);
                    i1 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.Intent) o0).setPackage(arg2);
                case 2:
                    iA1 = 1;
                    iA0 = ((api.android.content.Context) arg1).bindService(o0, arg3, iA1);
                    return iA0;
            }
        }
    }

    /** connectAndInitialize(Landroid/content/Context;Ljava/lang/String;)Z */
    public static int connectAndInitialize(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    o1 = api.androidx.browser.customtabs.CustomTabsClient$1.$allocate();
                    ((api.androidx.browser.customtabs.CustomTabsClient$1) o1).$init(arg1);
                case 3:
                    try {
                        iA0 = api.androidx.browser.customtabs.CustomTabsClient.bindCustomTabsService(arg1, arg2, o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return iA0;
                case 5:
                    return i0;
            }
        }
    }

    /** createCallbackWrapper(Landroidx/browser/customtabs/CustomTabsCallback;)Landroid/support/customtabs/a$a; */
    public static Object createCallbackWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.browser.customtabs.CustomTabsClient$2.$allocate();
        ((api.androidx.browser.customtabs.CustomTabsClient$2) o0).$init(self, arg1);
        return o0;
    }

    /** createSessionId(Landroid/content/Context;I)Landroid/app/PendingIntent; */
    public static Object createSessionId(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) o0).$init();
        i1 = 0;
        o1 = null;
        arg1 = api.android.app.PendingIntent.getActivity(arg1, arg2, o0, i1);
        return arg1;
    }

    /** getPackageName(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String; */
    public static Object getPackageName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.browser.customtabs.CustomTabsClient.getPackageName(arg1, arg2, i0);
        return arg1;
    }

    /** getPackageName(Landroid/content/Context;Ljava/util/List;Z)Ljava/lang/String; */
    public static Object getPackageName$2(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    block = 3; continue;
                case 2:
                    o0 = arg2;
                case 3:
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "http://";
                    o2 = api.android.net.Uri.parse(o2);
                    o3 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o1).$init$2(o3, o2);
                    i2 = 0;
                    o2 = null;
                    if (arg3 != 0) { block = 8; continue; }
                case 4:
                    oA2 = ((api.android.content.pm.PackageManager) arg1).resolveActivity(o1, i2);
                    if (oA2 == null) { block = 8; continue; }
                case 5:
                    oA2 = ((api.android.content.pm.ResolveInfo) oA2).activityInfo;
                    oA2 = ((api.android.content.pm.ActivityInfo) oA2).packageName;
                    o1 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + 1;
                    ((api.java.util.ArrayList) o1).$init(i0);
                    ((api.java.util.List) o1).add(oA2);
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.java.util.List) o1).addAll(arg2);
                case 7:
                    o0 = o1;
                case 8:
                    arg2 = api.android.content.Intent.$allocate();
                    oA2 = "android.support.customtabs.action.CustomTabsService";
                    ((api.android.content.Intent) arg2).$init(oA2);
                    oA2 = ((api.java.util.List) o0).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.android.content.Intent) arg2).setPackage(o0);
                    o1 = ((api.android.content.pm.PackageManager) arg1).resolveService(arg2, i2);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    return o0;
                case 12:
                    iA0 = api.android.os.Build$VERSION.SDK_INT;
                    iA1 = 30;
                    if (iA0 < iA1) { block = 14; continue; }
                case 13:
                    arg1 = "CustomTabsClient";
                    arg2 = "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, arg2);
                case 14:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** newPendingSession(Landroid/content/Context;Landroidx/browser/customtabs/CustomTabsCallback;I)Landroidx/browser/customtabs/CustomTabsSession$PendingSession; */
    public static Object newPendingSession(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        arg1 = api.androidx.browser.customtabs.CustomTabsClient.createSessionId(arg1, arg3);
        oA2 = api.androidx.browser.customtabs.CustomTabsSession$PendingSession.$allocate();
        ((api.androidx.browser.customtabs.CustomTabsSession$PendingSession) oA2).$init(arg2, arg1);
        return oA2;
    }

    /** newSessionInternal(Landroidx/browser/customtabs/CustomTabsCallback;Landroid/app/PendingIntent;)Landroidx/browser/customtabs/CustomTabsSession; */
    public static Object newSessionInternal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).createCallbackWrapper(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    try {
                        o1 = api.android.os.Bundle.$allocate();
                        ((api.android.os.Bundle) o1).$init();
                        o2 = "android.support.customtabs.extra.SESSION_ID";
                        ((api.android.os.Bundle) o1).putParcelable(o2, arg2);
                        o2 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mService;
                        i1 = ((api.android.support.customtabs.ICustomTabsService) o2).newSessionWithExtras(arg1, o1);
                        block = 3; continue;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mService;
                        i1 = ((api.android.support.customtabs.ICustomTabsService) o1).newSession(arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = api.androidx.browser.customtabs.CustomTabsSession.$allocate();
                    o1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mService;
                    o2 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mServiceComponentName;
                    ((api.androidx.browser.customtabs.CustomTabsSession) o0).$init(o1, arg1, o2, arg2);
                case 6:
                    return o0;
            }
        }
    }

    /** attachSession(Landroidx/browser/customtabs/CustomTabsSession$PendingSession;)Landroidx/browser/customtabs/CustomTabsSession; */
    public static Object attachSession(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsSession$PendingSession) arg1).getCallback();
        arg1 = ((api.androidx.browser.customtabs.CustomTabsSession$PendingSession) arg1).getId();
        arg1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).newSessionInternal(o0, arg1);
        return arg1;
    }

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object extraCommand(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mService;
                        arg1 = ((api.android.support.customtabs.ICustomTabsService) o0).extraCommand(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** newSession(Landroidx/browser/customtabs/CustomTabsCallback;)Landroidx/browser/customtabs/CustomTabsSession; */
    public static Object newSession(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).newSessionInternal(arg1, o0);
        return arg1;
    }

    /** newSession(Landroidx/browser/customtabs/CustomTabsCallback;I)Landroidx/browser/customtabs/CustomTabsSession; */
    public static Object newSession$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mApplicationContext;
        oA2 = api.androidx.browser.customtabs.CustomTabsClient.createSessionId(o0, arg2);
        arg1 = ((api.androidx.browser.customtabs.CustomTabsClient) self).newSessionInternal(arg1, oA2);
        return arg1;
    }

    /** warmup(J)Z */
    public static int warmup(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsClient) self).mService;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o0).warmup(arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA1;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }
}
