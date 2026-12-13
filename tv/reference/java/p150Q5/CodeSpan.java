package p150Q5;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;

/* JADX INFO: renamed from: Q5.d, reason: use source file name */
/* JADX INFO: compiled from: CodeSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class CodeSpan extends MetricAffectingSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4862e;

    public CodeSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f4862e = markwonTheme;
    }

    /* JADX INFO: renamed from: a */
    public final void m5518a(TextPaint textPaint) {
        this.f4862e.m4789c(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m5518a(textPaint);
        textPaint.bgColor = this.f4862e.m4798m(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m5518a(textPaint);
    }
}
