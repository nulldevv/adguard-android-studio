package lowered.android.support.v4.media.session;

/** MediaControllerCompat.java (android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver) */
public final class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver {
    /** Ljava/lang/ref/WeakReference; */
    public Object e;

    /** <init>(Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.os.ResultReceiver) self).$init(o0);
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver) self).e = o0;
        return;
    }

    /** onReceiveResult(ILandroid/os/Bundle;)V */
    public static void onReceiveResult(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver) self).e;
                    oA1 = ((api.java.lang.ref.Reference) oA1).get();
                    oA1 = bridge.Runtime.cast(oA1, api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21.class);
                    if (oA1 == null) { block = 7; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) oA1).b;
                    bridge.Runtime.lock(o0);
                case 4:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) oA1).e;
                        o2 = "android.support.v4.media.session.EXTRA_BINDER";
                        o2 = api.androidx.core.app.BundleCompat.getBinder(arg2, o2);
                        o2 = api.android.support.v4.media.session.IMediaSession$a.n0(o2);
                        ((api.android.support.v4.media.session.MediaSessionCompat$Token) o1).f(o2);
                        o1 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) oA1).e;
                        o2 = "android.support.v4.media.session.SESSION_TOKEN2";
                        arg2 = api.androidx.versionedparcelable.ParcelUtils.getVersionedParcelable(arg2, o2);
                        ((api.android.support.v4.media.session.MediaSessionCompat$Token) o1).g(arg2);
                        ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) oA1).b();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    throw (Throwable) oA1;
                case 7:
                    return;
            }
        }
    }
}
