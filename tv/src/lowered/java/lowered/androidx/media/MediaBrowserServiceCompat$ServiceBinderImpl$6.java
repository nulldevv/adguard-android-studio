package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6 */
public final class MediaBrowserServiceCompat$ServiceBinderImpl$6 {
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceBinderImpl; */
    public Object this$1;
    /** Landroidx/media/MediaBrowserServiceCompat$ServiceCallbacks; */
    public Object val$callbacks;
    public int val$pid;
    public String val$pkg;
    /** Landroid/os/Bundle; */
    public Object val$rootHints;
    public int val$uid;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$ServiceBinderImpl;Landroidx/media/MediaBrowserServiceCompat$ServiceCallbacks;ILjava/lang/String;ILandroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$callbacks = arg2;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$uid = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pkg = arg4;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pid = arg5;
        ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$rootHints = arg6;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$callbacks;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o0).asBinder();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    ((api.androidx.collection.SimpleArrayMap) o1).remove(o0);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mPendingConnections;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.class);
                    i4 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o3).uid;
                    i5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$uid;
                    if (i4 != i5) { block = 1; continue; }
                case 3:
                    o4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pkg;
                    i4 = api.android.text.TextUtils.isEmpty(o4);
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    i4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pid;
                    if (i4 > 0) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.$allocate();
                    o4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1;
                    o6 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o4).this$0;
                    o7 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o3).pkg;
                    i8 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o3).pid;
                    i9 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o3).uid;
                    o10 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$rootHints;
                    o11 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$callbacks;
                    o5 = o2;
                    ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o5).$init(o6, o7, i8, i9, o10, o11);
                case 6:
                    ((api.java.util.Iterator) o1).remove();
                    block = 1; continue;
                case 7:
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.$allocate();
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1;
                    o4 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o5 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pkg;
                    i6 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$pid;
                    i7 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$uid;
                    o8 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$rootHints;
                    o9 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).val$callbacks;
                    o3 = o2;
                    ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o3).$init(o4, o5, i6, i7, o8, o9);
                case 9:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl$6) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ServiceBinderImpl) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(o0, o2);
                    i1 = 0;
                    o1 = null;
                case 10:
                    try {
                        ((api.android.os.IBinder) o0).linkToDeath(o2, i1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = "MBServiceCompat";
                    o1 = "IBinder is already dead.";
                    api.io.sentry.android.core.w0.f(o0, o1);
                case 13:
                    return;
            }
        }
    }
}
