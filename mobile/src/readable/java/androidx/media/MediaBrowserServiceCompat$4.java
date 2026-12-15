package androidx.media;

import android.os.Bundle;
import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat$Result;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$4 extends MediaBrowserServiceCompat$Result {
    final MediaBrowserServiceCompat this$0;
    final ResultReceiver val$receiver;

    public MediaBrowserServiceCompat$4(MediaBrowserServiceCompat this$0, Object value, ResultReceiver val$receiver) {
        super(value);
        this.this$0 = this$0;
        this.val$receiver = val$receiver;
    }

    public void onErrorSent(Bundle bundle) {
        this.val$receiver.b(-1, bundle);
    }

    public void onProgressUpdateSent(Bundle bundle) {
        this.val$receiver.b(1, bundle);
    }

    public void onResultSent(Bundle bundle) {
        this.val$receiver.b(0, bundle);
    }

    public void onResultSent(Object value) {
        this.onResultSent((Bundle)value);
    }
}
