package android.support.v4.media;

import android.media.browse.MediaBrowser.ConnectionCallback;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$b {
    final ConnectionCallback mConnectionCallbackFwk = new MediaBrowserCompat$b$a(this);
    MediaBrowserCompat$b$b mConnectionCallbackInternal;

    public void onConnected() {
    }

    public void onConnectionFailed() {
    }

    public void onConnectionSuspended() {
    }

    public void setInternalConnectionCallback(MediaBrowserCompat$b$b mConnectionCallbackInternal) {
        this.mConnectionCallbackInternal = mConnectionCallbackInternal;
    }
}
