package android.support.v4.media;

import android.media.browse.MediaBrowser.ConnectionCallback;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$b$a extends ConnectionCallback {
    public final MediaBrowserCompat$b a;

    public MediaBrowserCompat$b$a(MediaBrowserCompat$b value) {
        this.a = value;
    }

    public void onConnected() {
        MediaBrowserCompat$b$b value = this.a.mConnectionCallbackInternal;
        if (value != null) {
            value.h();
        }

        this.a.onConnected();
    }

    public void onConnectionFailed() {
        MediaBrowserCompat$b$b value = this.a.mConnectionCallbackInternal;
        if (value != null) {
            value.i();
        }

        this.a.onConnectionFailed();
    }

    public void onConnectionSuspended() {
        MediaBrowserCompat$b$b value = this.a.mConnectionCallbackInternal;
        if (value != null) {
            value.d();
        }

        this.a.onConnectionSuspended();
    }
}
