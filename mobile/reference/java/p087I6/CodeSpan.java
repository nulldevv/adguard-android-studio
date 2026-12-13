package p087I6;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;

/* JADX INFO: renamed from: I6.d, reason: use source file name */
/* JADX INFO: compiled from: CodeSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class CodeSpan extends MetricAffectingSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5431e;

    public CodeSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f5431e = markwonTheme;
    }

    /* JADX INFO: renamed from: a */
    public final void m6367a(TextPaint textPaint) {
        this.f5431e.m3847c(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m6367a(textPaint);
        textPaint.bgColor = this.f5431e.m3856m(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m6367a(textPaint);
    }
}
