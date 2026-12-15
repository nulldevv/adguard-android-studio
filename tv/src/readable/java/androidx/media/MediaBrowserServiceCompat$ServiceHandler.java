package androidx.media;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl;
import androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat;
import io.sentry.android.core.w0;

/** MediaBrowserServiceCompat.java */
final class MediaBrowserServiceCompat$ServiceHandler extends Handler {
    private final MediaBrowserServiceCompat$ServiceBinderImpl mServiceBinderImpl;
    final MediaBrowserServiceCompat this$0;

    public MediaBrowserServiceCompat$ServiceHandler(MediaBrowserServiceCompat this$0) {
        this.this$0 = this$0;
        this.mServiceBinderImpl = new MediaBrowserServiceCompat$ServiceBinderImpl(this$0);
    }

    public void handleMessage(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 1:
                Bundle bundle = data.getBundle("data_root_hints");
                MediaSessionCompat.a(bundle);
                this.mServiceBinderImpl
                    .connect(
                        data.getString("data_package_name"),
                        data.getInt("data_calling_pid"),
                        data.getInt("data_calling_uid"),
                        bundle,
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            case 2:
                this.mServiceBinderImpl.disconnect(new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo));
                break;
            case 3:
                Bundle bundle2 = data.getBundle("data_options");
                MediaSessionCompat.a(bundle2);
                this.mServiceBinderImpl
                    .addSubscription(
                        data.getString("data_media_item_id"),
                        BundleCompat.getBinder(data, "data_callback_token"),
                        bundle2,
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            case 4:
                this.mServiceBinderImpl
                    .removeSubscription(
                        data.getString("data_media_item_id"), BundleCompat.getBinder(data, "data_callback_token"), new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            case 5:
                this.mServiceBinderImpl
                    .getMediaItem(
                        data.getString("data_media_item_id"),
                        (ResultReceiver)data.getParcelable("data_result_receiver"),
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            case 6:
                Bundle bundle3 = data.getBundle("data_root_hints");
                MediaSessionCompat.a(bundle3);
                this.mServiceBinderImpl
                    .registerCallbacks(
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo),
                        data.getString("data_package_name"),
                        data.getInt("data_calling_pid"),
                        data.getInt("data_calling_uid"),
                        bundle3
                    );
                break;
            case 7:
                this.mServiceBinderImpl.unregisterCallbacks(new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo));
                break;
            case 8:
                Bundle bundle4 = data.getBundle("data_search_extras");
                MediaSessionCompat.a(bundle4);
                this.mServiceBinderImpl
                    .search(
                        data.getString("data_search_query"),
                        bundle4,
                        (ResultReceiver)data.getParcelable("data_result_receiver"),
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            case 9:
                Bundle bundle5 = data.getBundle("data_custom_action_extras");
                MediaSessionCompat.a(bundle5);
                this.mServiceBinderImpl
                    .sendCustomAction(
                        data.getString("data_custom_action"),
                        bundle5,
                        (ResultReceiver)data.getParcelable("data_result_receiver"),
                        new MediaBrowserServiceCompat$ServiceCallbacksCompat(message.replyTo)
                    );
                break;
            default:
                StringBuilder builder = new StringBuilder();
                builder.append("Unhandled message: ");
                builder.append(message);
                builder.append("\n  Service version: ");
                builder.append(2);
                builder.append("\n  Client version: ");
                builder.append(message.arg1);
                w0.f("MBServiceCompat", builder.toString());
        }
    }

    public void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == this.getLooper().getThread()) {
            runnable.run();
        } else {
            this.post(runnable);
        }
    }

    public boolean sendMessageAtTime(Message message, long number) {
        Bundle data = message.getData();
        data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
        data.putInt("data_calling_uid", Binder.getCallingUid());
        int callingPid = Binder.getCallingPid();
        if (callingPid > 0) {
            data.putInt("data_calling_pid", callingPid);
        } else if (!data.containsKey("data_calling_pid")) {
            data.putInt("data_calling_pid", -1);
        }

        return super.sendMessageAtTime(message, number);
    }
}
