package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;

/* JADX INFO: renamed from: Q5.c, reason: use source file name */
/* JADX INFO: compiled from: CodeBlockSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class CodeBlockSpan extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4859e;

    /* JADX INFO: renamed from: i */
    public final Rect f4860i = ObjectsPool.m5521b();

    /* JADX INFO: renamed from: j */
    public final Paint f4861j = ObjectsPool.m5520a();

    public CodeBlockSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f4859e = markwonTheme;
    }

    /* JADX INFO: renamed from: a */
    public final void m5517a(TextPaint textPaint) {
        this.f4859e.m4788b(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        int width;
        this.f4861j.setStyle(Paint.Style.FILL);
        this.f4861j.setColor(this.f4859e.m4799n(paint));
        if (i10 > 0) {
            width = canvas.getWidth();
        } else {
            i9 -= canvas.getWidth();
            width = i9;
        }
        this.f4860i.set(i9, i11, width, i13);
        canvas.drawRect(this.f4860i, this.f4861j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f4859e.m4800o();
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m5517a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m5517a(textPaint);
    }
}
