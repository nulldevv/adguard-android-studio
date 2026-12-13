package io.sentry.android.replay.util;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p510v7.MathJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.b, reason: use source file name */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Lio/sentry/android/replay/util/b;", "Lio/sentry/android/replay/util/o;", "Landroidx/compose/ui/text/TextLayoutResult;", "layout", "", "hasFillModifier", "<init>", "(Landroidx/compose/ui/text/TextLayoutResult;Z)V", "", "line", TypedValues.Cycle.S_WAVE_OFFSET, "", "b", "(II)F", "h", "(I)I", "g", "a", "c", DateTokenConverter.CONVERTER_KEY, "Landroidx/compose/ui/text/TextLayoutResult;", "getLayout$sentry_android_replay_release", "()Landroidx/compose/ui/text/TextLayoutResult;", "Z", "e", "()I", "lineCount", "f", "()Ljava/lang/Integer;", "dominantTextColor", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Nodes implements TextLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TextLayoutResult layout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean hasFillModifier;

    public Nodes(TextLayoutResult layout, boolean z9) {
        Intrinsics3.m34267g(layout, "layout");
        this.layout = layout;
        this.hasFillModifier = z9;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: a */
    public int mo31408a(int line) {
        return MathJVM.m39427d(this.layout.getLineTop(line));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: b */
    public float mo31409b(int line, int offset) {
        float horizontalPosition = this.layout.getHorizontalPosition(offset, true);
        return (this.hasFillModifier || mo31412e() != 1) ? horizontalPosition : horizontalPosition - this.layout.getLineLeft(line);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: c */
    public int mo31410c(int line) {
        return MathJVM.m39427d(this.layout.getLineBottom(line));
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
        return null;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: g */
    public int mo31414g(int line) {
        return this.layout.getLineEnd(line, true);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    /* JADX INFO: renamed from: h */
    public int mo31415h(int line) {
        return this.layout.isLineEllipsized(line) ? 1 : 0;
    }
}
