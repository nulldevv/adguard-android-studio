package androidx.core.app;

/** NotificationCompat.java */
public class NotificationCompat$CarExtender$UnreadConversation$Builder {
    private long mLatestTimestamp;
    private final java.util.List mMessages;
    private final String mParticipant;
    private android.app.PendingIntent mReadPendingIntent;
    private androidx.core.app.RemoteInput mRemoteInput;
    private android.app.PendingIntent mReplyPendingIntent;

    public NotificationCompat$CarExtender$UnreadConversation$Builder(String text) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mMessages = arrayList;
        this.mParticipant = text;
    }

    public androidx.core.app.NotificationCompat$CarExtender$UnreadConversation$Builder addMessage(String text) {
        if (text == null) {
            return this;
        }
        java.util.List list = this.mMessages;
        list.add((Object) text);
        return this;
    }

    public androidx.core.app.NotificationCompat$CarExtender$UnreadConversation build() {
        java.util.List list = this.mMessages;
        int value = list.size();
        String[] array = new String[value];
        Object[] array2 = list.toArray((Object[]) array);
        String[] array3 = (String[]) array2;
        String text = this.mParticipant;
        String[] array4 = new String[] {text};
        androidx.core.app.RemoteInput remoteInput = this.mRemoteInput;
        android.app.PendingIntent pendingIntent = this.mReplyPendingIntent;
        android.app.PendingIntent pendingIntent2 = this.mReadPendingIntent;
        long value2 = this.mLatestTimestamp;
        androidx.core.app.NotificationCompat$CarExtender$UnreadConversation unreadConversation = new androidx.core.app.NotificationCompat$CarExtender$UnreadConversation(array3, remoteInput, pendingIntent, pendingIntent2, array4, value2);
        return unreadConversation;
    }

    public androidx.core.app.NotificationCompat$CarExtender$UnreadConversation$Builder setLatestTimestamp(long value) {
        this.mLatestTimestamp = value;
        return this;
    }

    public androidx.core.app.NotificationCompat$CarExtender$UnreadConversation$Builder setReadPendingIntent(android.app.PendingIntent pendingIntent) {
        this.mReadPendingIntent = pendingIntent;
        return this;
    }

    public androidx.core.app.NotificationCompat$CarExtender$UnreadConversation$Builder setReplyAction(android.app.PendingIntent pendingIntent, androidx.core.app.RemoteInput remoteInput) {
        this.mRemoteInput = remoteInput;
        this.mReplyPendingIntent = pendingIntent;
        return this;
    }
}
