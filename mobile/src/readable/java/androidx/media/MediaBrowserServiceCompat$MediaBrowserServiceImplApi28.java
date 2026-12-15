package androidx.media;

import androidx.media.MediaBrowserServiceCompat$ConnectionRecord;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26;
import androidx.media.MediaSessionManager$RemoteUserInfo;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi28 extends MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 {
    final MediaBrowserServiceCompat this$0;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi28(MediaBrowserServiceCompat this$0) {
        super(this$0);
        this.this$0 = this$0;
    }

    public MediaSessionManager$RemoteUserInfo getCurrentBrowserInfo() {
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        MediaBrowserServiceCompat$ConnectionRecord connectionRecord = mediaBrowserServiceCompat.mCurConnection;
        if (connectionRecord != null) {
            return connectionRecord == mediaBrowserServiceCompat.mConnectionFromFwk ? new MediaSessionManager$RemoteUserInfo(super.mServiceFwk.getCurrentBrowserInfo()) : connectionRecord.browserInfo;
        } else {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }
}
