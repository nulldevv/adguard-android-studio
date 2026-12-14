package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$BubbleMetadata$Api30Impl {
    private NotificationCompat$BubbleMetadata$Api30Impl() {}

    public static androidx.core.app.NotificationCompat$BubbleMetadata fromPlatform(android.app.Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            String text = bubbleMetadata.getShortcutId();
            if (text == null) {
                android.app.PendingIntent pendingIntent = bubbleMetadata.getIntent();
                android.graphics.drawable.Icon icon = bubbleMetadata.getIcon();
                androidx.core.graphics.drawable.IconCompat iconCompat = androidx.core.graphics.drawable.IconCompat.createFromIcon(icon);
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder = new androidx.core.app.NotificationCompat$BubbleMetadata$Builder(pendingIntent, iconCompat);
                boolean flag = bubbleMetadata.getAutoExpandBubble();
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder2 = builder.setAutoExpandBubble(flag);
                android.app.PendingIntent pendingIntent2 = bubbleMetadata.getDeleteIntent();
                androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder3 = builder2.setDeleteIntent(pendingIntent2);
                boolean flag2 = bubbleMetadata.isNotificationSuppressed();
                builder3.setSuppressNotification(flag2);
                int value = bubbleMetadata.getDesiredHeight();
                if (value == 0) {
                    int value2 = bubbleMetadata.getDesiredHeightResId();
                    if (value2 == 0) {
                        return builder.build();
                    }
                    int value3 = bubbleMetadata.getDesiredHeightResId();
                    builder.setDesiredHeightResId(value3);
                    return builder.build();
                }
                int value4 = bubbleMetadata.getDesiredHeight();
                builder.setDesiredHeight(value4);
                int value5 = bubbleMetadata.getDesiredHeightResId();
                if (value5 == 0) {
                    return builder.build();
                }
                int value6 = bubbleMetadata.getDesiredHeightResId();
                builder.setDesiredHeightResId(value6);
                return builder.build();
            }
            String text2 = bubbleMetadata.getShortcutId();
            androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder4 = new androidx.core.app.NotificationCompat$BubbleMetadata$Builder(text2);
            boolean flag3 = bubbleMetadata.getAutoExpandBubble();
            androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder5 = builder4.setAutoExpandBubble(flag3);
            android.app.PendingIntent pendingIntent3 = bubbleMetadata.getDeleteIntent();
            androidx.core.app.NotificationCompat$BubbleMetadata$Builder builder6 = builder5.setDeleteIntent(pendingIntent3);
            boolean flag4 = bubbleMetadata.isNotificationSuppressed();
            builder6.setSuppressNotification(flag4);
            int value7 = bubbleMetadata.getDesiredHeight();
            if (value7 == 0) {
                int value8 = bubbleMetadata.getDesiredHeightResId();
                if (value8 == 0) {
                    return builder4.build();
                }
                int value9 = bubbleMetadata.getDesiredHeightResId();
                builder4.setDesiredHeightResId(value9);
                return builder4.build();
            }
            int value10 = bubbleMetadata.getDesiredHeight();
            builder4.setDesiredHeight(value10);
            int value11 = bubbleMetadata.getDesiredHeightResId();
            if (value11 == 0) {
                return builder4.build();
            }
            int value12 = bubbleMetadata.getDesiredHeightResId();
            builder4.setDesiredHeightResId(value12);
            return builder4.build();
        }
        return null;
    }

    public static android.app.Notification.BubbleMetadata toPlatform(androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata != null) {
            String text = bubbleMetadata.getShortcutId();
            if (text == null) {
                android.app.PendingIntent pendingIntent = bubbleMetadata.getIntent();
                androidx.core.graphics.drawable.IconCompat iconCompat = bubbleMetadata.getIcon();
                android.graphics.drawable.Icon icon = iconCompat.toIcon();
                android.app.Notification.BubbleMetadata.Builder builder = new android.app.Notification.BubbleMetadata.Builder(pendingIntent, icon);
                android.app.PendingIntent pendingIntent2 = bubbleMetadata.getDeleteIntent();
                android.app.Notification.BubbleMetadata.Builder builder2 = builder.setDeleteIntent(pendingIntent2);
                boolean flag = bubbleMetadata.getAutoExpandBubble();
                android.app.Notification.BubbleMetadata.Builder builder3 = builder2.setAutoExpandBubble(flag);
                boolean flag2 = bubbleMetadata.isNotificationSuppressed();
                builder3.setSuppressNotification(flag2);
                int value = bubbleMetadata.getDesiredHeight();
                if (value == 0) {
                    int value2 = bubbleMetadata.getDesiredHeightResId();
                    if (value2 == 0) {
                        return builder.build();
                    }
                    int value3 = bubbleMetadata.getDesiredHeightResId();
                    builder.setDesiredHeightResId(value3);
                    return builder.build();
                }
                int value4 = bubbleMetadata.getDesiredHeight();
                builder.setDesiredHeight(value4);
                int value5 = bubbleMetadata.getDesiredHeightResId();
                if (value5 == 0) {
                    return builder.build();
                }
                int value6 = bubbleMetadata.getDesiredHeightResId();
                builder.setDesiredHeightResId(value6);
                return builder.build();
            }
            String text2 = bubbleMetadata.getShortcutId();
            android.app.Notification.BubbleMetadata.Builder builder4 = new android.app.Notification.BubbleMetadata.Builder(text2);
            android.app.PendingIntent pendingIntent3 = bubbleMetadata.getDeleteIntent();
            android.app.Notification.BubbleMetadata.Builder builder5 = builder4.setDeleteIntent(pendingIntent3);
            boolean flag3 = bubbleMetadata.getAutoExpandBubble();
            android.app.Notification.BubbleMetadata.Builder builder6 = builder5.setAutoExpandBubble(flag3);
            boolean flag4 = bubbleMetadata.isNotificationSuppressed();
            builder6.setSuppressNotification(flag4);
            int value7 = bubbleMetadata.getDesiredHeight();
            if (value7 == 0) {
                int value8 = bubbleMetadata.getDesiredHeightResId();
                if (value8 == 0) {
                    return builder4.build();
                }
                int value9 = bubbleMetadata.getDesiredHeightResId();
                builder4.setDesiredHeightResId(value9);
                return builder4.build();
            }
            int value10 = bubbleMetadata.getDesiredHeight();
            builder4.setDesiredHeight(value10);
            int value11 = bubbleMetadata.getDesiredHeightResId();
            if (value11 == 0) {
                return builder4.build();
            }
            int value12 = bubbleMetadata.getDesiredHeightResId();
            builder4.setDesiredHeightResId(value12);
            return builder4.build();
        }
        return null;
    }
}
