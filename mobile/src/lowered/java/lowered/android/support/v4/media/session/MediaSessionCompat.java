package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat) */
public final class MediaSessionCompat {
    public static int d;
    /** Landroid/support/v4/media/session/MediaSessionCompat$c; */
    public Object a;
    /** Landroid/support/v4/media/session/MediaControllerCompat; */
    public Object b;
    /** Ljava/util/ArrayList; */
    public Object c;

    /** <init>(Landroid/content/Context;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat) self).$init(arg1, arg2, o0, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.android.support.v4.media.session.MediaSessionCompat) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;Landroid/os/Bundle;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.android.support.v4.media.session.MediaSessionCompat) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;Landroid/os/Bundle;Landroidx/versionedparcelable/VersionedParcelable;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.android.support.v4.media.session.MediaSessionCompat) self).c = o0;
                    if (arg1 == null) { block = 18; continue; }
                case 1:
                    i0 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i0 != 0) { block = 17; continue; }
                case 2:
                    if (arg3 != null) { block = 5; continue; }
                case 3:
                    arg3 = api.androidx.media.session.MediaButtonReceiver.getMediaButtonReceiverComponent(arg1);
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    o0 = "MediaSessionCompat";
                    o1 = "Couldn\'t find a unique registered media button receiver in the given context.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 5:
                    if (arg3 == null) { block = 8; continue; }
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    arg4 = api.android.content.Intent.$allocate();
                    o0 = "android.intent.action.MEDIA_BUTTON";
                    ((api.android.content.Intent) arg4).$init(o0);
                    ((api.android.content.Intent) arg4).setComponent(arg3);
                    iA3 = 0;
                    arg3 = null;
                    arg4 = api.android.app.PendingIntent.getBroadcast(arg1, iA3, arg4, iA3);
                case 8:
                    iA3 = api.android.os.Build$VERSION.SDK_INT;
                    arg2 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a(arg1, arg2, arg5);
                    i0 = 29;
                    if (iA3 < i0) { block = 10; continue; }
                case 9:
                    arg3 = api.android.support.v4.media.session.MediaSessionCompat$f.$allocate();
                    ((api.android.support.v4.media.session.MediaSessionCompat$f) arg3).$init(arg2, arg6, arg5);
                    ((api.android.support.v4.media.session.MediaSessionCompat) self).a = arg3;
                    block = 11; continue;
                case 10:
                    arg3 = api.android.support.v4.media.session.MediaSessionCompat$e.$allocate();
                    ((api.android.support.v4.media.session.MediaSessionCompat$e) arg3).$init(arg2, arg6, arg5);
                    ((api.android.support.v4.media.session.MediaSessionCompat) self).a = arg3;
                case 11:
                    arg2 = api.android.os.Handler.$allocate();
                    arg3 = api.android.os.Looper.myLooper();
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    arg3 = api.android.os.Looper.myLooper();
                    block = 14; continue;
                case 13:
                    arg3 = api.android.os.Looper.getMainLooper();
                case 14:
                    ((api.android.os.Handler) arg2).$init(arg3);
                    arg3 = api.android.support.v4.media.session.MediaSessionCompat$a.$allocate();
                    ((api.android.support.v4.media.session.MediaSessionCompat$a) arg3).$init(self);
                    ((api.android.support.v4.media.session.MediaSessionCompat) self).i(arg3, arg2);
                    arg2 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) arg2).g(arg4);
                    arg2 = api.android.support.v4.media.session.MediaControllerCompat.$allocate();
                    ((api.android.support.v4.media.session.MediaControllerCompat) arg2).$init(arg1, self);
                    ((api.android.support.v4.media.session.MediaSessionCompat) self).b = arg2;
                    iA2 = api.android.support.v4.media.session.MediaSessionCompat.d;
                    if (iA2 != 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA2 = 1;
                    iA3 = 0x43a00000;
                    iA1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(iA2, Float.intBitsToFloat(iA3), arg1));
                    iA2 = 0x3f000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    api.android.support.v4.media.session.MediaSessionCompat.d = iA1;
                case 16:
                    return;
                case 17:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "tag must not be null or empty";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "context must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Landroid/os/Bundle;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.support.v4.media.session.MediaSessionCompat.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    ((api.android.os.Bundle) arg1).setClassLoader(o0);
                case 2:
                    return;
            }
        }
    }

    /** e(Landroid/support/v4/media/session/PlaybackStateCompat;Landroid/support/v4/media/MediaMetadataCompat;)Landroid/support/v4/media/session/PlaybackStateCompat; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l9 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 17; continue; }
                case 1:
                    l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).g();
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    i0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).h();
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).h();
                    i1 = 4;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).h();
                    i1 = 5;
                    if (i0 != i1) { block = 17; continue; }
                case 6:
                    l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).d();
                    l4 = 0L;
                    i6 = Long.compare(l0, l4);
                    if (i6 <= 0) { block = 17; continue; }
                case 7:
                    l12 = api.android.os.SystemClock.elapsedRealtime();
                    i6 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) arg1).e());
                    l0 = l12 - l0;
                    i0 = Float.floatToRawIntBits((float) l0);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i0));
                    l0 = (long) Float.intBitsToFloat(i6);
                    l6 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).g();
                    l0 = l0 + l6;
                    if (arg2 == null) { block = 10; continue; }
                case 8:
                    o6 = "android.media.metadata.DURATION";
                    i7 = ((api.android.support.v4.media.MediaMetadataCompat) arg2).a(o6);
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    l2 = ((api.android.support.v4.media.MediaMetadataCompat) arg2).d(o6);
                case 10:
                    iA1 = Long.compare(l2, l4);
                    if (iA1 < 0) { block = 13; continue; }
                case 11:
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 13; continue; }
                case 12:
                    l9 = l2;
                    block = 16; continue;
                case 13:
                    iA1 = Long.compare(l0, l4);
                    if (iA1 >= 0) { block = 15; continue; }
                case 14:
                    l9 = l4;
                    block = 16; continue;
                case 15:
                    l9 = l0;
                case 16:
                    o7 = api.android.support.v4.media.session.PlaybackStateCompat$b.$allocate();
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) o7).$init(arg1);
                    i8 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).h();
                    i11 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) arg1).e());
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o7).e(i8, l9, Float.intBitsToFloat(i11), l12);
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).b();
                case 17:
                    return arg1;
            }
        }
    }

    /** l(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.b(arg1);
                case 3:
                    try {
                        ((api.android.os.BaseBundle) arg1).isEmpty();
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = "MediaSessionCompat";
                    o1 = "Could not unparcel the data.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o1);
                    return o0;
            }
        }
    }

    /** a(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroid/media/session/MediaSession; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.android.support.v4.media.session.c.a(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg3 = api.android.media.session.MediaSession.$allocate();
                    ((api.android.media.session.MediaSession) arg3).$init(arg1, arg2);
                    return arg3;
            }
        }
    }

    /** c()Landroid/support/v4/media/session/MediaControllerCompat; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).b;
        return o0;
    }

    /** d()Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).a();
        return o0;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
        ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).c();
        return;
    }

    /** g(Z)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).h(arg1);
                    oA1 = ((api.android.support.v4.media.session.MediaSessionCompat) self).c;
                    oA1 = ((api.java.util.ArrayList) oA1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaSessionCompat$g.class);
                    ((api.android.support.v4.media.session.MediaSessionCompat$g) o0).a();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(Landroid/support/v4/media/session/MediaSessionCompat$b;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.session.MediaSessionCompat) self).i(arg1, o0);
        return;
    }

    /** i(Landroid/support/v4/media/session/MediaSessionCompat$b;Landroid/os/Handler;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) arg1).d(arg2, arg2);
                    block = 6; continue;
                case 2:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) arg2).$init();
                case 5:
                    ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).d(arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** j(Landroid/support/v4/media/MediaMetadataCompat;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
        ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).f(arg1);
        return;
    }

    /** k(Landroid/support/v4/media/session/PlaybackStateCompat;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
        ((api.android.support.v4.media.session.MediaSessionCompat$c) o0).j(arg1);
        return;
    }
}
