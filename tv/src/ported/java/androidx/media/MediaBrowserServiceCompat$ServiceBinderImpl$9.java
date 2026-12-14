package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl$9 implements Runnable {
    final androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl this$1;
    final String val$action;
    final androidx.media.MediaBrowserServiceCompat$ServiceCallbacks val$callbacks;
    final android.os.Bundle val$extras;
    final android.support.v4.os.ResultReceiver val$receiver;

    public MediaBrowserServiceCompat$ServiceBinderImpl$9(androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks, String text, android.os.Bundle bundle, android.support.v4.os.ResultReceiver resultReceiver) {
        this.this$1 = serviceBinderImpl;
        this.val$callbacks = serviceCallbacks;
        this.val$action = text;
        this.val$extras = bundle;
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
            String text = this.val$action;
            android.os.Bundle bundle = this.val$extras;
            android.support.v4.os.ResultReceiver resultReceiver = this.val$receiver;
            mediaBrowserServiceCompat2.performCustomAction(text, bundle, connectionRecord, resultReceiver);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sendCustomAction for callback that isn\'t registered action=");
        String text2 = this.val$action;
        stringBuilder.append(text2);
        stringBuilder.append(", extras=");
        android.os.Bundle bundle2 = this.val$extras;
        stringBuilder.append((Object) bundle2);
        String text3 = stringBuilder.toString();
        io.sentry.android.core.w0.f("MBServiceCompat", text3);
    }
}
