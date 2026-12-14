package androidx.media.session;

/** MediaButtonReceiver.java */
class MediaButtonReceiver$MediaButtonConnectionCallback extends android.support.v4.media.MediaBrowserCompat$b {
    private final android.content.Context mContext;
    private final android.content.Intent mIntent;
    private android.support.v4.media.MediaBrowserCompat mMediaBrowser;
    private final android.content.BroadcastReceiver.PendingResult mPendingResult;

    public MediaButtonReceiver$MediaButtonConnectionCallback(android.content.Context context, android.content.Intent intent, android.content.BroadcastReceiver.PendingResult pendingResult) {
        super();
        this.mContext = context;
        this.mIntent = intent;
        this.mPendingResult = pendingResult;
    }

    private void finish() {
        android.support.v4.media.MediaBrowserCompat mediaBrowserCompat = this.mMediaBrowser;
        mediaBrowserCompat.b();
        android.content.BroadcastReceiver.PendingResult pendingResult = this.mPendingResult;
        pendingResult.finish();
    }

    public void onConnected() {
        android.content.Context context = this.mContext;
        android.support.v4.media.MediaBrowserCompat mediaBrowserCompat = this.mMediaBrowser;
        android.support.v4.media.session.MediaSessionCompat$Token token = mediaBrowserCompat.c();
        android.support.v4.media.session.MediaControllerCompat mediaControllerCompat = new android.support.v4.media.session.MediaControllerCompat(context, token);
        android.content.Intent intent = this.mIntent;
        android.os.Parcelable parcelable = intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        android.view.KeyEvent keyEvent = (android.view.KeyEvent) parcelable;
        mediaControllerCompat.a(keyEvent);
        this.finish();
    }

    public void onConnectionFailed() {
        this.finish();
    }

    public void onConnectionSuspended() {
        this.finish();
    }

    public void setMediaBrowser(android.support.v4.media.MediaBrowserCompat mediaBrowserCompat) {
        this.mMediaBrowser = mediaBrowserCompat;
    }
}
