package androidx.browser.trusted;

/** NotificationApiHelperForM.java */
public class NotificationApiHelperForM {
    private NotificationApiHelperForM() {}

    public static android.os.Parcelable[] getActiveNotifications(android.app.NotificationManager notificationManager) {
        android.service.notification.StatusBarNotification[] array = notificationManager.getActiveNotifications();
        return array;
    }
}
