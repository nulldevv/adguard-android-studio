package io.sentry.android.replay.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.compose.runtime.internal.StabilityInferred;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.video.b, reason: use source file name */
/* JADX INFO: compiled from: SimpleMp4FrameMuxer.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001b¨\u0006("}, m19802d2 = {"Lio/sentry/android/replay/video/b;", "", "", "path", "", "fps", "<init>", "(Ljava/lang/String;F)V", "", "b", "()Z", "Landroid/media/MediaFormat;", "videoFormat", "Lm6/E;", "e", "(Landroid/media/MediaFormat;)V", "Ljava/nio/ByteBuffer;", "encodedData", "Landroid/media/MediaCodec$BufferInfo;", "bufferInfo", "c", "(Ljava/nio/ByteBuffer;Landroid/media/MediaCodec$BufferInfo;)V", DateTokenConverter.CONVERTER_KEY, "()V", "", "a", "()J", "J", "frameDurationUsec", "Landroid/media/MediaMuxer;", "Landroid/media/MediaMuxer;", "muxer", "Z", "started", "", "I", "videoTrackIndex", "videoFrames", "f", "finalVideoTime", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SimpleMp4FrameMuxer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long frameDurationUsec;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MediaMuxer muxer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int videoTrackIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int videoFrames;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long finalVideoTime;

    public SimpleMp4FrameMuxer(String path, float f9) {
        Intrinsics.m19859f(path, "path");
        this.frameDurationUsec = (long) (TimeUnit.SECONDS.toMicros(1L) / f9);
        this.muxer = new MediaMuxer(path, 0);
    }

    /* JADX INFO: renamed from: a */
    public long m17278a() {
        if (this.videoFrames == 0) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.convert(this.finalVideoTime + this.frameDurationUsec, TimeUnit.MICROSECONDS);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getStarted() {
        return this.started;
    }

    /* JADX INFO: renamed from: c */
    public void m17280c(ByteBuffer encodedData, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.m19859f(encodedData, "encodedData");
        Intrinsics.m19859f(bufferInfo, "bufferInfo");
        long j9 = this.frameDurationUsec;
        int i9 = this.videoFrames;
        this.videoFrames = i9 + 1;
        long j10 = j9 * ((long) i9);
        this.finalVideoTime = j10;
        bufferInfo.presentationTimeUs = j10;
        this.muxer.writeSampleData(this.videoTrackIndex, encodedData, bufferInfo);
    }

    /* JADX INFO: renamed from: d */
    public void m17281d() {
        this.muxer.stop();
        this.muxer.release();
    }

    /* JADX INFO: renamed from: e */
    public void m17282e(MediaFormat videoFormat) {
        Intrinsics.m19859f(videoFormat, "videoFormat");
        this.videoTrackIndex = this.muxer.addTrack(videoFormat);
        this.muxer.start();
        this.started = true;
    }
}
