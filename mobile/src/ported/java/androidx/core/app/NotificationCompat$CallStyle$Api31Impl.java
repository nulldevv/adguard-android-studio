package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$CallStyle$Api31Impl {
    private NotificationCompat$CallStyle$Api31Impl() {}

    public static android.app.Notification.CallStyle forIncomingCall(android.app.Person person, android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2) {
        return android.app.Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
    }

    public static android.app.Notification.CallStyle forOngoingCall(android.app.Person person, android.app.PendingIntent pendingIntent) {
        return android.app.Notification.CallStyle.forOngoingCall(person, pendingIntent);
    }

    public static android.app.Notification.CallStyle forScreeningCall(android.app.Person person, android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2) {
        return android.app.Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
    }

    public static android.app.Notification.CallStyle setAnswerButtonColorHint(android.app.Notification.CallStyle callStyle, int value) {
        return callStyle.setAnswerButtonColorHint(value);
    }

    public static android.app.Notification.Action.Builder setAuthenticationRequired(android.app.Notification.Action.Builder builder, boolean flag) {
        return builder.setAuthenticationRequired(flag);
    }

    public static android.app.Notification.CallStyle setDeclineButtonColorHint(android.app.Notification.CallStyle callStyle, int value) {
        return callStyle.setDeclineButtonColorHint(value);
    }

    public static android.app.Notification.CallStyle setIsVideo(android.app.Notification.CallStyle callStyle, boolean flag) {
        return callStyle.setIsVideo(flag);
    }

    public static android.app.Notification.CallStyle setVerificationIcon(android.app.Notification.CallStyle callStyle, android.graphics.drawable.Icon icon) {
        return callStyle.setVerificationIcon(icon);
    }

    public static android.app.Notification.CallStyle setVerificationText(android.app.Notification.CallStyle callStyle, CharSequence charSequence) {
        return callStyle.setVerificationText(charSequence);
    }
}
