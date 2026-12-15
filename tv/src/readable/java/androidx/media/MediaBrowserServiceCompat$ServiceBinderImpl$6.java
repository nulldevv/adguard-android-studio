package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat$ConnectionRecord;
import androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl;
import androidx.media.MediaBrowserServiceCompat$ServiceCallbacks;
import io.sentry.android.core.w0;
import java.util.Iterator;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl$6 implements Runnable {
    final MediaBrowserServiceCompat$ServiceBinderImpl this$1;
    final MediaBrowserServiceCompat$ServiceCallbacks val$callbacks;
    final int val$pid;
    final String val$pkg;
    final Bundle val$rootHints;
    final int val$uid;

    public MediaBrowserServiceCompat$ServiceBinderImpl$6(MediaBrowserServiceCompat$ServiceBinderImpl this$1, MediaBrowserServiceCompat$ServiceCallbacks val$callbacks, int val$uid, String val$pkg, int val$pid, Bundle val$rootHints) {
        this.this$1 = this$1;
        this.val$callbacks = val$callbacks;
        this.val$uid = val$uid;
        this.val$pkg = val$pkg;
        this.val$pid = val$pid;
        this.val$rootHints = val$rootHints;
    }

    public void run() {
        IBinder iBinder = this.val$callbacks.asBinder();
        this.this$1.this$0.mConnections.remove(iBinder);
        Iterator iterator = this.this$1.this$0.mPendingConnections.iterator();
        MediaBrowserServiceCompat$ConnectionRecord connectionRecord = null;

        while (iterator.hasNext()) {
            MediaBrowserServiceCompat$ConnectionRecord connectionRecord2 = (MediaBrowserServiceCompat$ConnectionRecord)iterator.next();
            if (connectionRecord2.uid == this.val$uid) {
                if (TextUtils.isEmpty(this.val$pkg) || this.val$pid <= 0) {
                    connectionRecord = new MediaBrowserServiceCompat$ConnectionRecord(this.this$1.this$0, connectionRecord2.pkg, connectionRecord2.pid, connectionRecord2.uid, this.val$rootHints, this.val$callbacks);
                }

                iterator.remove();
            }
        }

        MediaBrowserServiceCompat$ConnectionRecord connectionRecord3 = connectionRecord;
        if (connectionRecord == null) {
            connectionRecord3 = new MediaBrowserServiceCompat$ConnectionRecord(this.this$1.this$0, this.val$pkg, this.val$pid, this.val$uid, this.val$rootHints, this.val$callbacks);
        }

        this.this$1.this$0.mConnections.put(iBinder, connectionRecord3);

        try {
            iBinder.linkToDeath(connectionRecord3, 0);
        } catch (RemoteException remoteException) {
            w0.f("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
