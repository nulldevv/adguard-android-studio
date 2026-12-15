package lowered.androidx.browser.customtabs;

/** CustomTabsSession.java (androidx.browser.customtabs.CustomTabsSession) */
public final class CustomTabsSession {
    public static final String TAG = "CustomTabsSession";
    /** Landroid/support/customtabs/a; */
    public Object mCallback;
    /** Landroid/content/ComponentName; */
    public Object mComponentName;
    /** Landroid/app/PendingIntent; */
    public Object mId;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroid/support/customtabs/b; */
    public Object mService;

    /** <init>(Landroid/support/customtabs/b;Landroid/support/customtabs/a;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.browser.customtabs.CustomTabsSession) self).mLock = o0;
        ((api.androidx.browser.customtabs.CustomTabsSession) self).mService = arg1;
        ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback = arg2;
        ((api.androidx.browser.customtabs.CustomTabsSession) self).mComponentName = arg3;
        ((api.androidx.browser.customtabs.CustomTabsSession) self).mId = arg4;
        return;
    }

    /** addIdToBundle(Landroid/os/Bundle;)V */
    public static void addIdToBundle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "android.support.customtabs.extra.SESSION_ID";
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** createBundleWithId(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object createBundleWithId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.os.Bundle) o0).putAll(arg1);
                case 2:
                    ((api.androidx.browser.customtabs.CustomTabsSession) self).addIdToBundle(o0);
                    return o0;
            }
        }
    }

    /** createMockSessionForTesting(Landroid/content/ComponentName;)Landroidx/browser/customtabs/CustomTabsSession; */
    public static Object createMockSessionForTesting(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.androidx.browser.customtabs.CustomTabsSession.$allocate();
        o1 = api.androidx.browser.customtabs.CustomTabsSession$MockSession.$allocate();
        ((api.androidx.browser.customtabs.CustomTabsSession$MockSession) o1).$init();
        o2 = api.androidx.browser.customtabs.CustomTabsSessionToken$MockCallback.$allocate();
        ((api.androidx.browser.customtabs.CustomTabsSessionToken$MockCallback) o2).$init();
        i3 = 0;
        o3 = null;
        ((api.androidx.browser.customtabs.CustomTabsSession) o0).$init(o1, o2, arg1, o3);
        return o0;
    }

    /** getBinder()Landroid/os/IBinder; */
    public static Object getBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
        o0 = ((api.android.os.IInterface) o0).asBinder();
        return o0;
    }

    /** getComponentName()Landroid/content/ComponentName; */
    public static Object getComponentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mComponentName;
        return o0;
    }

    /** getId()Landroid/app/PendingIntent; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mId;
        return o0;
    }

    /** mayLaunchUrl(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z */
    public static int mayLaunchUrl(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).createBundleWithId(arg2);
                case 1:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o0).mayLaunchUrl(o1, arg1, arg2, arg3);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** postMessage(Ljava/lang/String;Landroid/os/Bundle;)I */
    public static int postMessage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).createBundleWithId(arg2);
                    o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o1).postMessage(o2, arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA1 = -2;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** receiveFile(Landroid/net/Uri;ILandroid/os/Bundle;)Z */
    public static int receiveFile(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.browser.customtabs.CustomTabsSession) self).createBundleWithId(arg3);
                case 1:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o0).receiveFile(o1, arg1, arg2, arg3);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** requestPostMessageChannel(Landroid/net/Uri;)Z */
    public static int requestPostMessageChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mId;
                        if (o0 == null) { block = 2; continue; }
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        i2 = 0;
                        o2 = null;
                        o2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).createBundleWithId(o2);
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o0).requestPostMessageChannelWithExtras(o1, arg1, o2);
                        return iA1;
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o0).requestPostMessageChannel(o1, arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setActionButton(Landroid/graphics/Bitmap;Ljava/lang/String;)Z */
    public static int setActionButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.customaction.ICON";
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
                    arg1 = "android.support.customtabs.customaction.DESCRIPTION";
                    ((api.android.os.BaseBundle) o0).putString(arg1, arg2);
                    arg1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg1).$init();
                    arg2 = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
                    ((api.android.os.Bundle) arg1).putBundle(arg2, o0);
                    ((api.androidx.browser.customtabs.CustomTabsSession) self).addIdToBundle(o0);
                case 1:
                    try {
                        arg2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) arg2).updateVisuals(o0, arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setSecondaryToolbarViews(Landroid/widget/RemoteViews;[ILandroid/app/PendingIntent;)Z */
    public static int setSecondaryToolbarViews(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
                    arg1 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
                    ((api.android.os.BaseBundle) o0).putIntArray(arg1, arg2);
                    arg1 = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
                    ((api.android.os.Bundle) o0).putParcelable(arg1, arg3);
                    ((api.androidx.browser.customtabs.CustomTabsSession) self).addIdToBundle(o0);
                case 1:
                    try {
                        arg1 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        arg2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) arg1).updateVisuals(arg2, o0);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setToolbarItem(ILandroid/graphics/Bitmap;Ljava/lang/String;)Z */
    public static int setToolbarItem(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android.support.customtabs.customaction.ID";
                    ((api.android.os.BaseBundle) o0).putInt(o1, arg1);
                    oA1 = "android.support.customtabs.customaction.ICON";
                    ((api.android.os.Bundle) o0).putParcelable(oA1, arg2);
                    oA1 = "android.support.customtabs.customaction.DESCRIPTION";
                    ((api.android.os.BaseBundle) o0).putString(oA1, arg3);
                    oA1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) oA1).$init();
                    arg2 = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
                    ((api.android.os.Bundle) oA1).putBundle(arg2, o0);
                    ((api.androidx.browser.customtabs.CustomTabsSession) self).addIdToBundle(oA1);
                case 1:
                    try {
                        arg2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        arg3 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        arg1 = ((api.android.support.customtabs.ICustomTabsService) arg2).updateVisuals(arg3, oA1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** validateRelationship(ILandroid/net/Uri;Landroid/os/Bundle;)Z */
    public static int validateRelationship(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 < i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg3 = ((api.androidx.browser.customtabs.CustomTabsSession) self).createBundleWithId(arg3);
                case 4:
                    try {
                        o0 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mService;
                        o2 = ((api.androidx.browser.customtabs.CustomTabsSession) self).mCallback;
                        arg1 = ((api.android.support.customtabs.ICustomTabsService) o0).validateRelationship(o2, arg1, arg2, arg3);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    return i1;
            }
        }
    }
}
