package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$BubbleMetadata$Api29Impl {
    private NotificationCompat$BubbleMetadata$Api29Impl() {}

    public static androidx.core.app.NotificationCompat$BubbleMetadata fromPlatform(android.app.Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            android.app.PendingIntent pendingIntent = bubbleMetadata.getIntent();
            if (pendingIntent != null) {
                android.app.PendingIntent pendingIntent2 = bubbleMetadata.getIntent();
                android.graphics.drawable.Icon icon = bubbleMetadata.getIcon();
                androidx.core.graphics.drawable.IconCompat iconCompat = androidx.core.graphics.drawable.IconCompat.createFromIcon(icon);
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder = new androidx.core.app.NotificationCompat$BubbleMetadata$Builder(pendingIntent2, iconCompat);
                boolean flag = bubbleMetadata.getAutoExpandBubble();
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder2 = builder.setAutoExpandBubble(flag);
                android.app.PendingIntent pendingIntent3 = bubbleMetadata.getDeleteIntent();
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder3 = builder2.setDeleteIntent(pendingIntent3);
                boolean flag2 = bubbleMetadata.isNotificationSuppressed();
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder4 = builder3.setSuppressNotification(flag2);
                int value = bubbleMetadata.getDesiredHeight();
                if (value == 0) {
                    int value2 = bubbleMetadata.getDesiredHeightResId();
                    if (value2 == 0) {
                        return builder4.build();
                    }
                    int value3 = bubbleMetadata.getDesiredHeightResId();
                    builder4.setDesiredHeightResId(value3);
                    return builder4.build();
                }
                int value4 = bubbleMetadata.getDesiredHeight();
                builder4.setDesiredHeight(value4);
                int value5 = bubbleMetadata.getDesiredHeightResId();
                if (value5 == 0) {
                    return builder4.build();
                }
                int value6 = bubbleMetadata.getDesiredHeightResId();
                builder4.setDesiredHeightResId(value6);
                return builder4.build();
            }
            return null;
        }
        return null;
    }

    public static android.app.Notification.BubbleMetadata toPlatform(androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            android.app.PendingIntent pendingIntent = bubbleMetadata.getIntent();
            if (pendingIntent != null) {
                android.app.Notification.BubbleMetadata.Builder builder = new android.app.Notification.BubbleMetadata.Builder();
                androidx.core.graphics.drawable.IconCompat iconCompat = bubbleMetadata.getIcon();
                android.graphics.drawable.Icon icon = iconCompat.toIcon();
                android.app.Notification.BubbleMetadata.Builder builder2 = builder.setIcon(icon);
                android.app.PendingIntent pendingIntent2 = bubbleMetadata.getIntent();
                android.app.Notification.BubbleMetadata.Builder builder3 = builder2.setIntent(pendingIntent2);
                android.app.PendingIntent pendingIntent3 = bubbleMetadata.getDeleteIntent();
                android.app.Notification.BubbleMetadata.Builder builder4 = builder3.setDeleteIntent(pendingIntent3);
                boolean flag = bubbleMetadata.getAutoExpandBubble();
                android.app.Notification.BubbleMetadata.Builder builder5 = builder4.setAutoExpandBubble(flag);
                boolean flag2 = bubbleMetadata.isNotificationSuppressed();
                android.app.Notification.BubbleMetadata.Builder builder6 = builder5.setSuppressNotification(flag2);
                int value = bubbleMetadata.getDesiredHeight();
                if (value == 0) {
                    int value2 = bubbleMetadata.getDesiredHeightResId();
                    if (value2 == 0) {
                        return builder6.build();
                    }
                    int value3 = bubbleMetadata.getDesiredHeightResId();
                    builder6.setDesiredHeightResId(value3);
                    return builder6.build();
                }
                int value4 = bubbleMetadata.getDesiredHeight();
                builder6.setDesiredHeight(value4);
                int value5 = bubbleMetadata.getDesiredHeightResId();
                if (value5 == 0) {
                    return builder6.build();
                }
                int value6 = bubbleMetadata.getDesiredHeightResId();
                builder6.setDesiredHeightResId(value6);
                return builder6.build();
            }
            return null;
        }
        return null;
    }
}
