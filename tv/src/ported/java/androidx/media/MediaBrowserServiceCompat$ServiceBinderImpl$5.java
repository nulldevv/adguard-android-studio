package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl$5 implements Runnable {
    final androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl this$1;
    final androidx.media.MediaBrowserServiceCompat$ServiceCallbacks val$callbacks;
    final String val$mediaId;
    final android.support.v4.os.ResultReceiver val$receiver;

    public MediaBrowserServiceCompat$ServiceBinderImpl$5(androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks, String text, android.support.v4.os.ResultReceiver resultReceiver) {
        this.this$1 = serviceBinderImpl;
        this.val$callbacks = serviceCallbacks;
        this.val$mediaId = text;
        this.val$receiver = resultReceiver;
    }

    public void run() {
        androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks = this.val$callbacks;
        android.os.IBinder iBinder = serviceCallbacks.asBinder();
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl = this.this$1;
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = serviceBinderImpl.this$0;
        androidx.collection.ArrayMap arrayMap = mediaBrowserServiceCompat.mConnections;
        Object object = ((androidx.collection.SimpleArrayMap) arrayMap).get((Object) iBinder);
        androidx.media.MediaBrowserServiceCompat$ConnectionRecord connectionRecord = (androidx.media.MediaBrowserServiceCompat$ConnectionRecord) object;
        if (connectionRecord != null) {
            androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl2 = this.this$1;
            androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat2 = serviceBinderImpl2.this$0;
            String text = this.val$mediaId;
            android.support.v4.os.ResultReceiver resultReceiver = this.val$receiver;
            mediaBrowserServiceCompat2.performLoadItem(text, connectionRecord, resultReceiver);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getMediaItem for callback that isn\'t registered id=");
        String text2 = this.val$mediaId;
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        io.sentry.android.core.w0.f("MBServiceCompat", text3);
    }
}
