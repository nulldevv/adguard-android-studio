package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$b$a */
public final class MediaBrowserCompat$b$a {
    /** Landroid/support/v4/media/MediaBrowserCompat$b; */
    public Object a;

    /** <init>(Landroid/support/v4/media/MediaBrowserCompat$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a = arg1;
        ((api.android.media.browse.MediaBrowser$ConnectionCallback) self).$init();
        return;
    }

    /** onConnected()V */
    public static void onConnected(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b) o0).mConnectionCallbackInternal;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.MediaBrowserCompat$b$b) o0).h();
                case 2:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    ((api.android.support.v4.media.MediaBrowserCompat$b) o0).onConnected();
                    return;
            }
        }
    }

    /** onConnectionFailed()V */
    public static void onConnectionFailed(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b) o0).mConnectionCallbackInternal;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.MediaBrowserCompat$b$b) o0).i();
                case 2:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    ((api.android.support.v4.media.MediaBrowserCompat$b) o0).onConnectionFailed();
                    return;
            }
        }
    }

    /** onConnectionSuspended()V */
    public static void onConnectionSuspended(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b) o0).mConnectionCallbackInternal;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.MediaBrowserCompat$b$b) o0).d();
                case 2:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$b$a) self).a;
                    ((api.android.support.v4.media.MediaBrowserCompat$b) o0).onConnectionSuspended();
                    return;
            }
        }
    }
}
