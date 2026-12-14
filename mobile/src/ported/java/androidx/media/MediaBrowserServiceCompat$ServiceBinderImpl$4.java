package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl$4 implements Runnable {
    final androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl this$1;
    final androidx.media.MediaBrowserServiceCompat$ServiceCallbacks val$callbacks;
    final String val$id;
    final android.os.IBinder val$token;

    public MediaBrowserServiceCompat$ServiceBinderImpl$4(androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks, String text, android.os.IBinder iBinder) {
        this.this$1 = serviceBinderImpl;
        this.val$callbacks = serviceCallbacks;
        this.val$id = text;
        this.val$token = iBinder;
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
            String text = this.val$id;
            android.os.IBinder iBinder2 = this.val$token;
            boolean flag = mediaBrowserServiceCompat2.removeSubscription(text, connectionRecord, iBinder2);
            if (flag) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("removeSubscription called for ");
            String text2 = this.val$id;
            stringBuilder.append(text2);
            stringBuilder.append(" which is not subscribed");
            String text3 = stringBuilder.toString();
            io.sentry.android.core.w0.f("MBServiceCompat", text3);
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("removeSubscription for callback that isn\'t registered id=");
        String text4 = this.val$id;
        stringBuilder2.append(text4);
        String text5 = stringBuilder2.toString();
        io.sentry.android.core.w0.f("MBServiceCompat", text5);
    }
}
