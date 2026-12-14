package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl$2 implements Runnable {
    final androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl this$1;
    final androidx.media.MediaBrowserServiceCompat$ServiceCallbacks val$callbacks;

    public MediaBrowserServiceCompat$ServiceBinderImpl$2(androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        this.this$1 = serviceBinderImpl;
        this.val$callbacks = serviceCallbacks;
    }

    public void run() {
        androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks = this.val$callbacks;
        android.os.IBinder iBinder = serviceCallbacks.asBinder();
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl serviceBinderImpl = this.this$1;
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = serviceBinderImpl.this$0;
        androidx.collection.ArrayMap arrayMap = mediaBrowserServiceCompat.mConnections;
        Object object = ((androidx.collection.SimpleArrayMap) arrayMap).remove((Object) iBinder);
        androidx.media.MediaBrowserServiceCompat$ConnectionRecord connectionRecord = (androidx.media.MediaBrowserServiceCompat$ConnectionRecord) object;
        if (connectionRecord == null) {
            return;
        }
        androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks2 = connectionRecord.callbacks;
        android.os.IBinder iBinder2 = serviceCallbacks2.asBinder();
        iBinder2.unlinkToDeath((android.os.IBinder.DeathRecipient) connectionRecord, 0);
    }
}
