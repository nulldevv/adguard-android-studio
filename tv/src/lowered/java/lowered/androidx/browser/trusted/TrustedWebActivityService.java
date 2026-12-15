package lowered.androidx.browser.trusted;

/** TrustedWebActivityService.java (androidx.browser.trusted.TrustedWebActivityService) */
public abstract class TrustedWebActivityService {
    public static final String ACTION_TRUSTED_WEB_ACTIVITY_SERVICE = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";
    public static final String KEY_SMALL_ICON_BITMAP = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";
    public static final String KEY_SUCCESS = "androidx.browser.trusted.SUCCESS";
    public static final String META_DATA_NAME_SMALL_ICON = "android.support.customtabs.trusted.SMALL_ICON";
    public static final int SMALL_ICON_NOT_SET = -1;
    /** Landroid/support/customtabs/trusted/b$a; */
    public Object mBinder;
    /** Landroid/app/NotificationManager; */
    public Object mNotificationManager;
    public int mVerifiedUid;

    /** getTokenStore()Landroidx/browser/trusted/TokenStore; */
    public abstract Object getTokenStore();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.app.Service) self).$init();
        i0 = -1;
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).mVerifiedUid = i0;
        o0 = api.androidx.browser.trusted.TrustedWebActivityService$1.$allocate();
        ((api.androidx.browser.trusted.TrustedWebActivityService$1) o0).$init(self);
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).mBinder = o0;
        return;
    }

    /** channelNameToId(Ljava/lang/String;)Ljava/lang/String; */
    public static Object channelNameToId(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.java.util.Locale.ROOT;
        arg1 = ((api.java.lang.String) arg1).toLowerCase(o1);
        i1 = 32;
        i2 = 95;
        arg1 = ((api.java.lang.String) arg1).replace(i1, i2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "_channel_id";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** ensureOnCreateCalled()V */
    public static void ensureOnCreateCalled(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onAreNotificationsEnabled(Ljava/lang/String;)Z */
    public static int onAreNotificationsEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.browser.trusted.TrustedWebActivityService) self).ensureOnCreateCalled();
                    o0 = api.androidx.core.app.NotificationManagerCompat.from(self);
                    i0 = ((api.androidx.core.app.NotificationManagerCompat) o0).areNotificationsEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
                    arg1 = api.androidx.browser.trusted.TrustedWebActivityService.channelNameToId(arg1);
                    iA1 = api.androidx.browser.trusted.NotificationApiHelperForO.isChannelEnabled(o0, arg1);
                    return iA1;
            }
        }
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mBinder;
        return arg1;
    }

    /** onCancelNotification(Ljava/lang/String;I)V */
    public static void onCancelNotification(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).ensureOnCreateCalled();
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
        ((api.android.app.NotificationManager) o0).cancel(arg1, arg2);
        return;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Service) self).$parent$onCreate();
        o0 = "notification";
        o0 = ((api.android.content.Context) self).getSystemService(o0);
        o0 = bridge.Runtime.cast(o0, api.android.app.NotificationManager.class);
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager = o0;
        return;
    }

    /** onExtraCommand(Ljava/lang/String;Landroid/os/Bundle;Landroidx/browser/trusted/TrustedWebActivityCallbackRemote;)Landroid/os/Bundle; */
    public static Object onExtraCommand(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onGetActiveNotifications()[Landroid/os/Parcelable; */
    public static Object onGetActiveNotifications(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).ensureOnCreateCalled();
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
        o0 = api.androidx.browser.trusted.NotificationApiHelperForM.getActiveNotifications(o0);
        return o0;
    }

    /** onGetSmallIconBitmap()Landroid/os/Bundle; */
    public static Object onGetSmallIconBitmap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).onGetSmallIconId();
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    i2 = -1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.android.content.Context) self).getResources();
                    o0 = api.android.graphics.BitmapFactory.decodeResource(o2, i0);
                    o2 = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";
                    ((api.android.os.Bundle) o1).putParcelable(o2, o0);
                    return o1;
            }
        }
    }

    /** onGetSmallIconId()I */
    public static int onGetSmallIconId(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                case 1:
                    try {
                        o1 = ((api.android.content.Context) self).getPackageManager();
                        o2 = api.android.content.ComponentName.$allocate();
                        o3 = ((api.java.lang.Object) self).$getClass();
                        ((api.android.content.ComponentName) o2).$init$2(self, o3);
                        i3 = 128;
                        o1 = ((api.android.content.pm.PackageManager) o1).getServiceInfo(o2, i3);
                        o1 = ((api.android.content.pm.ServiceInfo) o1).metaData;
                        if (o1 != null) { block = 3; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        return i0;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = "android.support.customtabs.trusted.SMALL_ICON";
                        i0 = ((api.android.os.BaseBundle) o1).getInt(o2, i0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    return i0;
            }
        }
    }

    /** onNotifyNotificationWithChannel(Ljava/lang/String;ILandroid/app/Notification;Ljava/lang/String;)Z */
    public static int onNotifyNotificationWithChannel(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.browser.trusted.TrustedWebActivityService) self).ensureOnCreateCalled();
                    o0 = api.androidx.core.app.NotificationManagerCompat.from(self);
                    i0 = ((api.androidx.core.app.NotificationManagerCompat) o0).areNotificationsEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.androidx.browser.trusted.TrustedWebActivityService.channelNameToId(arg4);
                    o2 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
                    arg3 = api.androidx.browser.trusted.NotificationApiHelperForO.copyNotificationOntoChannel(self, o2, arg3, o0, arg4);
                    arg4 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
                    iA4 = api.androidx.browser.trusted.NotificationApiHelperForO.isChannelEnabled(arg4, o0);
                    if (iA4 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg4 = ((api.androidx.browser.trusted.TrustedWebActivityService) self).mNotificationManager;
                    ((api.android.app.NotificationManager) arg4).$notify(arg1, arg2, arg3);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** onUnbind(Landroid/content/Intent;)Z */
    public static int onUnbind(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = -1;
        ((api.androidx.browser.trusted.TrustedWebActivityService) self).mVerifiedUid = i0;
        iA1 = ((api.android.app.Service) self).$parent$onUnbind(arg1);
        return iA1;
    }
}
