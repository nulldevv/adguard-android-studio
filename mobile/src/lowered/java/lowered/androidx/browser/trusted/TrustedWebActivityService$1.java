package lowered.androidx.browser.trusted;

/** TrustedWebActivityService.java (androidx.browser.trusted.TrustedWebActivityService$1) */
public final class TrustedWebActivityService$1 {
    /** Landroidx/browser/trusted/TrustedWebActivityService; */
    public Object this$0;

    /** <init>(Landroidx/browser/trusted/TrustedWebActivityService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0 = arg1;
        ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a) self).$init();
        return;
    }

    /** checkCaller()V */
    public static void checkCaller(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
                    i1 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).mVerifiedUid;
                    i2 = -1;
                    if (i1 != i2) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    i1 = api.android.os.Binder.getCallingUid();
                    o0 = ((api.android.content.pm.PackageManager) o0).getPackagesForUid(i1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = new api.java.lang.String[i1];
                case 3:
                    o2 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
                    o2 = ((api.androidx.browser.trusted.TrustedWebActivityService) o2).getTokenStore();
                    o2 = ((api.androidx.browser.trusted.TokenStore) o2).load();
                    o3 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
                    o3 = ((api.android.content.Context) o3).getPackageManager();
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    i4 = java.lang.reflect.Array.getLength(o0);
                case 5:
                    if (i1 >= i4) { block = 9; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i1];
                    i5 = ((api.androidx.browser.trusted.Token) o2).matches(o5, o3);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
                    i1 = api.android.os.Binder.getCallingUid();
                    ((api.androidx.browser.trusted.TrustedWebActivityService) o0).mVerifiedUid = i1;
                    block = 9; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
                    i0 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).mVerifiedUid;
                    i1 = api.android.os.Binder.getCallingUid();
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = api.java.lang.SecurityException.$allocate();
                    o1 = "Caller is not verified as Trusted Web Activity provider.";
                    ((api.java.lang.SecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** areNotificationsEnabled(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object areNotificationsEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        arg1 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs.fromBundle(arg1);
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs) arg1).channelName;
        iA1 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onAreNotificationsEnabled(arg1);
        o0 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs.$allocate();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs) o0).$init(iA1);
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs) o0).toBundle();
        return arg1;
    }

    /** cancelNotification(Landroid/os/Bundle;)V */
    public static void cancelNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        arg1 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs.fromBundle(arg1);
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        o1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs) arg1).platformTag;
        iA1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs) arg1).platformId;
        ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onCancelNotification(o1, iA1);
        return;
    }

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/IBinder;)Landroid/os/Bundle; */
    public static Object extraCommand(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        arg3 = api.androidx.browser.trusted.TrustedWebActivityCallbackRemote.fromBinder(arg3);
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onExtraCommand(arg1, arg2, arg3);
        return arg1;
    }

    /** getActiveNotifications()Landroid/os/Bundle; */
    public static Object getActiveNotifications(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        o0 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs.$allocate();
        o1 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        o1 = ((api.androidx.browser.trusted.TrustedWebActivityService) o1).onGetActiveNotifications();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs) o0).$init(o1);
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs) o0).toBundle();
        return o0;
    }

    /** getSmallIconBitmap()Landroid/os/Bundle; */
    public static Object getSmallIconBitmap(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onGetSmallIconBitmap();
        return o0;
    }

    /** getSmallIconId()I */
    public static int getSmallIconId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        i0 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onGetSmallIconId();
        return i0;
    }

    /** notifyNotificationWithChannel(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object notifyNotificationWithChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).checkCaller();
        arg1 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs.fromBundle(arg1);
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService$1) self).this$0;
        o1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs) arg1).platformTag;
        i2 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs) arg1).platformId;
        o3 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs) arg1).notification;
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs) arg1).channelName;
        iA1 = ((api.androidx.browser.trusted.TrustedWebActivityService) o0).onNotifyNotificationWithChannel(o1, i2, o3, arg1);
        o0 = api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs.$allocate();
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs) o0).$init(iA1);
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs) o0).toBundle();
        return arg1;
    }
}
