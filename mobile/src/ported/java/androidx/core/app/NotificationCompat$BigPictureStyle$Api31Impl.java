package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$BigPictureStyle$Api31Impl {
    private NotificationCompat$BigPictureStyle$Api31Impl() {}

    public static void setBigPicture(android.app.Notification.BigPictureStyle bigPictureStyle, android.graphics.drawable.Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    public static void setContentDescription(android.app.Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    public static void showBigPictureWhenCollapsed(android.app.Notification.BigPictureStyle bigPictureStyle, boolean flag) {
        bigPictureStyle.showBigPictureWhenCollapsed(flag);
    }
}
