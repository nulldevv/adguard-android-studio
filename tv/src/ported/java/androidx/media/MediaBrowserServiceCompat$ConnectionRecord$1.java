package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ConnectionRecord$1 implements Runnable {
    final androidx.media.MediaBrowserServiceCompat$ConnectionRecord this$1;

    public MediaBrowserServiceCompat$ConnectionRecord$1(androidx.media.MediaBrowserServiceCompat$ConnectionRecord connectionRecord) {
        this.this$1 = connectionRecord;
    }

    public void run() {
        androidx.media.MediaBrowserServiceCompat$ConnectionRecord connectionRecord = this.this$1;
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = connectionRecord.this$0;
        androidx.collection.ArrayMap arrayMap = mediaBrowserServiceCompat.mConnections;
        androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks = connectionRecord.callbacks;
        android.os.IBinder iBinder = serviceCallbacks.asBinder();
        ((androidx.collection.SimpleArrayMap) arrayMap).remove((Object) iBinder);
    }
}
