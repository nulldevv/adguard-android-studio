package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.SentryReplayOptions;
import p034D6.MathJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.s, reason: use source file name and from toString */
/* JADX INFO: compiled from: ScreenshotRecorder.kt */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred(parameters = 0)
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0015B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u001f"}, m19802d2 = {"Lio/sentry/android/replay/s;", "", "", "recordingWidth", "recordingHeight", "", "scaleFactorX", "scaleFactorY", "frameRate", "bitRate", "<init>", "(IIFFII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "c", "F", "e", "()F", "f", "g", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final /* data */ class ScreenshotRecorderConfig {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int recordingWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int recordingHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final float scaleFactorX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final float scaleFactorY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int frameRate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int bitRate;

    /* JADX INFO: renamed from: io.sentry.android.replay.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenshotRecorder.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lio/sentry/android/replay/s$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/sentry/s2;", "sessionReplay", "Lio/sentry/android/replay/s;", "b", "(Landroid/content/Context;Lio/sentry/s2;)Lio/sentry/android/replay/s;", "", "a", "(I)I", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final int m17217a(int i9) {
            int i10 = i9 % 16;
            return i10 <= 8 ? i9 - i10 : i9 + (16 - i10);
        }

        /* JADX INFO: renamed from: b */
        public final ScreenshotRecorderConfig m17218b(Context context, SentryReplayOptions sessionReplay) {
            Rect rect;
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(sessionReplay, "sessionReplay");
            Object systemService = context.getSystemService("window");
            Intrinsics.m19857d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                rect = windowManager.getCurrentWindowMetrics().getBounds();
            } else {
                Point point = new Point();
                windowManager.getDefaultDisplay().getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            Intrinsics.m19858e(rect, "if (VERSION.SDK_INT >= V…enBounds.y)\n            }");
            Tuples tuplesM21624a = Tuples3.m21624a(Integer.valueOf(m17217a(MathJVM.m812d((rect.height() / context.getResources().getDisplayMetrics().density) * sessionReplay.m18341h().sizeScale))), Integer.valueOf(m17217a(MathJVM.m812d((rect.width() / context.getResources().getDisplayMetrics().density) * sessionReplay.m18341h().sizeScale))));
            int iIntValue = ((Number) tuplesM21624a.m21608a()).intValue();
            int iIntValue2 = ((Number) tuplesM21624a.m21609b()).intValue();
            return new ScreenshotRecorderConfig(iIntValue2, iIntValue, iIntValue2 / rect.width(), iIntValue / rect.height(), sessionReplay.m18337d(), sessionReplay.m18341h().bitRate);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ScreenshotRecorderConfig(int i9, int i10, float f9, float f10, int i11, int i12) {
        this.recordingWidth = i9;
        this.recordingHeight = i10;
        this.scaleFactorX = f9;
        this.scaleFactorY = f10;
        this.frameRate = i11;
        this.bitRate = i12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBitRate() {
        return this.bitRate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFrameRate() {
        return this.frameRate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getRecordingHeight() {
        return this.recordingHeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getRecordingWidth() {
        return this.recordingWidth;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getScaleFactorX() {
        return this.scaleFactorX;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenshotRecorderConfig)) {
            return false;
        }
        ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) other;
        return this.recordingWidth == screenshotRecorderConfig.recordingWidth && this.recordingHeight == screenshotRecorderConfig.recordingHeight && Float.compare(this.scaleFactorX, screenshotRecorderConfig.scaleFactorX) == 0 && Float.compare(this.scaleFactorY, screenshotRecorderConfig.scaleFactorY) == 0 && this.frameRate == screenshotRecorderConfig.frameRate && this.bitRate == screenshotRecorderConfig.bitRate;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getScaleFactorY() {
        return this.scaleFactorY;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.recordingWidth) * 31) + Integer.hashCode(this.recordingHeight)) * 31) + Float.hashCode(this.scaleFactorX)) * 31) + Float.hashCode(this.scaleFactorY)) * 31) + Integer.hashCode(this.frameRate)) * 31) + Integer.hashCode(this.bitRate);
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.recordingWidth + ", recordingHeight=" + this.recordingHeight + ", scaleFactorX=" + this.scaleFactorX + ", scaleFactorY=" + this.scaleFactorY + ", frameRate=" + this.frameRate + ", bitRate=" + this.bitRate + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
