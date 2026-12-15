package lowered.io.sentry.android.replay.video;

/** SimpleMp4FrameMuxer.kt (io.sentry.android.replay.video.b) */
public final class SimpleMp4FrameMuxer {
    public long frameDurationUsec;
    /** Landroid/media/MediaMuxer; */
    public Object muxer;
    public boolean started;
    public int videoTrackIndex;
    public int videoFrames;
    public long finalVideoTime;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;F)V */
    public static void initialize(Object self, Object path, float fps) throws Throwable {
        int bits2 = Float.floatToRawIntBits(fps);
        Object o0 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        o0 = "path";
        api.kotlin.jvm.internal.Intrinsics.g(path, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMicros(l1);
        i0 = Float.floatToRawIntBits((float) l0);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits2));
        l0 = (long) Float.intBitsToFloat(i0);
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).frameDurationUsec = l0;
        oA2 = api.android.media.MediaMuxer.$allocate();
        i0 = 0;
        o0 = null;
        ((api.android.media.MediaMuxer) oA2).$init(path, i0);
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer = oA2;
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
                    i0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).videoFrames;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    return l0;
                case 2:
                    o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l1 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).finalVideoTime;
                    l3 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).frameDurationUsec;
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
        i0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).started;
        return i0;
    }

    /** c(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V */
    public static void c(Object self, Object encodedData, Object bufferInfo) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = "encodedData";
        api.kotlin.jvm.internal.Intrinsics.g(encodedData, o0);
        o0 = "bufferInfo";
        api.kotlin.jvm.internal.Intrinsics.g(bufferInfo, o0);
        l0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).frameDurationUsec;
        i2 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).videoFrames;
        i3 = i2 + 1;
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).videoFrames = i3;
        l2 = (long) i2;
        l0 = l0 * l2;
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).finalVideoTime = l0;
        ((api.android.media.MediaCodec$BufferInfo) bufferInfo).presentationTimeUs = l0;
        o0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer;
        i1 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).videoTrackIndex;
        ((api.android.media.MediaMuxer) o0).writeSampleData(i1, encodedData, bufferInfo);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer;
        ((api.android.media.MediaMuxer) o0).stop();
        o0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer;
        ((api.android.media.MediaMuxer) o0).release();
        return;
    }

    /** e(Landroid/media/MediaFormat;)V */
    public static void e(Object self, Object videoFormat) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "videoFormat";
        api.kotlin.jvm.internal.Intrinsics.g(videoFormat, o0);
        o0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer;
        iA1 = ((api.android.media.MediaMuxer) o0).addTrack(videoFormat);
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).videoTrackIndex = iA1;
        videoFormat = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).muxer;
        ((api.android.media.MediaMuxer) videoFormat).start();
        iA1 = 1;
        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) self).started = iA1;
        return;
    }
}
