package p087I6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;
import p127M6.LeadingMarginUtils;

/* JADX INFO: renamed from: I6.b, reason: use source file name */
/* JADX INFO: compiled from: BulletListItemSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class BulletListItemSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: m */
    public static final boolean f5422m = false;

    /* JADX INFO: renamed from: e */
    public MarkwonTheme f5423e;

    /* JADX INFO: renamed from: i */
    public final Paint f5424i = ObjectsPool.m6369a();

    /* JADX INFO: renamed from: j */
    public final RectF f5425j = ObjectsPool.m6371c();

    /* JADX INFO: renamed from: k */
    public final Rect f5426k = ObjectsPool.m6370b();

    /* JADX INFO: renamed from: l */
    public final int f5427l;

    public BulletListItemSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 0) int i10) {
        this.f5423e = markwonTheme;
        this.f5427l = i10;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        int iMin;
        int iMax;
        if (z9 && LeadingMarginUtils.m7893b(i15, charSequence, this)) {
            this.f5424i.set(paint);
            this.f5423e.m3851g(this.f5424i);
            int iSave = canvas.save();
            try {
                int iM3853j = this.f5423e.m3853j();
                int iM3855l = this.f5423e.m3855l((int) ((this.f5424i.descent() - this.f5424i.ascent()) + 0.5f));
                int i17 = (iM3853j - iM3855l) / 2;
                if (f5422m) {
                    int width = i11 < 0 ? i10 - (layout.getWidth() - (iM3853j * this.f5427l)) : (iM3853j * this.f5427l) - i10;
                    int i18 = i10 + (i17 * i11);
                    int i19 = (i11 * iM3855l) + i18;
                    int i20 = i11 * width;
                    iMin = Math.min(i18, i19) + i20;
                    iMax = Math.max(i18, i19) + i20;
                } else {
                    if (i11 <= 0) {
                        i10 -= iM3853j;
                    }
                    iMin = i10 + i17;
                    iMax = iMin + iM3855l;
                }
                int iDescent = (i13 + ((int) (((this.f5424i.descent() + this.f5424i.ascent()) / 2.0f) + 0.5f))) - (iM3855l / 2);
                int i21 = iM3855l + iDescent;
                int i22 = this.f5427l;
                if (i22 == 0 || i22 == 1) {
                    this.f5425j.set(iMin, iDescent, iMax, i21);
                    this.f5424i.setStyle(this.f5427l == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.f5425j, this.f5424i);
                } else {
                    this.f5426k.set(iMin, iDescent, iMax, i21);
                    this.f5424i.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.f5426k, this.f5424i);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f5423e.m3853j();
    }
}
