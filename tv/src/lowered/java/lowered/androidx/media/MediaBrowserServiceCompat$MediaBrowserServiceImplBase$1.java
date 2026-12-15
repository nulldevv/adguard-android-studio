package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplBase; */
    public Object this$1;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object val$token;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplBase;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) self).val$token = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) o0).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mConnections;
                    o0 = ((api.androidx.collection.ArrayMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.class);
                case 3:
                    try {
                        o2 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).callbacks;
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).root;
                        o3 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) o3).getRootId();
                        o4 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1) self).val$token;
                        o5 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).root;
                        o5 = ((api.androidx.media.MediaBrowserServiceCompat$BrowserRoot) o5).getExtras();
                        ((api.androidx.media.MediaBrowserServiceCompat$ServiceCallbacks) o2).onConnect(o3, o4, o5);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Connection for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).pkg;
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " is no longer valid.";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "MBServiceCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o1);
                    ((api.java.util.Iterator) o0).remove();
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}
