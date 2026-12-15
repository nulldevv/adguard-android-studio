package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) */
public final class MediaBrowserServiceCompat$ServiceBinderImpl$1 {
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceBinderImpl; */
    public Object this$1;
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceCallbacks; */
    public Object val$callbacks;
    public int val$pid;
    public String val$pkg;
    /** Landroid/os/Bundle; */
    public Object val$rootHints;
    public int val$uid;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$ServiceBinderImpl;Landroidx/media/MediaBrowserServiceCompat$ServiceCallbacks;Ljava/lang/String;IILandroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$callbacks = arg2;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pid = arg4;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$uid = arg5;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$rootHints = arg6;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$callbacks;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o0).asBinder();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    ((api.androidx.collection.SimpleArrayMap) o1).remove(o0);
                    o1 = api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.$allocate();
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).this$0;
                    o4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg;
                    i5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pid;
                    i6 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$uid;
                    o7 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$rootHints;
                    o8 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$callbacks;
                    o2 = o1;
                    ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o2).$init(o3, o4, i5, i6, o7, o8);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).this$0;
                    ((api.androidx.media.MediaBrowserServiceCompat) o2).mCurConnection = o1;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg;
                    i4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$uid;
                    o5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$rootHints;
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat) o2).onGetRoot(o3, i4, o5);
                    ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).root = o2;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o3).this$0;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.media.MediaBrowserServiceCompat) o3).mCurConnection = o4;
                    o4 = "MBServiceCompat";
                    if (o2 != null) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No root for client ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " from service ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.i(o4, o0);
                case 2:
                    try {
                        o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$callbacks;
                        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o0).onConnectFailed();
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Calling onConnectFailed() failed. Ignoring. pkg=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o4, o0);
                    block = 9; continue;
                case 5:
                    try {
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat) o3).mConnections;
                        ((api.androidx.collection.SimpleArrayMap) o2).put(o0, o1);
                        i2 = 0;
                        o2 = null;
                        ((api.android.os.IBinder) o0).linkToDeath(o1, i2);
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o2).this$0;
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat) o2).mSession;
                        if (o2 == null) { block = 9; continue; }
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$callbacks;
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).root;
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) o3).getRootId();
                        o5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                        o5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o5).this$0;
                        o5 = ((api.androidx.media.MediaBrowserServiceCompat) o5).mSession;
                        o1 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).root;
                        o1 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) o1).getExtras();
                        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o2).onConnect(o3, o5, o1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Calling onConnect() failed. Dropping client. pkg=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).val$pkg;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o4, o1);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$1) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    ((api.androidx.collection.SimpleArrayMap) o1).remove(o0);
                case 9:
                    return;
            }
        }
    }
}
