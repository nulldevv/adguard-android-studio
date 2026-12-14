package androidx.localbroadcastmanager.content;

/** LocalBroadcastManager.java */
final class LocalBroadcastManager$ReceiverRecord {
    boolean broadcasting;
    boolean dead;
    final android.content.IntentFilter filter;
    final android.content.BroadcastReceiver receiver;

    public LocalBroadcastManager$ReceiverRecord(android.content.IntentFilter intentFilter, android.content.BroadcastReceiver broadcastReceiver) {
        this.filter = intentFilter;
        this.receiver = broadcastReceiver;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(128);
        stringBuilder.append("Receiver{");
        android.content.BroadcastReceiver broadcastReceiver = this.receiver;
        stringBuilder.append((Object) broadcastReceiver);
        stringBuilder.append(" filter=");
        android.content.IntentFilter intentFilter = this.filter;
        stringBuilder.append((Object) intentFilter);
        boolean flag = this.dead;
        if (!flag) {
            stringBuilder.append("}");
            return stringBuilder.toString();
        }
        stringBuilder.append(" DEAD");
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
