package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$d) */
public final class MediaSessionCompat$d {
    /** Landroid/media/session/MediaSession; */
    public Object a;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** Landroid/os/Bundle; */
    public Object d;
    public boolean e;
    /** Landroid/os/RemoteCallbackList; */
    public Object f;
    /** Landroid/support/v4/media/session/PlaybackStateCompat; */
    public Object g;
    /** Ljava/util/List; */
    public Object h;
    /** Landroid/support/v4/media/MediaMetadataCompat; */
    public Object i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    /** Landroid/support/v4/media/session/MediaSessionCompat$b; */
    public Object n;
    /** Landroidx/media/MediaSessionManager$RemoteUserInfo; */
    public Object o;

    /** <init>(Landroid/media/session/MediaSession;Landroidx/versionedparcelable/VersionedParcelable;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).c = o0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).e = i0;
        o0 = api.android.os.RemoteCallbackList.$allocate();
        ((api.android.os.RemoteCallbackList) o0).$init();
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).f = o0;
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a = arg1;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$Token.$allocate();
        arg1 = ((api.android.media.session.MediaSession) arg1).getSessionToken();
        o1 = api.android.support.v4.media.session.MediaSessionCompat$d$a.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$d$a) o1).$init(self);
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).$init(arg1, o1, arg2);
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).b = o0;
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).d = arg3;
        iA1 = 3;
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).k(iA1);
        return;
    }

    /** a()Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).b;
        return o0;
    }

    /** b()Landroid/support/v4/media/session/PlaybackStateCompat; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).g;
        return o0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).e = i0;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).f;
        ((api.android.os.RemoteCallbackList) o0).kill();
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
        i1 = 0;
        o1 = null;
        ((api.android.media.session.MediaSession) o0).setCallback(o1);
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
        ((api.android.media.session.MediaSession) o0).release();
        return;
    }

    /** d(Landroid/support/v4/media/session/MediaSessionCompat$b;Landroid/os/Handler;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).n = arg1;
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
                        if (arg1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).b;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.android.media.session.MediaSession) o1).setCallback(o2, arg2);
                        if (arg1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) arg1).D(self, arg2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** e()Landroid/support/v4/media/session/MediaSessionCompat$b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).n;
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** f(Landroid/support/v4/media/MediaMetadataCompat;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.support.v4.media.session.MediaSessionCompat$d) self).i = arg1;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat) arg1).e();
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.MediaMetadata.class);
                case 3:
                    ((api.android.media.session.MediaSession) o0).setMetadata(arg1);
                    return;
            }
        }
    }

    /** g(Landroid/app/PendingIntent;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
        ((api.android.media.session.MediaSession) o0).setMediaButtonReceiver(arg1);
        return;
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
        ((api.android.media.session.MediaSession) o0).setActive(arg1);
        return;
    }

    /** i(Landroidx/media/MediaSessionManager$RemoteUserInfo;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$d) self).o = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Landroid/support/v4/media/session/PlaybackStateCompat;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.support.v4.media.session.MediaSessionCompat$d) self).g = arg1;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).f;
                    i0 = ((api.android.os.RemoteCallbackList) o0).beginBroadcast();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).f;
                    o1 = ((api.android.os.RemoteCallbackList) o1).getBroadcastItem(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.session.IMediaControllerCallback.class);
                case 3:
                    try {
                        ((api.android.support.v4.media.session.IMediaControllerCallback) o1).j0(arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).f;
                    ((api.android.os.RemoteCallbackList) o0).finishBroadcast();
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).f();
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.session.PlaybackState.class);
                case 8:
                    ((api.android.media.session.MediaSession) o0).setPlaybackState(arg1);
                    return;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$d) self).a;
        arg1 = arg1 | 3;
        ((api.android.media.session.MediaSession) o0).setFlags(arg1);
        return;
    }
}
