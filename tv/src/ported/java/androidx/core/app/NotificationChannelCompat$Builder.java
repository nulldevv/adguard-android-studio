package androidx.core.app;

/** NotificationChannelCompat.java */
public class NotificationChannelCompat$Builder {
    private final androidx.core.app.NotificationChannelCompat mChannel;

    public NotificationChannelCompat$Builder(String text, int value) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = new androidx.core.app.NotificationChannelCompat(text, value);
        this.mChannel = notificationChannelCompat;
    }

    public androidx.core.app.NotificationChannelCompat build() {
        return this.mChannel;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setConversationId(String text, String text2) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            return this;
        }
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mParentId = text;
        notificationChannelCompat.mConversationId = text2;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setDescription(String text) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mDescription = text;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setGroup(String text) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mGroupId = text;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setImportance(int value) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mImportance = value;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setLightColor(int value) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mLightColor = value;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setLightsEnabled(boolean flag) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mLights = flag;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setName(CharSequence charSequence) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mName = charSequence;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setShowBadge(boolean flag) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mShowBadge = flag;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setSound(android.net.Uri uri, android.media.AudioAttributes audioAttributes) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mSound = uri;
        notificationChannelCompat.mAudioAttributes = audioAttributes;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setVibrationEnabled(boolean flag) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        notificationChannelCompat.mVibrationEnabled = flag;
        return this;
    }

    public androidx.core.app.NotificationChannelCompat$Builder setVibrationPattern(long[] array) {
        androidx.core.app.NotificationChannelCompat notificationChannelCompat = this.mChannel;
        if (array == null) {
            notificationChannelCompat.mVibrationEnabled = false;
            notificationChannelCompat.mVibrationPattern = array;
            return this;
        }
        int length = array.length;
        if (length <= 0) {
            notificationChannelCompat.mVibrationEnabled = false;
            notificationChannelCompat.mVibrationPattern = array;
            return this;
        }
        notificationChannelCompat.mVibrationEnabled = true;
        notificationChannelCompat.mVibrationPattern = array;
        return this;
    }
}
