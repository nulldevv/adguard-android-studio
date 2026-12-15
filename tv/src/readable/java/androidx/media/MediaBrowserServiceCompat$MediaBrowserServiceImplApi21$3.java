package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import androidx.media.MediaBrowserServiceCompat$ConnectionRecord;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3 implements Runnable {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 this$1;
    final Bundle val$options;
    final String val$parentId;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3(MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 this$1, String val$parentId, Bundle val$options) {
        this.this$1 = this$1;
        this.val$parentId = val$parentId;
        this.val$options = val$options;
    }

    public void run() {
        for (Object elementOfvar2 : this.this$1.this$0.mConnections.keySet()) {
            IBinder iBinder = (IBinder) elementOfvar2;
            MediaBrowserServiceCompat$ConnectionRecord connectionRecord = (MediaBrowserServiceCompat$ConnectionRecord)this.this$1.this$0.mConnections.get(iBinder);
            this.this$1.notifyChildrenChangedForCompatOnHandler(connectionRecord, this.val$parentId, this.val$options);
        }
    }
}
