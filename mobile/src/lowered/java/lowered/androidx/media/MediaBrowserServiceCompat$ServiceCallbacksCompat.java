package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) */
public final class MediaBrowserServiceCompat$ServiceCallbacksCompat {
    /** Landroid/os/Messenger; */
    public Object mCallbacks;

    /** <init>(Landroid/os/Messenger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).mCallbacks = arg1;
        return;
    }

    /** sendRequest(ILandroid/os/Bundle;)V */
    public static void sendRequest(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.android.os.Message.obtain();
        ((api.android.os.Message) o0).what = arg1;
        arg1 = 2;
        ((api.android.os.Message) o0).arg1 = arg1;
        ((api.android.os.Message) o0).setData(arg2);
        oA1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).mCallbacks;
        ((api.android.os.Messenger) oA1).send(o0);
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).mCallbacks;
        o0 = ((api.android.os.Messenger) o0).getBinder();
        return o0;
    }

    /** onConnect(Ljava/lang/String;Landroid/support/v4/media/session/MediaSessionCompat$Token;Landroid/os/Bundle;)V */
    public static void onConnect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg3).$init();
                case 2:
                    o0 = "extra_service_version";
                    i1 = 2;
                    ((api.android.os.BaseBundle) arg3).putInt(o0, i1);
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "data_media_item_id";
                    ((api.android.os.BaseBundle) o0).putString(o1, arg1);
                    arg1 = "data_media_session_token";
                    ((api.android.os.Bundle) o0).putParcelable(arg1, arg2);
                    arg1 = "data_root_hints";
                    ((api.android.os.Bundle) o0).putBundle(arg1, arg3);
                    iA1 = 1;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).sendRequest(iA1, o0);
                    return;
            }
        }
    }

    /** onConnectFailed()V */
    public static void onConnectFailed(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).sendRequest(i0, o1);
        return;
    }

    /** onLoadChildren(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;Landroid/os/Bundle;)V */
    public static void onLoadChildren(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "data_media_item_id";
                    ((api.android.os.BaseBundle) o0).putString(o1, arg1);
                    arg1 = "data_options";
                    ((api.android.os.Bundle) o0).putBundle(arg1, arg3);
                    arg1 = "data_notify_children_changed_options";
                    ((api.android.os.Bundle) o0).putBundle(arg1, arg4);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    iA1 = (arg2 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.ArrayList.class);
                    block = 4; continue;
                case 3:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                    arg2 = arg1;
                case 4:
                    arg1 = "data_media_item_list";
                    ((api.android.os.Bundle) o0).putParcelableArrayList(arg1, arg2);
                case 5:
                    iA1 = 3;
                    ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacksCompat) self).sendRequest(iA1, o0);
                    return;
            }
        }
    }
}
