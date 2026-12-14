package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21; */
    public Object this$1;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object val$token;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).val$token = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).mRootExtrasList;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).val$token;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).d();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o1).mRootExtrasList;
                    o1 = ((api.java.util.List) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    o3 = "extra_session_binder";
                    o4 = ((api.android.os.IInterface) o0).asBinder();
                    api.androidx.core.app.BundleCompat.putBinder(o2, o3, o4);
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).mRootExtrasList;
                    ((api.java.util.List) o0).clear();
                case 6:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).mServiceFwk;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1) self).val$token;
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o1).f();
                    o1 = bridge.Runtime.cast(o1, api.android.media.session.MediaSession$Token.class);
                    ((api.android.service.media.MediaBrowserService) o0).setSessionToken(o1);
                    return;
            }
        }
    }
}
