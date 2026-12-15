package androidx.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat$Result;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$2 extends MediaBrowserServiceCompat$Result {
    final MediaBrowserServiceCompat this$0;
    final ResultReceiver val$receiver;

    public MediaBrowserServiceCompat$2(MediaBrowserServiceCompat this$0, Object value, ResultReceiver val$receiver) {
        super(value);
        this.this$0 = this$0;
        this.val$receiver = val$receiver;
    }

    public void onResultSent(MediaBrowserCompat$MediaItem mediaItem) {
        if ((this.getFlags() & 2) != 0) {
            this.val$receiver.b(-1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.val$receiver.b(0, bundle);
        }
    }

    public void onResultSent(Object value) {
        this.onResultSent((MediaBrowserCompat$MediaItem)value);
    }
}
