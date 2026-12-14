package androidx.core.app;

/** NotificationCompat.java */
public class NotificationCompat$CarExtender$UnreadConversation {
    private final long mLatestTimestamp;
    private final String[] mMessages;
    private final String[] mParticipants;
    private final android.app.PendingIntent mReadPendingIntent;
    private final androidx.core.app.RemoteInput mRemoteInput;
    private final android.app.PendingIntent mReplyPendingIntent;

    public NotificationCompat$CarExtender$UnreadConversation(String[] array, androidx.core.app.RemoteInput remoteInput, android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2, String[] array2, long value) {
        this.mMessages = array;
        this.mRemoteInput = remoteInput;
        this.mReadPendingIntent = pendingIntent2;
        this.mReplyPendingIntent = pendingIntent;
        this.mParticipants = array2;
        this.mLatestTimestamp = value;
    }

    public long getLatestTimestamp() {
        return this.mLatestTimestamp;
    }

    public String[] getMessages() {
        return this.mMessages;
    }

    public String getParticipant() {
        String[] array = this.mParticipants;
        int length = array.length;
        if (length <= 0) {
            return null;
        }
        String text = array[0];
        return text;
    }

    public String[] getParticipants() {
        return this.mParticipants;
    }

    public android.app.PendingIntent getReadPendingIntent() {
        return this.mReadPendingIntent;
    }

    public androidx.core.app.RemoteInput getRemoteInput() {
        return this.mRemoteInput;
    }

    public android.app.PendingIntent getReplyPendingIntent() {
        return this.mReplyPendingIntent;
    }
}
