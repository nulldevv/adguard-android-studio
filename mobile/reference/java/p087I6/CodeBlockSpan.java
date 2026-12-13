package p087I6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;

/* JADX INFO: renamed from: I6.c, reason: use source file name */
/* JADX INFO: compiled from: CodeBlockSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class CodeBlockSpan extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5428e;

    /* JADX INFO: renamed from: i */
    public final Rect f5429i = ObjectsPool.m6370b();

    /* JADX INFO: renamed from: j */
    public final Paint f5430j = ObjectsPool.m6369a();

    public CodeBlockSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f5428e = markwonTheme;
    }

    /* JADX INFO: renamed from: a */
    public final void m6366a(TextPaint textPaint) {
        this.f5428e.m3846b(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        int width;
        this.f5430j.setStyle(Paint.Style.FILL);
        this.f5430j.setColor(this.f5428e.m3857n(paint));
        if (i11 > 0) {
            width = canvas.getWidth();
        } else {
            i10 -= canvas.getWidth();
            width = i10;
        }
        this.f5429i.set(i10, i12, width, i14);
        canvas.drawRect(this.f5429i, this.f5430j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f5428e.m3858o();
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m6366a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m6366a(textPaint);
    }
}
