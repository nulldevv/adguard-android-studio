package androidx.core.app;

/** NotificationCompat.java */
public final class NotificationCompat$BubbleMetadata {
    private static final int FLAG_AUTO_EXPAND_BUBBLE = 1;
    private static final int FLAG_SUPPRESS_NOTIFICATION = 2;
    private android.app.PendingIntent mDeleteIntent;
    private int mDesiredHeight;
    private int mDesiredHeightResId;
    private int mFlags;
    private androidx.core.graphics.drawable.IconCompat mIcon;
    private android.app.PendingIntent mPendingIntent;
    private String mShortcutId;

    private NotificationCompat$BubbleMetadata(android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2, androidx.core.graphics.drawable.IconCompat iconCompat, int value, int value2, int value3, String text) {
        this.mPendingIntent = pendingIntent;
        this.mIcon = iconCompat;
        this.mDesiredHeight = value;
        this.mDesiredHeightResId = value2;
        this.mDeleteIntent = pendingIntent2;
        this.mFlags = value3;
        this.mShortcutId = text;
    }

    public NotificationCompat$BubbleMetadata(android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2, androidx.core.graphics.drawable.IconCompat iconCompat, int value, int value2, int value3, String text, androidx.core.app.NotificationCompat$1 item) {
        this(pendingIntent, pendingIntent2, iconCompat, value, value2, value3, text);
    }

    public static androidx.core.app.NotificationCompat$BubbleMetadata fromPlatform(android.app.Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            int value = android.os.Build.VERSION.SDK_INT;
            if (value < 30) {
                if (value != 29) {
                    return null;
                }
                return androidx.core.app.NotificationCompat$BubbleMetadata$Api29Impl.fromPlatform(bubbleMetadata);
            }
            return androidx.core.app.NotificationCompat$BubbleMetadata$Api30Impl.fromPlatform(bubbleMetadata);
        }
        return null;
    }

    public static android.app.Notification.BubbleMetadata toPlatform(androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            int value = android.os.Build.VERSION.SDK_INT;
            if (value < 30) {
                if (value != 29) {
                    return null;
                }
                return androidx.core.app.NotificationCompat$BubbleMetadata$Api29Impl.toPlatform(bubbleMetadata);
            }
            return androidx.core.app.NotificationCompat$BubbleMetadata$Api30Impl.toPlatform(bubbleMetadata);
        }
        return null;
    }

    public boolean getAutoExpandBubble() {
        int value = this.mFlags;
        int value2 = (value & 1);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public android.app.PendingIntent getDeleteIntent() {
        return this.mDeleteIntent;
    }

    public int getDesiredHeight() {
        return this.mDesiredHeight;
    }

    public int getDesiredHeightResId() {
        return this.mDesiredHeightResId;
    }

    public androidx.core.graphics.drawable.IconCompat getIcon() {
        return this.mIcon;
    }

    public android.app.PendingIntent getIntent() {
        return this.mPendingIntent;
    }

    public String getShortcutId() {
        return this.mShortcutId;
    }

    public boolean isNotificationSuppressed() {
        int value = this.mFlags;
        int value2 = (value & 2);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void setFlags(int value) {
        this.mFlags = value;
    }
}
