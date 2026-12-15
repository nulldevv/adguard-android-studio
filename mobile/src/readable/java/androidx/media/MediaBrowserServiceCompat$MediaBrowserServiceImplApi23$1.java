package androidx.media;

import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import androidx.media.MediaBrowserServiceCompat$Result;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1 extends MediaBrowserServiceCompat$Result {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 this$1;
    final MediaBrowserServiceCompat$ResultWrapper val$resultWrapper;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1(
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 var1, Object var2, MediaBrowserServiceCompat$ResultWrapper var3
    ) {
        super(var2);
        this.this$1 = var1;
        this.val$resultWrapper = var3;
    }

    public void detach() {
        this.val$resultWrapper.detach();
    }

    public void onResultSent(MediaBrowserCompat$MediaItem mediaItem) {
        if (mediaItem == null) {
            this.val$resultWrapper.sendResult(null);
        } else {
            Parcel parcel = Parcel.obtain();
            mediaItem.writeToParcel(parcel, 0);
            this.val$resultWrapper.sendResult(parcel);
        }
    }

    public void onResultSent(Object value) {
        this.onResultSent((MediaBrowserCompat$MediaItem)value);
    }
}
