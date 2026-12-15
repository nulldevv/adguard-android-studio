package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$b) */
public final class MediaSessionCompat$b {
    /** Ljava/lang/Object; */
    public Object a;
    /** Landroid/media/session/MediaSession$Callback; */
    public Object b;
    public boolean c;
    /** Ljava/lang/ref/WeakReference; */
    public Object d;
    /** Landroid/support/v4/media/session/MediaSessionCompat$b$a; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).a = o0;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$b$b.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$b$b) o0).$init(self);
        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).b = o0;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.lang.ref.WeakReference) o0).$init(o1);
        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).d = o0;
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        return;
    }

    /** B(J)V */
    public static void B(Object self, long arg1) throws Throwable {
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        return;
    }

    /** D(Landroid/support/v4/media/session/MediaSessionCompat$c;Landroid/os/Handler;)V */
    public static void D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$b) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) o1).$init(arg1);
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).d = o1;
                        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$b) self).e;
                        i2 = 0;
                        o2 = null;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.os.Handler) o1).removeCallbacksAndMessages(o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (arg2 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.v4.media.session.MediaSessionCompat$b$a.$allocate();
                        arg1 = ((api.android.os.Handler) arg2).getLooper();
                        ((api.android.support.v4.media.session.MediaSessionCompat$b$a) o2).$init(self, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).e = o2;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Landroid/support/v4/media/session/MediaSessionCompat$c;Landroid/os/Handler;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.support.v4.media.session.MediaSessionCompat$b) self).c;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) self).c = i0;
                    i1 = 1;
                    ((api.android.os.Handler) arg2).removeMessages(i1);
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$c) arg1).b();
                    l2 = 0L;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    l4 = l2;
                    block = 5; continue;
                case 4:
                    l4 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).b();
                case 5:
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    iA1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).h();
                    iA2 = 3;
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    iA1 = i1;
                    block = 9; continue;
                case 8:
                    iA1 = i0;
                case 9:
                    l6 = 516L;
                    l6 = l6 & l4;
                    iA2 = Long.compare(l6, l2);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    iA2 = i1;
                    block = 12; continue;
                case 11:
                    iA2 = i0;
                case 12:
                    l6 = 514L;
                    l4 = l4 & l6;
                    i2 = Long.compare(l4, l2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i0 = i1;
                case 14:
                    if (iA1 == 0) { block = 17; continue; }
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) self).h();
                    block = 20; continue;
                case 17:
                    if (iA1 != 0) { block = 20; continue; }
                case 18:
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    ((api.android.support.v4.media.session.MediaSessionCompat$b) self).i();
                case 20:
                    return;
            }
        }
    }

    /** b(Landroid/support/v4/media/MediaDescriptionCompat;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        return;
    }

    /** c(Landroid/support/v4/media/MediaDescriptionCompat;I)V */
    public static void c(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** d(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** e(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        return;
    }

    /** g(Landroid/content/Intent;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        return;
    }

    /** j(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** k(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** l(Landroid/net/Uri;Landroid/os/Bundle;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        return;
    }

    /** n(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** o(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** p(Landroid/net/Uri;Landroid/os/Bundle;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** q(Landroid/support/v4/media/MediaDescriptionCompat;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        return;
    }

    /** s(J)V */
    public static void s(Object self, long arg1) throws Throwable {
        return;
    }

    /** t(Z)V */
    public static void t(Object self, int arg1) throws Throwable {
        return;
    }

    /** u(F)V */
    public static void u(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        return;
    }

    /** v(Landroid/support/v4/media/RatingCompat;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        return;
    }

    /** w(Landroid/support/v4/media/RatingCompat;Landroid/os/Bundle;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** x(I)V */
    public static void x(Object self, int arg1) throws Throwable {
        return;
    }

    /** y(I)V */
    public static void y(Object self, int arg1) throws Throwable {
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        return;
    }
}
