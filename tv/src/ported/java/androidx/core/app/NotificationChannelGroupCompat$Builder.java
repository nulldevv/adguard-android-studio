package androidx.core.app;

/** NotificationChannelGroupCompat.java */
public class NotificationChannelGroupCompat$Builder {
    final androidx.core.app.NotificationChannelGroupCompat mGroup;

    public NotificationChannelGroupCompat$Builder(String text) {
        androidx.core.app.NotificationChannelGroupCompat notificationChannelGroupCompat = new androidx.core.app.NotificationChannelGroupCompat(text);
        this.mGroup = notificationChannelGroupCompat;
    }

    public androidx.core.app.NotificationChannelGroupCompat build() {
        return this.mGroup;
    }

    public androidx.core.app.NotificationChannelGroupCompat$Builder setDescription(String text) {
        androidx.core.app.NotificationChannelGroupCompat notificationChannelGroupCompat = this.mGroup;
        notificationChannelGroupCompat.mDescription = text;
        return this;
    }

    public androidx.core.app.NotificationChannelGroupCompat$Builder setName(CharSequence charSequence) {
        androidx.core.app.NotificationChannelGroupCompat notificationChannelGroupCompat = this.mGroup;
        notificationChannelGroupCompat.mName = charSequence;
        return this;
    }
}
