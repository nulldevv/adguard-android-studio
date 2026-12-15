package androidx.media;

import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi23 extends MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 {
    final MediaBrowserServiceCompat this$0;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi23(MediaBrowserServiceCompat this$0) {
        super(this$0);
        this.this$0 = this$0;
    }

    public void onCreate() {
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23 mediaBrowserServiceApi23 = new MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23(
            this, this.this$0
        );
        super.mServiceFwk = mediaBrowserServiceApi23;
        mediaBrowserServiceApi23.onCreate();
    }

    public void onLoadItem(String text, MediaBrowserServiceCompat$ResultWrapper resultWrapper) {
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1 value = new MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1(this, text, resultWrapper);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
        mediaBrowserServiceCompat.onLoadItem(text, value);
        this.this$0.mCurConnection = null;
    }
}
