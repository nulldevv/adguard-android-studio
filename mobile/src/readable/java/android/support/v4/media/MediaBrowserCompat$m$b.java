package android.support.v4.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaBrowserCompat$m;
import android.support.v4.media.MediaBrowserCompat$m$a;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$m$b extends MediaBrowserCompat$m$a {
    public final MediaBrowserCompat$m b;

    public MediaBrowserCompat$m$b(MediaBrowserCompat$m mediaBrowserCompat$m) {
        super(mediaBrowserCompat$m);
        this.b = mediaBrowserCompat$m;
    }

    public void onChildrenLoaded(String string, List list, Bundle bundle) {
        MediaSessionCompat.b(bundle);
        this.b.b(string, MediaBrowserCompat$MediaItem.b(list), bundle);
    }

    public void onError(String string, Bundle bundle) {
        MediaSessionCompat.b(bundle);
        this.b.d(string, bundle);
    }
}
