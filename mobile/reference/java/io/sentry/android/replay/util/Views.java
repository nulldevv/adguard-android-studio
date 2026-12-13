package io.sentry.android.replay.util;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.a, reason: use source file name */
/* JADX INFO: compiled from: Views.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lio/sentry/android/replay/util/a;", "Lio/sentry/android/replay/util/o;", "Landroid/text/Layout;", "layout", "<init>", "(Landroid/text/Layout;)V", "", "line", TypedValues.Cycle.S_WAVE_OFFSET, "", "b", "(II)F", "h", "(I)I", "g", "a", "c", DateTokenConverter.CONVERTER_KEY, "Landroid/text/Layout;", "e", "()I", "lineCount", "f", "()Ljava/lang/Integer;", "dominantTextColor", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Views implements TextLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Layout layout;

    public Views(Layout layout) {
        Intrinsics3.m34267g(layout, "layout");
        this.layout = layout;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: a */
    public int mo31408a(int line) {
        return this.layout.getLineTop(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: b */
    public float mo31409b(int line, int offset) {
        return this.layout.getPrimaryHorizontal(offset);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: c */
    public int mo31410c(int line) {
        return this.layout.getLineBottom(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: d */
    public int mo31411d(int line) {
        return this.layout.getLineStart(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: e */
    public int mo31412e() {
        return this.layout.getLineCount();
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: f */
    public Integer mo31413f() {
        int i10;
        if (!(this.layout.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = this.layout.getText();
        Intrinsics3.m34265e(text, "null cannot be cast to non-null type android.text.Spanned");
        ForegroundColorSpan[] spans = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, this.layout.getText().length(), ForegroundColorSpan.class);
        Intrinsics3.m34266f(spans, "spans");
        int i11 = Integer.MIN_VALUE;
        Integer numValueOf = null;
        for (ForegroundColorSpan foregroundColorSpan : spans) {
            CharSequence text2 = this.layout.getText();
            Intrinsics3.m34265e(text2, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
            CharSequence text3 = this.layout.getText();
            Intrinsics3.m34265e(text3, "null cannot be cast to non-null type android.text.Spanned");
            int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
            if (spanStart != -1 && spanEnd != -1 && (i10 = spanEnd - spanStart) > i11) {
                numValueOf = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                i11 = i10;
            }
        }
        if (numValueOf != null) {
            return Integer.valueOf(Views2.m31450e(numValueOf.intValue()));
        }
        return null;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: g */
    public int mo31414g(int line) {
        return this.layout.getLineVisibleEnd(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: h */
    public int mo31415h(int line) {
        return this.layout.getEllipsisCount(line);
    }
}
