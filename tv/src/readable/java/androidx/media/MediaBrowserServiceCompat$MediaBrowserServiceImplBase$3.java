package androidx.media;

import android.os.Bundle;
import androidx.media.MediaBrowserServiceCompat$ConnectionRecord;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase;
import androidx.media.MediaSessionManager$RemoteUserInfo;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3 implements Runnable {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplBase this$1;
    final Bundle val$options;
    final String val$parentId;
    final MediaSessionManager$RemoteUserInfo val$remoteUserInfo;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3(MediaBrowserServiceCompat$MediaBrowserServiceImplBase this$1, MediaSessionManager$RemoteUserInfo val$remoteUserInfo, String val$parentId, Bundle val$options) {
        this.this$1 = this$1;
        this.val$remoteUserInfo = val$remoteUserInfo;
        this.val$parentId = val$parentId;
        this.val$options = val$options;
    }

    public void run() {
        for (int index = 0; index < this.this$1.this$0.mConnections.size(); index++) {
            MediaBrowserServiceCompat$ConnectionRecord connectionRecord = (MediaBrowserServiceCompat$ConnectionRecord)this.this$1.this$0.mConnections.valueAt(index);
            if (connectionRecord.browserInfo.equals(this.val$remoteUserInfo)) {
                this.this$1.notifyChildrenChangedOnHandler(connectionRecord, this.val$parentId, this.val$options);
                break;
            }
        }
    }
}
