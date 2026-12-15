package androidx.media;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26;
import androidx.media.MediaBrowserServiceCompat$ResultWrapper;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 extends MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 this$1;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26(MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26, Context context) {
        super(mediaBrowserServiceCompat$MediaBrowserServiceImplApi26, context);
        this.this$1 = mediaBrowserServiceCompat$MediaBrowserServiceImplApi26;
    }

    public void onLoadChildren(String string2, MediaBrowserService.Result result, Bundle bundle) {
        MediaSessionCompat.b(bundle);
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26 = this.this$1;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = mediaBrowserServiceCompat$MediaBrowserServiceImplApi26.this$0;
        mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
        mediaBrowserServiceCompat$MediaBrowserServiceImplApi26.onLoadChildren(string2, new MediaBrowserServiceCompat$ResultWrapper(result), bundle);
        this.this$1.this$0.mCurConnection = null;
    }
}
