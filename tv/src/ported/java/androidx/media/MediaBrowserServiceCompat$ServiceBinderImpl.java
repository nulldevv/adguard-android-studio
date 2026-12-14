package androidx.media;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$ServiceBinderImpl {
    final androidx.media.MediaBrowserServiceCompat this$0;

    public MediaBrowserServiceCompat$ServiceBinderImpl(androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.this$0 = mediaBrowserServiceCompat;
    }

    public void addSubscription(String text, android.os.IBinder iBinder, android.os.Bundle bundle, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$3 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$3(this, serviceCallbacks, text, iBinder, bundle);
        serviceHandler.postOrRun((Runnable) item);
    }

    public void connect(String text, int value, int value2, android.os.Bundle bundle, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        boolean flag = mediaBrowserServiceCompat.isValidPackage(text, value2);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Package/uid mismatch: uid=");
            stringBuilder.append(value2);
            stringBuilder.append(" package=");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat2 = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat2.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1(this, serviceCallbacks, text, value, value2, bundle);
        serviceHandler.postOrRun((Runnable) item);
    }

    public void disconnect(androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$2 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$2(this, serviceCallbacks);
        serviceHandler.postOrRun((Runnable) item);
    }

    public void getMediaItem(String text, android.support.v4.os.ResultReceiver resultReceiver, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (flag) {
            return;
        }
        if (resultReceiver != null) {
            androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
            androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
            androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$5 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$5(this, serviceCallbacks, text, resultReceiver);
            serviceHandler.postOrRun((Runnable) item);
            return;
        }
    }

    public void registerCallbacks(androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks, String text, int value, int value2, android.os.Bundle bundle) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6(this, serviceCallbacks, value2, text, value, bundle);
        serviceHandler.postOrRun((Runnable) item);
    }

    public void removeSubscription(String text, android.os.IBinder iBinder, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$4 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$4(this, serviceCallbacks, text, iBinder);
        serviceHandler.postOrRun((Runnable) item);
    }

    public void search(String text, android.os.Bundle bundle, android.support.v4.os.ResultReceiver resultReceiver, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (flag) {
            return;
        }
        if (resultReceiver != null) {
            androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
            androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
            androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$8 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$8(this, serviceCallbacks, text, bundle, resultReceiver);
            serviceHandler.postOrRun((Runnable) item);
            return;
        }
    }

    public void sendCustomAction(String text, android.os.Bundle bundle, android.support.v4.os.ResultReceiver resultReceiver, androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (flag) {
            return;
        }
        if (resultReceiver != null) {
            androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
            androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
            androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$9 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$9(this, serviceCallbacks, text, bundle, resultReceiver);
            serviceHandler.postOrRun((Runnable) item);
            return;
        }
    }

    public void unregisterCallbacks(androidx.media.MediaBrowserServiceCompat$ServiceCallbacks serviceCallbacks) {
        androidx.media.MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
        androidx.media.MediaBrowserServiceCompat$ServiceHandler serviceHandler = mediaBrowserServiceCompat.mHandler;
        androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$7 item = new androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$7(this, serviceCallbacks);
        serviceHandler.postOrRun((Runnable) item);
    }
}
