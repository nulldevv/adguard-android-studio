package lowered.android.support.v4.media.session;

/** PlaybackStateCompat.java (android.support.v4.media.session.PlaybackStateCompat$b) */
public final class PlaybackStateCompat$b {
    /** Ljava/util/List; */
    public Object a;
    public int b;
    public long c;
    public long d;
    public float e;
    public long f;
    public int g;
    /** Ljava/lang/CharSequence; */
    public Object h;
    public long i;
    public long j;
    /** Landroid/os/Bundle; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).a = o0;
        l0 = -1L;
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).j = l0;
        return;
    }

    /** <init>(Landroid/support/v4/media/session/PlaybackStateCompat;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).a = o0;
                    l1 = -1L;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).j = l1;
                    i1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).e;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).b = i1;
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).i;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).c = l1;
                    i1 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) arg1).k);
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).e = Float.intBitsToFloat(i1);
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).o;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).i = l1;
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).j;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).d = l1;
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).l;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).f = l1;
                    i1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).m;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).g = i1;
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).n;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).h = o1;
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).p;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).addAll(o1);
                case 2:
                    l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).q;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).j = l0;
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).r;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).k = arg1;
                    return;
            }
        }
    }

    /** a(Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;)Landroid/support/v4/media/session/PlaybackStateCompat$b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).a;
                    ((api.java.util.List) o0).add(arg1);
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "You may not add a null CustomAction to PlaybackStateCompat";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Landroid/support/v4/media/session/PlaybackStateCompat; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o11 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i7 = 0, i10 = 0, i20 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l12 = 0L, l15 = 0L;
        o0 = self;
        o18 = api.android.support.v4.media.session.PlaybackStateCompat.$allocate();
        o1 = o18;
        i2 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).b;
        l3 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).c;
        l5 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).d;
        i7 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).e);
        l8 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).f;
        i10 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).g;
        o11 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).h;
        l12 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).i;
        o14 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).a;
        o19 = o1;
        i20 = i2;
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).j;
        l15 = l1;
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).k;
        o17 = o1;
        o1 = o19;
        i2 = i20;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o1).$init(i2, l3, l5, Float.intBitsToFloat(i7), l8, i10, o11, l12, o14, l15, o17);
        return o18;
    }

    /** c(J)Landroid/support/v4/media/session/PlaybackStateCompat$b; */
    public static Object c(Object self, long arg1) throws Throwable {
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).f = arg1;
        return self;
    }

    /** d(IJF)Landroid/support/v4/media/session/PlaybackStateCompat$b; */
    public static Object d(Object self, int arg1, long arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null;
        int i1 = 0, i4 = 0;
        long l2 = 0L, l5 = 0L;
        l5 = api.android.os.SystemClock.elapsedRealtime();
        o0 = self;
        i1 = arg1;
        l2 = arg2;
        i4 = bits3;
        oA1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) o0).e(i1, l2, Float.intBitsToFloat(i4), l5);
        return oA1;
    }

    /** e(IJFJ)Landroid/support/v4/media/session/PlaybackStateCompat$b; */
    public static Object e(Object self, int arg1, long arg2, float arg3, long arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).b = arg1;
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).c = arg2;
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).i = arg4;
        ((api.android.support.v4.media.session.PlaybackStateCompat$b) self).e = Float.intBitsToFloat(bits3);
        return self;
    }
}
