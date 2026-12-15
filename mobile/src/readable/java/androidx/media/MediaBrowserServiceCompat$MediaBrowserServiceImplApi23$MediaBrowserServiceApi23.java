package androidx.media;

import android.content.Context;
import android.service.media.MediaBrowserService.Result;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 extends MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$MediaBrowserServiceApi21 {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 this$1;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23(
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 var1, Context var2
    ) {
        super(var1, var2);
        this.this$1 = var1;
    }

    public void onLoadItem(String text, Result result) {
        this.this$1.onLoadItem(text, new MediaBrowserServiceCompat$ResultWrapper(result));
    }
}
