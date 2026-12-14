package androidx.browser.trusted;

/** NotificationApiHelperForO.java */
class NotificationApiHelperForO {
    private NotificationApiHelperForO() {}

    public static android.app.Notification copyNotificationOntoChannel(android.content.Context context, android.app.NotificationManager notificationManager, android.app.Notification notification, String text, String text2) {
        android.app.NotificationChannel notificationChannel = new android.app.NotificationChannel(text, (CharSequence) text2, 3);
        notificationManager.createNotificationChannel(notificationChannel);
        android.app.NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(text);
        int value = notificationChannel2.getImportance();
        if (value != 0) {
            android.app.Notification.Builder builder = android.app.Notification.Builder.recoverBuilder(context, notification);
            builder.setChannelId(text);
            return builder.build();
        }
        return null;
    }

    public static boolean isChannelEnabled(android.app.NotificationManager notificationManager, String text) {
        android.app.NotificationChannel notificationChannel = notificationManager.getNotificationChannel(text);
        if (notificationChannel == null) {
            return true;
        }
        int value = notificationChannel.getImportance();
        if (value == 0) {
            return false;
        }
        return true;
    }
}
