package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import androidx.media.MediaBrowserServiceCompat$ConnectionRecord;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2 implements Runnable {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplBase this$1;
    final Bundle val$options;
    final String val$parentId;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2(MediaBrowserServiceCompat$MediaBrowserServiceImplBase this$1, String val$parentId, Bundle val$options) {
        this.this$1 = this$1;
        this.val$parentId = val$parentId;
        this.val$options = val$options;
    }

    public void run() {
        for (Object elementOfvar2 : this.this$1.this$0.mConnections.keySet()) {
            IBinder iBinder = (IBinder) elementOfvar2;
            MediaBrowserServiceCompat$ConnectionRecord connectionRecord = (MediaBrowserServiceCompat$ConnectionRecord)this.this$1.this$0.mConnections.get(iBinder);
            this.this$1.notifyChildrenChangedOnHandler(connectionRecord, this.val$parentId, this.val$options);
        }
    }
}
