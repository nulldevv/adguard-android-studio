package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$ServiceHandler) */
public final class MediaBrowserServiceCompat$ServiceHandler {
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceBinderImpl; */
    public Object mServiceBinderImpl;
    /** Landroidx/media/MediaBrowserServiceCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).this$0 = arg1;
        ((api.android.os.Handler) self).$init();
        o0 = api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl.$allocate();
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o0).$init(arg1);
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl = o0;
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Message) arg1).getData();
                    i1 = ((api.android.os.Message) arg1).what;
                    o2 = "data_callback_token";
                    o3 = "data_calling_uid";
                    o4 = "data_calling_pid";
                    o5 = "data_package_name";
                    o6 = "data_root_hints";
                    o7 = "data_media_item_id";
                    o8 = "data_result_receiver";
                    switch (i1) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unhandled message: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = "\n  Service version: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 2;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "\n  Client version: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA1 = ((api.android.os.Message) arg1).arg1;
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "MBServiceCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg1);
                    block = 11; continue;
                case 2:
                    o1 = "data_custom_action_extras";
                    o1 = ((api.android.os.Bundle) o0).getBundle(o1);
                    api.android.support.v4.media.session.MediaSessionCompat.b(o1);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o3 = "data_custom_action";
                    o3 = ((api.android.os.BaseBundle) o0).getString(o3);
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o8);
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.os.ResultReceiver.class);
                    o4 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o4).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).sendCustomAction(o3, o1, o0, o4);
                    block = 11; continue;
                case 3:
                    o1 = "data_search_extras";
                    o1 = ((api.android.os.Bundle) o0).getBundle(o1);
                    api.android.support.v4.media.session.MediaSessionCompat.b(o1);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o3 = "data_search_query";
                    o3 = ((api.android.os.BaseBundle) o0).getString(o3);
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o8);
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.os.ResultReceiver.class);
                    o4 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o4).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).search(o3, o1, o0, o4);
                    block = 11; continue;
                case 4:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o1 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o1).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o0).unregisterCallbacks(o1);
                    block = 11; continue;
                case 5:
                    o7 = ((api.android.os.Bundle) o0).getBundle(o6);
                    api.android.support.v4.media.session.MediaSessionCompat.b(o7);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o1 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o1).$init(arg1);
                    arg1 = ((api.android.os.BaseBundle) o0).getString(o5);
                    i5 = ((api.android.os.BaseBundle) o0).getInt(o4);
                    i6 = ((api.android.os.BaseBundle) o0).getInt(o3);
                    o3 = o1;
                    o4 = arg1;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).registerCallbacks(o3, o4, i5, i6, o7);
                    block = 11; continue;
                case 6:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o2 = ((api.android.os.BaseBundle) o0).getString(o7);
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o8);
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.os.ResultReceiver.class);
                    o3 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o3).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).getMediaItem(o2, o0, o3);
                    block = 11; continue;
                case 7:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o3 = ((api.android.os.BaseBundle) o0).getString(o7);
                    o0 = api.androidx.core.app.BundleCompat.getBinder(o0, o2);
                    o2 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o2).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).removeSubscription(o3, o0, o2);
                    block = 11; continue;
                case 8:
                    o1 = "data_options";
                    o1 = ((api.android.os.Bundle) o0).getBundle(o1);
                    api.android.support.v4.media.session.MediaSessionCompat.b(o1);
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o4 = ((api.android.os.BaseBundle) o0).getString(o7);
                    o0 = api.androidx.core.app.BundleCompat.getBinder(o0, o2);
                    o2 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o2).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o3).addSubscription(o4, o0, o1, o2);
                    block = 11; continue;
                case 9:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o1 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o1).$init(arg1);
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o0).disconnect(o1);
                    block = 11; continue;
                case 10:
                    o6 = ((api.android.os.Bundle) o0).getBundle(o6);
                    api.android.support.v4.media.session.MediaSessionCompat.b(o6);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceHandler) self).mServiceBinderImpl;
                    o1 = ((api.android.os.BaseBundle) o0).getString(o5);
                    i4 = ((api.android.os.BaseBundle) o0).getInt(o4);
                    i5 = ((api.android.os.BaseBundle) o0).getInt(o3);
                    o7 = api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat.$allocate();
                    arg1 = ((api.android.os.Message) arg1).replyTo;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) o7).$init(arg1);
                    o3 = o1;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).connect(o3, i4, i5, o6, o7);
                case 11:
                    return;
            }
        }
    }

    /** postOrRun(Ljava/lang/Runnable;)V */
    public static void postOrRun(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    o1 = ((api.android.os.Handler) self).getLooper();
                    o1 = ((api.android.os.Looper) o1).getThread();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Runnable) arg1).run();
                    block = 3; continue;
                case 2:
                    ((api.android.os.Handler) self).post(arg1);
                case 3:
                    return;
            }
        }
    }

    /** sendMessageAtTime(Landroid/os/Message;J)Z */
    public static int sendMessageAtTime(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Message) arg1).getData();
                    o1 = api.android.support.v4.media.MediaBrowserCompat.class;
                    o1 = ((api.java.lang.Class) o1).getClassLoader();
                    ((api.android.os.Bundle) o0).setClassLoader(o1);
                    o1 = "data_calling_uid";
                    i2 = api.android.os.Binder.getCallingUid();
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                    i1 = api.android.os.Binder.getCallingPid();
                    o2 = "data_calling_pid";
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                    block = 4; continue;
                case 2:
                    i1 = ((api.android.os.BaseBundle) o0).containsKey(o2);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = -1;
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 4:
                    iA1 = ((api.android.os.Handler) self).$parent$sendMessageAtTime(arg1, arg2);
                    return iA1;
            }
        }
    }
}
