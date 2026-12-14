package androidx.core.app;

/** NotificationCompat.java */
public final class NotificationCompat$BubbleMetadata$Builder {
    private android.app.PendingIntent mDeleteIntent;
    private int mDesiredHeight;
    private int mDesiredHeightResId;
    private int mFlags;
    private androidx.core.graphics.drawable.IconCompat mIcon;
    private android.app.PendingIntent mPendingIntent;
    private String mShortcutId;

    public NotificationCompat$BubbleMetadata$Builder() {}

    public NotificationCompat$BubbleMetadata$Builder(android.app.PendingIntent pendingIntent, androidx.core.graphics.drawable.IconCompat iconCompat) {
        if (pendingIntent == null) {
            NullPointerException nullPointerException = new NullPointerException("Bubble requires non-null pending intent");
            throw nullPointerException;
        }
        if (iconCompat == null) {
            NullPointerException nullPointerException2 = new NullPointerException("Bubbles require non-null icon");
            throw nullPointerException2;
        }
        this.mPendingIntent = pendingIntent;
        this.mIcon = iconCompat;
    }

    public NotificationCompat$BubbleMetadata$Builder(String text) {
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (flag) {
            NullPointerException nullPointerException = new NullPointerException("Bubble requires a non-null shortcut id");
            throw nullPointerException;
        }
        this.mShortcutId = text;
    }

    private androidx.core.app.NotificationCompat$BubbleMetadata$Builder setFlag(int value, boolean flag) {
        if (!flag) {
            int value2 = this.mFlags;
            int value3 = ~value;
            int value4 = (value3 & value2);
            this.mFlags = value4;
            return this;
        }
        int value5 = this.mFlags;
        int value6 = (value | value5);
        this.mFlags = value6;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata build() {
        String text = this.mShortcutId;
        if (text != null) {
            if (text != null) {
                android.app.PendingIntent pendingIntent = this.mPendingIntent;
                android.app.PendingIntent pendingIntent2 = this.mDeleteIntent;
                androidx.core.graphics.drawable.IconCompat iconCompat = this.mIcon;
                int value = this.mDesiredHeight;
                int value2 = this.mDesiredHeightResId;
                int value3 = this.mFlags;
                androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata = new androidx.core.app.NotificationCompat$BubbleMetadata(pendingIntent, pendingIntent2, iconCompat, value, value2, value3, text, (androidx.core.app.NotificationCompat$1) null);
                int value4 = this.mFlags;
                bubbleMetadata.setFlags(value4);
                return bubbleMetadata;
            }
            androidx.core.graphics.drawable.IconCompat iconCompat2 = this.mIcon;
            if (iconCompat2 == null) {
                NullPointerException nullPointerException = new NullPointerException("Must supply an icon or shortcut for the bubble");
                throw nullPointerException;
            }
            android.app.PendingIntent pendingIntent3 = this.mPendingIntent;
            android.app.PendingIntent pendingIntent4 = this.mDeleteIntent;
            androidx.core.graphics.drawable.IconCompat iconCompat3 = this.mIcon;
            int value5 = this.mDesiredHeight;
            int value6 = this.mDesiredHeightResId;
            int value7 = this.mFlags;
            androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata2 = new androidx.core.app.NotificationCompat$BubbleMetadata(pendingIntent3, pendingIntent4, iconCompat3, value5, value6, value7, text, (androidx.core.app.NotificationCompat$1) null);
            int value8 = this.mFlags;
            bubbleMetadata2.setFlags(value8);
            return bubbleMetadata2;
        }
        android.app.PendingIntent pendingIntent5 = this.mPendingIntent;
        if (pendingIntent5 == null) {
            NullPointerException nullPointerException2 = new NullPointerException("Must supply pending intent or shortcut to bubble");
            throw nullPointerException2;
        }
        if (text != null) {
            android.app.PendingIntent pendingIntent6 = this.mPendingIntent;
            android.app.PendingIntent pendingIntent7 = this.mDeleteIntent;
            androidx.core.graphics.drawable.IconCompat iconCompat4 = this.mIcon;
            int value9 = this.mDesiredHeight;
            int value10 = this.mDesiredHeightResId;
            int value11 = this.mFlags;
            androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata3 = new androidx.core.app.NotificationCompat$BubbleMetadata(pendingIntent6, pendingIntent7, iconCompat4, value9, value10, value11, text, (androidx.core.app.NotificationCompat$1) null);
            int value12 = this.mFlags;
            bubbleMetadata3.setFlags(value12);
            return bubbleMetadata3;
        }
        androidx.core.graphics.drawable.IconCompat iconCompat5 = this.mIcon;
        if (iconCompat5 == null) {
            NullPointerException nullPointerException3 = new NullPointerException("Must supply an icon or shortcut for the bubble");
            throw nullPointerException3;
        }
        android.app.PendingIntent pendingIntent8 = this.mPendingIntent;
        android.app.PendingIntent pendingIntent9 = this.mDeleteIntent;
        androidx.core.graphics.drawable.IconCompat iconCompat6 = this.mIcon;
        int value13 = this.mDesiredHeight;
        int value14 = this.mDesiredHeightResId;
        int value15 = this.mFlags;
        androidx.core.app.NotificationCompat$BubbleMetadata bubbleMetadata4 = new androidx.core.app.NotificationCompat$BubbleMetadata(pendingIntent8, pendingIntent9, iconCompat6, value13, value14, value15, text, (androidx.core.app.NotificationCompat$1) null);
        int value16 = this.mFlags;
        bubbleMetadata4.setFlags(value16);
        return bubbleMetadata4;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setAutoExpandBubble(boolean flag) {
        this.setFlag(1, flag);
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setDeleteIntent(android.app.PendingIntent pendingIntent) {
        this.mDeleteIntent = pendingIntent;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setDesiredHeight(int value) {
        int value2 = Math.max(value, 0);
        this.mDesiredHeight = value2;
        this.mDesiredHeightResId = 0;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setDesiredHeightResId(int value) {
        this.mDesiredHeightResId = value;
        this.mDesiredHeight = 0;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setIcon(androidx.core.graphics.drawable.IconCompat iconCompat) {
        String text = this.mShortcutId;
        if (text != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
            throw illegalStateException;
        }
        if (iconCompat == null) {
            NullPointerException nullPointerException = new NullPointerException("Bubbles require non-null icon");
            throw nullPointerException;
        }
        this.mIcon = iconCompat;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setIntent(android.app.PendingIntent pendingIntent) {
        String text = this.mShortcutId;
        if (text != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
            throw illegalStateException;
        }
        if (pendingIntent == null) {
            NullPointerException nullPointerException = new NullPointerException("Bubble requires non-null pending intent");
            throw nullPointerException;
        }
        this.mPendingIntent = pendingIntent;
        return this;
    }

    public androidx.core.app.NotificationCompat$BubbleMetadata$Builder setSuppressNotification(boolean flag) {
        this.setFlag(2, flag);
        return this;
    }
}
