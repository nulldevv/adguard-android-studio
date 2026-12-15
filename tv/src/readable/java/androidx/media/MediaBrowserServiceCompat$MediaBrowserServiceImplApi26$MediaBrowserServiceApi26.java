package androidx.media;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService.Result;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 extends MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 this$1;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26(MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 this$1, Context context) {
        super(this$1, context);
        this.this$1 = this$1;
    }

    public void onLoadChildren(String text, Result result, Bundle bundle) {
        MediaSessionCompat.a(bundle);
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 mediaBrowserServiceImplApi26 = this.this$1;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = mediaBrowserServiceImplApi26.this$0;
        mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
        mediaBrowserServiceImplApi26.onLoadChildren(text, new MediaBrowserServiceCompat$ResultWrapper(result), bundle);
        this.this$1.this$0.mCurConnection = null;
    }
}
