package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$Builder$Api21Impl {
    private NotificationCompat$Builder$Api21Impl() {}

    public static android.media.AudioAttributes build(android.media.AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static android.media.AudioAttributes.Builder createBuilder() {
        return new android.media.AudioAttributes.Builder();
    }

    public static android.media.AudioAttributes.Builder setContentType(android.media.AudioAttributes.Builder builder, int value) {
        return builder.setContentType(value);
    }

    public static android.media.AudioAttributes.Builder setLegacyStreamType(android.media.AudioAttributes.Builder builder, int value) {
        return builder.setLegacyStreamType(value);
    }

    public static android.media.AudioAttributes.Builder setUsage(android.media.AudioAttributes.Builder builder, int value) {
        return builder.setUsage(value);
    }
}
