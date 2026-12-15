package lowered.android.support.v4.media.session;

/** MediaControllerCompat.java (android.support.v4.media.session.MediaControllerCompat) */
public final class MediaControllerCompat {
    /** Landroid/support/v4/media/session/MediaControllerCompat$b; */
    public Object a;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object b;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object c;

    /** <init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).c = o0;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).b = arg2;
                    o0 = api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21.$allocate();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) o0).$init(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).a = o0;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "sessionToken must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).c = o0;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.support.v4.media.session.MediaSessionCompat) arg2).d();
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).b = arg2;
                    o0 = api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21.$allocate();
                    ((api.android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21) o0).$init(arg1, arg2);
                    ((api.android.support.v4.media.session.MediaControllerCompat) self).a = o0;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "session must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Landroid/view/KeyEvent;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat) self).a;
                    iA1 = ((api.android.support.v4.media.session.MediaControllerCompat$b) o0).a(arg1);
                    return iA1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "KeyEvent may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
