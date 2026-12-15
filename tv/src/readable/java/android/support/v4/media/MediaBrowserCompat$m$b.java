package android.support.v4.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaBrowserCompat$m$a;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$m$b extends MediaBrowserCompat$m$a {
    public final MediaBrowserCompat$m b;

    public MediaBrowserCompat$m$b(MediaBrowserCompat$m value) {
        super(value);
        this.b = value;
    }

    public void onChildrenLoaded(String text, List list, Bundle bundle) {
        MediaSessionCompat.a(bundle);
        this.b.b(text, MediaBrowserCompat$MediaItem.b(list), bundle);
    }

    public void onError(String text, Bundle bundle) {
        MediaSessionCompat.a(bundle);
        this.b.d(text, bundle);
    }
}
