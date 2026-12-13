package io.sentry.android.replay.video;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.nio.ByteBuffer;
import p139N8.Strings2;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.video.c, reason: use source file name */
/* JADX INFO: compiled from: SimpleVideoEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001a\u0010(\u001a\u00020$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001b\u0010,\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00104R\u0011\u00108\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b\u001c\u00107¨\u00069"}, m34209d2 = {"Lio/sentry/android/replay/video/c;", "", "Lio/sentry/q2;", "options", "Lio/sentry/android/replay/video/a;", "muxerConfig", "Lkotlin/Function0;", "Le7/E;", "onClose", "<init>", "(Lio/sentry/q2;Lio/sentry/android/replay/video/a;Lt7/a;)V", "j", "()V", "Landroid/graphics/Bitmap;", "image", "b", "(Landroid/graphics/Bitmap;)V", IntegerTokenConverter.CONVERTER_KEY, "", "endOfStream", "a", "(Z)V", "Lio/sentry/q2;", "h", "()Lio/sentry/q2;", "Lio/sentry/android/replay/video/a;", "g", "()Lio/sentry/android/replay/video/a;", "c", "Lt7/a;", "getOnClose", "()Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Le7/g;", "()Z", "hasExynosCodec", "Landroid/media/MediaCodec;", "e", "Landroid/media/MediaCodec;", "()Landroid/media/MediaCodec;", "mediaCodec", "Landroid/media/MediaFormat;", "f", "()Landroid/media/MediaFormat;", "mediaFormat", "Landroid/media/MediaCodec$BufferInfo;", "Landroid/media/MediaCodec$BufferInfo;", "bufferInfo", "Lio/sentry/android/replay/video/b;", "Lio/sentry/android/replay/video/b;", "frameMuxer", "Landroid/view/Surface;", "Landroid/view/Surface;", "surface", "", "()J", "duration", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
@TargetApi(26)
public final class SimpleVideoEncoder2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SentryOptions options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MuxerConfig muxerConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> onClose;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5 hasExynosCodec;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MediaCodec mediaCodec;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy5 mediaFormat;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MediaCodec.BufferInfo bufferInfo;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SimpleMp4FrameMuxer frameMuxer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Surface surface;

    /* JADX INFO: renamed from: io.sentry.android.replay.video.c$a */
    /* JADX INFO: compiled from: SimpleVideoEncoder.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f35074e = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9 = false;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics3.m34266f(codecInfos, "MediaCodecList(MediaCode…)\n            .codecInfos");
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                String name = mediaCodecInfo.getName();
                Intrinsics3.m34266f(name, "it.name");
                if (Strings2.m9018P(name, "c2.exynos", false, 2, null)) {
                    z9 = true;
                    break;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.video.c$b */
    /* JADX INFO: compiled from: SimpleVideoEncoder.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/media/MediaFormat;", "a", "()Landroid/media/MediaFormat;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<MediaFormat> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFormat invoke() {
            int bitRate = SimpleVideoEncoder2.this.getMuxerConfig().getBitRate();
            try {
                MediaCodecInfo.VideoCapabilities videoCapabilities = SimpleVideoEncoder2.this.getMediaCodec().getCodecInfo().getCapabilitiesForType(SimpleVideoEncoder2.this.getMuxerConfig().getMimeType()).getVideoCapabilities();
                if (!videoCapabilities.getBitrateRange().contains(Integer.valueOf(bitRate))) {
                    SimpleVideoEncoder2.this.getOptions().getLogger().mo30037c(SentryLevel.DEBUG, "Encoder doesn't support the provided bitRate: " + bitRate + ", the value will be clamped to the closest one", new Object[0]);
                    Object objClamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(bitRate));
                    Intrinsics3.m34266f(objClamp, "videoCapabilities.bitrateRange.clamp(bitRate)");
                    bitRate = ((Number) objClamp).intValue();
                }
            } catch (Throwable th) {
                SimpleVideoEncoder2.this.getOptions().getLogger().mo30036b(SentryLevel.DEBUG, "Could not retrieve MediaCodec info", th);
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(SimpleVideoEncoder2.this.getMuxerConfig().getMimeType(), SimpleVideoEncoder2.this.getMuxerConfig().getRecordingWidth(), SimpleVideoEncoder2.this.getMuxerConfig().getRecordingHeight());
            Intrinsics3.m34266f(mediaFormatCreateVideoFormat, "createVideoFormat(\n     …recordingHeight\n        )");
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", bitRate);
            mediaFormatCreateVideoFormat.setFloat("frame-rate", SimpleVideoEncoder2.this.getMuxerConfig().getFrameRate());
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 6);
            return mediaFormatCreateVideoFormat;
        }
    }

    public SimpleVideoEncoder2(SentryOptions options, MuxerConfig muxerConfig, InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(options, "options");
        Intrinsics3.m34267g(muxerConfig, "muxerConfig");
        this.options = options;
        this.muxerConfig = muxerConfig;
        this.onClose = interfaceC10177a;
        Lazy7 lazy7 = Lazy7.NONE;
        this.hasExynosCodec = LazyJVM.m27661a(lazy7, a.f35074e);
        MediaCodec mediaCodecCreateByCodecName = m31466d() ? MediaCodec.createByCodecName("c2.android.avc.encoder") : MediaCodec.createEncoderByType(muxerConfig.getMimeType());
        Intrinsics3.m34266f(mediaCodecCreateByCodecName, "if (hasExynosCodec) {\n  …onfig.mimeType)\n        }");
        this.mediaCodec = mediaCodecCreateByCodecName;
        this.mediaFormat = LazyJVM.m27661a(lazy7, new b());
        this.bufferInfo = new MediaCodec.BufferInfo();
        String absolutePath = muxerConfig.getFile().getAbsolutePath();
        Intrinsics3.m34266f(absolutePath, "muxerConfig.file.absolutePath");
        this.frameMuxer = new SimpleMp4FrameMuxer(absolutePath, muxerConfig.getFrameRate());
    }

    /* JADX INFO: renamed from: a */
    public final void m31463a(boolean endOfStream) {
        ByteBuffer byteBuffer;
        ILogger logger = this.options.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "[Encoder]: drainCodec(" + endOfStream + CoreConstants.RIGHT_PARENTHESIS_CHAR, new Object[0]);
        if (endOfStream) {
            this.options.getLogger().mo30037c(sentryLevel, "[Encoder]: sending EOS to encoder", new Object[0]);
            this.mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = this.mediaCodec.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(this.bufferInfo, 100000L);
            if (iDequeueOutputBuffer == -1) {
                if (!endOfStream) {
                    return;
                } else {
                    this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.mediaCodec.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this.frameMuxer.getStarted()) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat outputFormat = this.mediaCodec.getOutputFormat();
                Intrinsics3.m34266f(outputFormat, "mediaCodec.outputFormat");
                this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                this.frameMuxer.m31462e(outputFormat);
            } else if (iDequeueOutputBuffer < 0) {
                this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer, new Object[0]);
            } else {
                if (outputBuffers == null || (byteBuffer = outputBuffers[iDequeueOutputBuffer]) == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                if ((this.bufferInfo.flags & 2) != 0) {
                    this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                    this.bufferInfo.size = 0;
                }
                if (this.bufferInfo.size != 0) {
                    if (!this.frameMuxer.getStarted()) {
                        throw new RuntimeException("muxer hasn't started");
                    }
                    this.frameMuxer.m31460c(byteBuffer, this.bufferInfo);
                    this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: sent " + this.bufferInfo.size + " bytes to muxer", new Object[0]);
                }
                this.mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.bufferInfo.flags & 4) != 0) {
                    if (endOfStream) {
                        this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                        return;
                    } else {
                        this.options.getLogger().mo30037c(SentryLevel.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX INFO: renamed from: b */
    public final void m31464b(Bitmap image) {
        Canvas canvasLockHardwareCanvas;
        Intrinsics3.m34267g(image, "image");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics3.m34266f(MANUFACTURER, "MANUFACTURER");
        if (Strings2.m9014N(MANUFACTURER, "xiaomi", true)) {
            Surface surface = this.surface;
            if (surface != null) {
                canvasLockHardwareCanvas = surface.lockCanvas(null);
            } else {
                canvasLockHardwareCanvas = null;
            }
        } else {
            Surface surface2 = this.surface;
            if (surface2 != null) {
                canvasLockHardwareCanvas = surface2.lockHardwareCanvas();
            } else {
                canvasLockHardwareCanvas = null;
            }
        }
        if (canvasLockHardwareCanvas != null) {
            canvasLockHardwareCanvas.drawBitmap(image, 0.0f, 0.0f, (Paint) null);
        }
        Surface surface3 = this.surface;
        if (surface3 != null) {
            surface3.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        m31463a(false);
    }

    /* JADX INFO: renamed from: c */
    public final long m31465c() {
        return this.frameMuxer.m31458a();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31466d() {
        return ((Boolean) this.hasExynosCodec.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final MediaCodec getMediaCodec() {
        return this.mediaCodec;
    }

    /* JADX INFO: renamed from: f */
    public final MediaFormat m31468f() {
        return (MediaFormat) this.mediaFormat.getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final MuxerConfig getMuxerConfig() {
        return this.muxerConfig;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SentryOptions getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: i */
    public final void m31471i() {
        try {
            InterfaceC10177a<Unit> interfaceC10177a = this.onClose;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
            m31463a(true);
            this.mediaCodec.stop();
            this.mediaCodec.release();
            Surface surface = this.surface;
            if (surface != null) {
                surface.release();
            }
            this.frameMuxer.m31461d();
        } catch (Throwable th) {
            this.options.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to properly release video encoder", th);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m31472j() {
        this.mediaCodec.configure(m31468f(), (Surface) null, (MediaCrypto) null, 1);
        this.surface = this.mediaCodec.createInputSurface();
        this.mediaCodec.start();
        m31463a(false);
    }

    public /* synthetic */ SimpleVideoEncoder2(SentryOptions sentryOptions, MuxerConfig muxerConfig, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sentryOptions, muxerConfig, (i10 & 4) != 0 ? null : interfaceC10177a);
    }
}
