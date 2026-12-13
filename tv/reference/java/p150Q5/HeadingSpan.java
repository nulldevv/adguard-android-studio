package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import p132O5.MarkwonTheme;
import p186U5.LeadingMarginUtils;

/* JADX INFO: renamed from: Q5.f, reason: use source file name */
/* JADX INFO: compiled from: HeadingSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class HeadingSpan extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4863e;

    /* JADX INFO: renamed from: i */
    public final Rect f4864i = ObjectsPool.m5521b();

    /* JADX INFO: renamed from: j */
    public final Paint f4865j = ObjectsPool.m5520a();

    /* JADX INFO: renamed from: k */
    public final int f4866k;

    public HeadingSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = KotlinModule.serialVersionUID, m9175to = 6) int i9) {
        this.f4863e = markwonTheme;
        this.f4866k = i9;
    }

    /* JADX INFO: renamed from: a */
    public final void m5519a(TextPaint textPaint) {
        this.f4863e.m4791e(textPaint, this.f4866k);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        int width;
        int i16 = this.f4866k;
        if ((i16 == 1 || i16 == 2) && LeadingMarginUtils.m6591a(i15, charSequence, this)) {
            this.f4865j.set(paint);
            this.f4863e.m4790d(this.f4865j);
            float strokeWidth = this.f4865j.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i17 = (int) ((i13 - strokeWidth) + 0.5f);
                if (i10 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i9;
                    i9 -= canvas.getWidth();
                }
                this.f4864i.set(i9, i17, width, i13);
                canvas.drawRect(this.f4864i, this.f4865j);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m5519a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m5519a(textPaint);
    }
}
