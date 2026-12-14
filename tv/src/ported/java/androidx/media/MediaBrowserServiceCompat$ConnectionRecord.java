package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ConnectionRecord implements android.os.IBinder.DeathRecipient {
    public final androidx.media.MediaSessionManager$RemoteUserInfo browserInfo;
    public final androidx.media.MediaBrowserServiceCompat$ServiceCallbacks callbacks;
    public final int pid;
    public final String pkg;
    public androidx.media.MediaBrowserServiceCompat$BrowserRoot root;
    public final android.os.Bundle rootHints;
    public final java.util.HashMap subscriptions;
    final androidx.media.MediaBrowserServiceCompat this$0;
    public final int uid;

    public MediaBrowserServiceCompat$ConnectionRecord(androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat, String text, int value, int value2, android.os.Bundle bundle, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        this.this$0 = mediaBrowserServiceCompat;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.subscriptions = hashMap;
        this.pkg = text;
        this.pid = value;
        this.uid = value2;
        androidx.media.MediaSessionManager$RemoteUserInfo remoteUserInfo = new androidx.media.MediaSessionManager$RemoteUserInfo(text, value, value2);
        this.browserInfo = remoteUserInfo;
        this.rootHints = bundle;
        this.callbacks = serviceCallbacks;
    }

    public void binderDied() {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ConnectionRecord$1 item = new androidx.media.MediaBrowserServiceCompat$ConnectionRecord$1(this);
        ((android.os.Handler) serviceHandler).post((Runnable) item);
    }
}
