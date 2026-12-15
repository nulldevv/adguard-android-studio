package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaBrowserCompat$d;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$d$a extends MediaBrowser.ItemCallback {
    public final MediaBrowserCompat$d a;

    public MediaBrowserCompat$d$a(MediaBrowserCompat$d mediaBrowserCompat$d) {
        this.a = mediaBrowserCompat$d;
    }

    public void onError(String string) {
        this.a.a(string);
    }

    public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
        this.a.b(MediaBrowserCompat$MediaItem.a(mediaItem));
    }
}
