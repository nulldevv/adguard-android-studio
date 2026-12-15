package androidx.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat$Result;
import java.util.List;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$3 extends MediaBrowserServiceCompat$Result {
    final MediaBrowserServiceCompat this$0;
    final ResultReceiver val$receiver;

    public MediaBrowserServiceCompat$3(MediaBrowserServiceCompat this$0, Object value, ResultReceiver val$receiver) {
        super(value);
        this.this$0 = this$0;
        this.val$receiver = val$receiver;
    }

    public void onResultSent(Object value) {
        this.onResultSent((List)value);
    }

    public void onResultSent(List list) {
        if ((this.getFlags() & 4) == 0 && list != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[])list.toArray(new MediaBrowserCompat$MediaItem[0]));
            this.val$receiver.b(0, bundle);
        } else {
            this.val$receiver.b(-1, null);
        }
    }
}
