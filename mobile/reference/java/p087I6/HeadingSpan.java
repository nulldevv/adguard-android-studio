package p087I6;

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
import p067G6.MarkwonTheme;
import p127M6.LeadingMarginUtils;

/* JADX INFO: renamed from: I6.f, reason: use source file name */
/* JADX INFO: compiled from: HeadingSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class HeadingSpan extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5432e;

    /* JADX INFO: renamed from: i */
    public final Rect f5433i = ObjectsPool.m6370b();

    /* JADX INFO: renamed from: j */
    public final Paint f5434j = ObjectsPool.m6369a();

    /* JADX INFO: renamed from: k */
    public final int f5435k;

    public HeadingSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = KotlinModule.serialVersionUID, m14825to = 6) int i10) {
        this.f5432e = markwonTheme;
        this.f5435k = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m6368a(TextPaint textPaint) {
        this.f5432e.m3849e(textPaint, this.f5435k);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        int width;
        int i17 = this.f5435k;
        if ((i17 == 1 || i17 == 2) && LeadingMarginUtils.m7892a(i16, charSequence, this)) {
            this.f5434j.set(paint);
            this.f5432e.m3848d(this.f5434j);
            float strokeWidth = this.f5434j.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i18 = (int) ((i14 - strokeWidth) + 0.5f);
                if (i11 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i10;
                    i10 -= canvas.getWidth();
                }
                this.f5433i.set(i10, i18, width, i14);
                canvas.drawRect(this.f5433i, this.f5434j);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m6368a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m6368a(textPaint);
    }
}
