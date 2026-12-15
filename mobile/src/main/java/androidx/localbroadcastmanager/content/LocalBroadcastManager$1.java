package androidx.localbroadcastmanager.content;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/** LocalBroadcastManager.java */
class LocalBroadcastManager$1 extends Handler {
    final LocalBroadcastManager this$0;

    public LocalBroadcastManager$1(LocalBroadcastManager this$0, Looper looper) {
        super(looper);
        this.this$0 = this$0;
    }

    public void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
        } else {
            this.this$0.executePendingBroadcasts();
        }
    }
}
