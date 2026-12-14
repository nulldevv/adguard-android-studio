package androidx.browser.trusted;

/** TrustedWebActivityServiceConnection.java */
public final class TrustedWebActivityServiceConnection {
    private static final String KEY_ACTIVE_NOTIFICATIONS = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";
    private static final String KEY_CHANNEL_NAME = "android.support.customtabs.trusted.CHANNEL_NAME";
    private static final String KEY_NOTIFICATION = "android.support.customtabs.trusted.NOTIFICATION";
    private static final String KEY_NOTIFICATION_SUCCESS = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";
    private static final String KEY_PLATFORM_ID = "android.support.customtabs.trusted.PLATFORM_ID";
    private static final String KEY_PLATFORM_TAG = "android.support.customtabs.trusted.PLATFORM_TAG";
    private final android.content.ComponentName mComponentName;
    private final android.support.customtabs.trusted.b mService;

    public TrustedWebActivityServiceConnection(android.support.customtabs.trusted.b item, android.content.ComponentName componentName) {
        this.mService = item;
        this.mComponentName = componentName;
    }

    public static void ensureBundleContains(android.os.Bundle bundle, String text) {
        boolean flag = ((android.os.BaseBundle) bundle).containsKey(text);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Bundle must contain ");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    private static android.support.customtabs.trusted.a wrapCallback(androidx.browser.trusted.TrustedWebActivityCallback trustedWebActivityCallback) {
        if (trustedWebActivityCallback != null) {
            androidx.browser.trusted.TrustedWebActivityServiceConnection$1 item = new androidx.browser.trusted.TrustedWebActivityServiceConnection$1(trustedWebActivityCallback);
            return item;
        }
        return null;
    }

    public boolean areNotificationsEnabled(String text) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs notificationsEnabledArgs = new androidx.browser.trusted.TrustedWebActivityServiceConnection$NotificationsEnabledArgs(text);
        android.os.Bundle bundle = notificationsEnabledArgs.toBundle();
        android.support.customtabs.trusted.b item = this.mService;
        android.os.Bundle bundle2 = item.areNotificationsEnabled(bundle);
        androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs resultArgs = androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs.fromBundle(bundle2);
        return resultArgs.success;
    }

    public void cancel(String text, int value) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs cancelNotificationArgs = new androidx.browser.trusted.TrustedWebActivityServiceConnection$CancelNotificationArgs(text, value);
        android.os.Bundle bundle = cancelNotificationArgs.toBundle();
        android.support.customtabs.trusted.b item = this.mService;
        item.cancelNotification(bundle);
    }

    public android.os.Parcelable[] getActiveNotifications() {
        android.support.customtabs.trusted.b item = this.mService;
        android.os.Bundle bundle = item.getActiveNotifications();
        androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs activeNotificationsArgs = androidx.browser.trusted.TrustedWebActivityServiceConnection$ActiveNotificationsArgs.fromBundle(bundle);
        return activeNotificationsArgs.notifications;
    }

    public android.content.ComponentName getComponentName() {
        return this.mComponentName;
    }

    public android.graphics.Bitmap getSmallIconBitmap() {
        android.support.customtabs.trusted.b item = this.mService;
        android.os.Bundle bundle = item.getSmallIconBitmap();
        android.os.Parcelable parcelable = bundle.getParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP");
        return (android.graphics.Bitmap) parcelable;
    }

    public int getSmallIconId() {
        android.support.customtabs.trusted.b item = this.mService;
        return item.getSmallIconId();
    }

    public boolean notify(String text, int value, android.app.Notification notification, String text2) {
        androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs notifyNotificationArgs = new androidx.browser.trusted.TrustedWebActivityServiceConnection$NotifyNotificationArgs(text, value, notification, text2);
        android.os.Bundle bundle = notifyNotificationArgs.toBundle();
        android.support.customtabs.trusted.b item = this.mService;
        android.os.Bundle bundle2 = item.notifyNotificationWithChannel(bundle);
        androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs resultArgs = androidx.browser.trusted.TrustedWebActivityServiceConnection$ResultArgs.fromBundle(bundle2);
        return resultArgs.success;
    }

    public android.os.Bundle sendExtraCommand(String text, android.os.Bundle bundle, androidx.browser.trusted.TrustedWebActivityCallback trustedWebActivityCallback) {
        android.support.customtabs.trusted.a item = androidx.browser.trusted.TrustedWebActivityServiceConnection.wrapCallback(trustedWebActivityCallback);
        if (item != null) {
            android.os.IBinder iBinder = ((android.os.IInterface) item).asBinder();
            android.support.customtabs.trusted.b item2 = this.mService;
            return item2.extraCommand(text, bundle, iBinder);
        }
        android.support.customtabs.trusted.b item3 = this.mService;
        return item3.extraCommand(text, bundle, (android.os.IBinder) null);
    }
}
