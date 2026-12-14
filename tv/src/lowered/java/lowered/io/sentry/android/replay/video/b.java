package lowered.io.sentry.android.replay.video;

/** io.sentry.android.replay.video.b */
public final class b {
    public long a;
    /** Landroid/media/MediaMuxer; */
    public Object b;
    public boolean c;
    public int d;
    public int e;
    public long f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;F)V */
    public static void initialize(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        o0 = "path";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMicros(l1);
        i0 = Float.floatToRawIntBits((float) l0);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits2));
        l0 = (long) Float.intBitsToFloat(i0);
        ((api.io.sentry.android.replay.video.b) self).a = l0;
        oA2 = api.android.media.MediaMuxer.$allocate();
        i0 = 0;
        o0 = null;
        ((api.android.media.MediaMuxer) oA2).$init(arg1, i0);
        ((api.io.sentry.android.replay.video.b) self).b = oA2;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.replay.video.b) self).e;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    return l0;
                case 2:
                    o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l1 = ((api.io.sentry.android.replay.video.b) self).f;
                    l3 = ((api.io.sentry.android.replay.video.b) self).a;
                    l1 = l1 + l3;
                    o3 = api.java.util.concurrent.TimeUnit.MICROSECONDS;
                    l0 = ((api.java.util.concurrent.TimeUnit) o0).convert(l1, o3);
                    return l0;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.video.b) self).c;
        return i0;
    }

    /** c(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = "encodedData";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bufferInfo";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        l0 = ((api.io.sentry.android.replay.video.b) self).a;
        i2 = ((api.io.sentry.android.replay.video.b) self).e;
        i3 = i2 + 1;
        ((api.io.sentry.android.replay.video.b) self).e = i3;
        l2 = (long) i2;
        l0 = l0 * l2;
        ((api.io.sentry.android.replay.video.b) self).f = l0;
        ((api.android.media.MediaCodec$BufferInfo) arg2).presentationTimeUs = l0;
        o0 = ((api.io.sentry.android.replay.video.b) self).b;
        i1 = ((api.io.sentry.android.replay.video.b) self).d;
        ((api.android.media.MediaMuxer) o0).writeSampleData(i1, arg1, arg2);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.b) self).b;
        ((api.android.media.MediaMuxer) o0).stop();
        o0 = ((api.io.sentry.android.replay.video.b) self).b;
        ((api.android.media.MediaMuxer) o0).release();
        return;
    }

    /** e(Landroid/media/MediaFormat;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "videoFormat";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.io.sentry.android.replay.video.b) self).b;
        iA1 = ((api.android.media.MediaMuxer) o0).addTrack(arg1);
        ((api.io.sentry.android.replay.video.b) self).d = iA1;
        arg1 = ((api.io.sentry.android.replay.video.b) self).b;
        ((api.android.media.MediaMuxer) arg1).start();
        iA1 = 1;
        ((api.io.sentry.android.replay.video.b) self).c = iA1;
        return;
    }
}
