package androidx.media;

/** MediaBrowserServiceCompat.java */
interface MediaBrowserServiceCompat$MediaBrowserServiceImpl {
    android.os.Bundle getBrowserRootHints();

    androidx.media.MediaSessionManager$RemoteUserInfo getCurrentBrowserInfo();

    void notifyChildrenChanged(androidx.media.MediaSessionManager$RemoteUserInfo remoteUserInfo, String text, android.os.Bundle bundle);

    void notifyChildrenChanged(String text, android.os.Bundle bundle);

    android.os.IBinder onBind(android.content.Intent intent);

    void onCreate();

    void setSessionToken(android.support.v4.media.session.MediaSessionCompat$Token token);
}
