package lowered.io.sentry.android.replay.video;

/** SimpleVideoEncoder.kt (io.sentry.android.replay.video.c$b) */
public final class SimpleVideoEncoder$b {
    /** Lio/sentry/android/replay/video/c; */
    public Object e;

    /** <init>(Lio/sentry/android/replay/video/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Landroid/media/MediaFormat; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o0).getMuxerConfig();
                    i0 = ((api.io.sentry.android.replay.video.a) o0).a();
                case 1:
                    try {
                        o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                        o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o1).getMediaCodec();
                        o1 = ((api.android.media.MediaCodec) o1).getCodecInfo();
                        o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                        o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o2).getMuxerConfig();
                        o2 = ((api.io.sentry.android.replay.video.a) o2).d();
                        o1 = ((api.android.media.MediaCodecInfo) o1).getCapabilitiesForType(o2);
                        o1 = ((api.android.media.MediaCodecInfo$CodecCapabilities) o1).getVideoCapabilities();
                        o2 = ((api.android.media.MediaCodecInfo$VideoCapabilities) o1).getBitrateRange();
                        o3 = api.java.lang.Integer.valueOf(i0);
                        i2 = ((api.android.util.Range) o2).contains(o3);
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                        o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o2).getOptions();
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o3 = api.io.sentry.SentryLevel.DEBUG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Encoder doesn\'t support the provided bitRate: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(i0);
                        o5 = ", the value will be clamped to the closest one";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        i5 = 0;
                        o5 = null;
                        o5 = new api.java.lang.Object[i5];
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                        o1 = ((api.android.media.MediaCodecInfo$VideoCapabilities) o1).getBitrateRange();
                        o2 = api.java.lang.Integer.valueOf(i0);
                        o1 = ((api.android.util.Range) o1).clamp(o2);
                        o2 = "videoCapabilities.bitrateRange.clamp(bitRate)";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                        i0 = ((api.java.lang.Number) o1).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o2).getOptions();
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "Could not retrieve MediaCodec info";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                case 5:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o1).getMuxerConfig();
                    o1 = ((api.io.sentry.android.replay.video.a) o1).d();
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o2).getMuxerConfig();
                    i2 = ((api.io.sentry.android.replay.video.a) o2).f();
                    o3 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o3 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o3).getMuxerConfig();
                    i3 = ((api.io.sentry.android.replay.video.a) o3).e();
                    o1 = api.android.media.MediaFormat.createVideoFormat(o1, i2, i3);
                    o2 = "createVideoFormat(\n     \u2026recordingHeight\n        )";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = "color-format";
                    i3 = 0x7f000789;
                    ((api.android.media.MediaFormat) o1).setInteger(o2, i3);
                    o2 = "bitrate";
                    ((api.android.media.MediaFormat) o1).setInteger(o2, i0);
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).e;
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) o0).getMuxerConfig();
                    i0 = ((api.io.sentry.android.replay.video.a) o0).c();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o2 = "frame-rate";
                    ((api.android.media.MediaFormat) o1).setFloat(o2, Float.intBitsToFloat(i0));
                    o0 = "i-frame-interval";
                    i2 = 6;
                    ((api.android.media.MediaFormat) o1).setInteger(o0, i2);
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) self).a();
        return o0;
    }
}
