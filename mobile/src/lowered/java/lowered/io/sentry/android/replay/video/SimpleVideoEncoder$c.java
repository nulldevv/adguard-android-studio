package lowered.io.sentry.android.replay.video;

/** SimpleVideoEncoder.kt (io.sentry.android.replay.video.c) */
public final class SimpleVideoEncoder$c {
    /** Lio/sentry/q2; */
    public Object options;
    /** Lio/sentry/android/replay/video/a; */
    public Object muxerConfig;
    /** Lt7/a; */
    public Object onClose;
    /** Le7/g; */
    public Object hasExynosCodec;
    /** Landroid/media/MediaCodec; */
    public Object mediaCodec;
    /** Le7/g; */
    public Object mediaFormat;
    /** Landroid/media/MediaCodec$BufferInfo; */
    public Object bufferInfo;
    /** Lio/sentry/android/replay/video/b; */
    public Object frameMuxer;
    /** Landroid/view/Surface; */
    public Object surface;

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/video/a;Lt7/a;)V */
    public static void initialize(Object self, Object options, Object arg2, Object onClose) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    o0 = "muxerConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options = options;
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).muxerConfig = arg2;
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).onClose = onClose;
                    options = api.e7.Lazy$k.NONE;
                    onClose = api.io.sentry.android.replay.video.SimpleVideoEncoder$a.e;
                    onClose = api.e7.h.a(options, onClose);
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).hasExynosCodec = onClose;
                    iA3 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).getHasExynosCodec();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    onClose = "c2.android.avc.encoder";
                    onClose = api.android.media.MediaCodec.createByCodecName(onClose);
                    block = 3; continue;
                case 2:
                    onClose = ((api.io.sentry.android.replay.video.a) arg2).d();
                    onClose = api.android.media.MediaCodec.createEncoderByType(onClose);
                case 3:
                    o0 = "if (hasExynosCodec) {\n  \u2026onfig.mimeType)\n        }";
                    api.kotlin.jvm.internal.Intrinsics.f(onClose, o0);
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec = onClose;
                    onClose = api.io.sentry.android.replay.video.SimpleVideoEncoder$b.$allocate();
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$b) onClose).$init(self);
                    options = api.e7.h.a(options, onClose);
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaFormat = options;
                    options = api.android.media.MediaCodec$BufferInfo.$allocate();
                    ((api.android.media.MediaCodec$BufferInfo) options).$init();
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo = options;
                    options = api.io.sentry.android.replay.video.SimpleMp4FrameMuxer.$allocate();
                    onClose = ((api.io.sentry.android.replay.video.a) arg2).b();
                    onClose = ((api.java.io.File) onClose).getAbsolutePath();
                    o0 = "muxerConfig.file.absolutePath";
                    api.kotlin.jvm.internal.Intrinsics.f(onClose, o0);
                    iA2 = ((api.io.sentry.android.replay.video.a) arg2).c();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) options).$init(onClose, Float.intBitsToFloat(iA2));
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer = options;
                    return;
            }
        }
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/android/replay/video/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Z)V */
    public static void a(Object self, int endOfStream) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "[Encoder]: drainCodec(";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(endOfStream);
                    i3 = 41;
                    ((api.java.lang.StringBuilder) o2).append$3(i3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o4);
                    if (endOfStream == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = "[Encoder]: sending EOS to encoder";
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o0).c(o1, o2, o4);
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    ((api.android.media.MediaCodec) o0).signalEndOfInputStream();
                case 2:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    o0 = ((api.android.media.MediaCodec) o0).getOutputBuffers();
                case 3:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    l4 = 100000L;
                    i1 = ((api.android.media.MediaCodec) o1).dequeueOutputBuffer(o2, l4);
                    i2 = -1;
                    if (i1 != i2) { block = 7; continue; }
                case 4:
                    if (endOfStream != 0) { block = 6; continue; }
                case 5:
                    block = 27; continue;
                case 6:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o4 = "[Encoder]: no output available, spinning to await EOS";
                    o5 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o1).c(o2, o4, o5);
                    block = 3; continue;
                case 7:
                    i2 = -3;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    o0 = ((api.android.media.MediaCodec) o0).getOutputBuffers();
                    block = 3; continue;
                case 9:
                    i2 = -2;
                    if (i1 != i2) { block = 13; continue; }
                case 10:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
                    i1 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o1).b();
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    o1 = ((api.android.media.MediaCodec) o1).getOutputFormat();
                    o2 = "mediaCodec.outputFormat";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "[Encoder]: encoder output format changed: ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o1);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    o6 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o2).c(o4, o5, o6);
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
                    ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o2).e(o1);
                    block = 3; continue;
                case 12:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "format changed twice";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 13:
                    if (i1 >= 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o2).c(o4, o1, o5);
                    block = 3; continue;
                case 15:
                    if (o0 == null) { block = 28; continue; }
                case 16:
                    o2 = ((Object[]) o0)[i1];
                    if (o2 == null) { block = 28; continue; }
                case 17:
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    i4 = ((api.android.media.MediaCodec$BufferInfo) o4).flags;
                    i4 = i4 & 2;
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                    o5 = api.io.sentry.SentryLevel.DEBUG;
                    o6 = "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG";
                    o7 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o4).c(o5, o6, o7);
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    ((api.android.media.MediaCodec$BufferInfo) o4).size = i3;
                case 19:
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    i4 = ((api.android.media.MediaCodec$BufferInfo) o4).size;
                    if (i4 == 0) { block = 23; continue; }
                case 20:
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
                    i4 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o4).b();
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    o4 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
                    o5 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o4).c(o2, o5);
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o4 = api.io.sentry.SentryLevel.DEBUG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "[Encoder]: sent ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    i6 = ((api.android.media.MediaCodec$BufferInfo) o6).size;
                    ((api.java.lang.StringBuilder) o5).append(i6);
                    o6 = " bytes to muxer";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    o6 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) o2).c(o4, o5, o6);
                    block = 23; continue;
                case 22:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "muxer hasn\'t started";
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 23:
                    o2 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                    ((api.android.media.MediaCodec) o2).releaseOutputBuffer(i1, i3);
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).bufferInfo;
                    i1 = ((api.android.media.MediaCodec$BufferInfo) o1).flags;
                    i1 = i1 & 4;
                    if (i1 == 0) { block = 3; continue; }
                case 24:
                    if (endOfStream != 0) { block = 26; continue; }
                case 25:
                    oA1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    oA1 = ((api.io.sentry.SentryOptions) oA1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "[Encoder]: reached end of stream unexpectedly";
                    o2 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) oA1).c(o0, o1, o2);
                    block = 27; continue;
                case 26:
                    oA1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    oA1 = ((api.io.sentry.SentryOptions) oA1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = "[Encoder]: end of stream reached";
                    o2 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) oA1).c(o0, o1, o2);
                case 27:
                    return;
                case 28:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "encoderOutputBuffer ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " was null";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.RuntimeException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** b(Landroid/graphics/Bitmap;)V */
    public static void b(Object self, Object image) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "image";
                    api.kotlin.jvm.internal.Intrinsics.g(image, o0);
                    o0 = api.android.os.Build.MANUFACTURER;
                    o1 = "MANUFACTURER";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "xiaomi";
                    i2 = 1;
                    i0 = api.N8.o.N(o0, o1, i2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).surface;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.Surface) o0).lockCanvas(o1);
                    block = 6; continue;
                case 3:
                    o0 = o1;
                    block = 6; continue;
                case 4:
                    o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).surface;
                    if (o0 == null) { block = 3; continue; }
                case 5:
                    o0 = ((api.android.view.Surface) o0).lockHardwareCanvas();
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) o0).drawBitmap(image, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o1);
                case 8:
                    image = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).surface;
                    if (image == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.Surface) image).unlockCanvasAndPost(o0);
                case 10:
                    iA1 = 0;
                    image = null;
                    ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).a(iA1);
                    return;
            }
        }
    }

    /** c()J */
    public static long getDuration(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
        l0 = ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o0).a();
        return l0;
    }

    /** d()Z */
    public static int getHasExynosCodec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).hasExynosCodec;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** e()Landroid/media/MediaCodec; */
    public static Object getMediaCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
        return o0;
    }

    /** f()Landroid/media/MediaFormat; */
    public static Object getMediaFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaFormat;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.media.MediaFormat.class);
        return o0;
    }

    /** g()Lio/sentry/android/replay/video/a; */
    public static Object getMuxerConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).muxerConfig;
        return o0;
    }

    /** h()Lio/sentry/q2; */
    public static Object getOptions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).onClose;
                        if (o0 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.t7.Functions$a) o0).invoke();
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        i0 = 1;
                        ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).a(i0);
                        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                        ((api.android.media.MediaCodec) o0).stop();
                        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
                        ((api.android.media.MediaCodec) o0).release();
                        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).surface;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        ((api.android.view.Surface) o0).release();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).frameMuxer;
                        ((api.io.sentry.android.replay.video.SimpleMp4FrameMuxer) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).options;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Failed to properly release video encoder";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                case 8:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
        o1 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).getMediaFormat();
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.android.media.MediaCodec) o0).configure(o1, o2, o2, i3);
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
        o0 = ((api.android.media.MediaCodec) o0).createInputSurface();
        ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).surface = o0;
        o0 = ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).mediaCodec;
        ((api.android.media.MediaCodec) o0).start();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.replay.video.SimpleVideoEncoder$c) self).a(i0);
        return;
    }
}
