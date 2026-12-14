package androidx.core.app;

/** NotificationChannelCompat.java */
class NotificationChannelCompat$Api26Impl {
    private NotificationChannelCompat$Api26Impl() {}

    public static boolean canBypassDnd(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.canBypassDnd();
    }

    public static boolean canShowBadge(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.canShowBadge();
    }

    public static android.app.NotificationChannel createNotificationChannel(String text, CharSequence charSequence, int value) {
        return new android.app.NotificationChannel(text, charSequence, value);
    }

    public static void enableLights(android.app.NotificationChannel notificationChannel, boolean flag) {
        notificationChannel.enableLights(flag);
    }

    public static void enableVibration(android.app.NotificationChannel notificationChannel, boolean flag) {
        notificationChannel.enableVibration(flag);
    }

    public static android.media.AudioAttributes getAudioAttributes(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getAudioAttributes();
    }

    public static String getDescription(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getDescription();
    }

    public static String getGroup(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getGroup();
    }

    public static String getId(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getId();
    }

    public static int getImportance(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getImportance();
    }

    public static int getLightColor(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getLightColor();
    }

    public static int getLockscreenVisibility(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getLockscreenVisibility();
    }

    public static CharSequence getName(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getName();
    }

    public static android.net.Uri getSound(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getSound();
    }

    public static long[] getVibrationPattern(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getVibrationPattern();
    }

    public static void setDescription(android.app.NotificationChannel notificationChannel, String text) {
        notificationChannel.setDescription(text);
    }

    public static void setGroup(android.app.NotificationChannel notificationChannel, String text) {
        notificationChannel.setGroup(text);
    }

    public static void setLightColor(android.app.NotificationChannel notificationChannel, int value) {
        notificationChannel.setLightColor(value);
    }

    public static void setShowBadge(android.app.NotificationChannel notificationChannel, boolean flag) {
        notificationChannel.setShowBadge(flag);
    }

    public static void setSound(android.app.NotificationChannel notificationChannel, android.net.Uri uri, android.media.AudioAttributes audioAttributes) {
        notificationChannel.setSound(uri, audioAttributes);
    }

    public static void setVibrationPattern(android.app.NotificationChannel notificationChannel, long[] array) {
        notificationChannel.setVibrationPattern(array);
    }

    public static boolean shouldShowLights(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.shouldShowLights();
    }

    public static boolean shouldVibrate(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.shouldVibrate();
    }
}
