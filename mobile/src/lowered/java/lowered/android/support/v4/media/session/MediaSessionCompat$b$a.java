package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$b$a) */
public final class MediaSessionCompat$b$a {
    /** Landroid/support/v4/media/session/MediaSessionCompat$b; */
    public Object a;

    /** <init>(Landroid/support/v4/media/session/MediaSessionCompat$b;Landroid/os/Looper;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.support.v4.media.session.MediaSessionCompat$b$a) self).a = arg1;
        ((api.android.os.Handler) self).$init(arg2);
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.Message) arg1).what;
                    i1 = 1;
                    if (i0 != i1) { block = 12; continue; }
                case 1:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b$a) self).a;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o0).a;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$a) self).a;
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o1).d;
                        o1 = ((api.java.lang.ref.Reference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.session.MediaSessionCompat$c.class);
                        o2 = ((api.android.support.v4.media.session.MediaSessionCompat$b$a) self).a;
                        o3 = ((api.android.support.v4.media.session.MediaSessionCompat$b) o2).e;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$c) o1).e();
                    if (o2 != o0) { block = 8; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.os.Message) arg1).obj;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.media.MediaSessionManager$RemoteUserInfo.class);
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) o1).i(arg1);
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$b$a) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).a(o1, o3);
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) o1).i(arg1);
                    block = 12; continue;
                case 8:
                    return;
                case 9:
                    arg1 = caughtError;
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    return;
            }
        }
    }
}
