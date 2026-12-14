package androidx.media;

/** MediaBrowserServiceCompat.java */
interface MediaBrowserServiceCompat$ServiceCallbacks {
    android.os.IBinder asBinder();

    void onConnect(String text, android.support.v4.media.session.MediaSessionCompat$Token token, android.os.Bundle bundle);

    void onConnectFailed();

    void onLoadChildren(String text, java.util.List list, android.os.Bundle bundle, android.os.Bundle bundle2);
}
