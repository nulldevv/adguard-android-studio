package lowered.android.support.v4.media.session;

/** MediaControllerCompat.java (android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) */
public final class MediaControllerCompat$MediaControllerImplApi21 {
    /** Landroid/media/session/MediaController; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object e;

    /** <init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).b = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).c = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).d = o0;
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).e = arg2;
                    o0 = api.android.media.session.MediaController.$allocate();
                    o1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg2).e();
                    o1 = bridge.Runtime.cast(o1, api.android.media.session.MediaSession$Token.class);
                    ((api.android.media.session.MediaController) o0).$init(arg1, o1);
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).a = o0;
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) arg2).c();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).c();
                case 2:
                    return;
            }
        }
    }

    /** a(Landroid/view/KeyEvent;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).a;
        iA1 = ((api.android.media.session.MediaController) o0).dispatchMediaButtonEvent(arg1);
        return iA1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).e;
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).c;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    o2 = api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a.$allocate();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a) o2).$init(o1);
                    o3 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).d;
                    ((api.java.util.HashMap) o3).put(o1, o2);
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o1).b = o2;
                case 5:
                    try {
                        o3 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).e;
                        o3 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o3).c();
                        ((api.android.support.v4.media.session.IMediaSession) o3).c(o2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    i2 = 13;
                    i3 = 0;
                    o3 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o1).i(i2, o3, o3);
                    block = 3; continue;
                case 7:
                    o0 = caughtError;
                    o1 = "MediaControllerCompat";
                    o2 = "Dead object in registerCallback.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                case 8:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).c;
                    ((api.java.util.List) o0).clear();
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver.$allocate();
        ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver) o0).$init(self);
        o1 = "android.support.v4.media.session.command.GET_EXTRA_BINDER";
        i2 = 0;
        o2 = null;
        ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).d(o1, o2, o0);
        return;
    }

    /** d(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) self).a;
        ((api.android.media.session.MediaController) o0).sendCommand(arg1, arg2, arg3);
        return;
    }
}
