package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;
import p186U5.LeadingMarginUtils;

/* JADX INFO: renamed from: Q5.b, reason: use source file name */
/* JADX INFO: compiled from: BulletListItemSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class BulletListItemSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: m */
    public static final boolean f4853m = false;

    /* JADX INFO: renamed from: e */
    public MarkwonTheme f4854e;

    /* JADX INFO: renamed from: i */
    public final Paint f4855i = ObjectsPool.m5520a();

    /* JADX INFO: renamed from: j */
    public final RectF f4856j = ObjectsPool.m5522c();

    /* JADX INFO: renamed from: k */
    public final Rect f4857k = ObjectsPool.m5521b();

    /* JADX INFO: renamed from: l */
    public final int f4858l;

    public BulletListItemSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 0) int i9) {
        this.f4854e = markwonTheme;
        this.f4858l = i9;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        int iMin;
        int iMax;
        if (z9 && LeadingMarginUtils.m6592b(i14, charSequence, this)) {
            this.f4855i.set(paint);
            this.f4854e.m4793g(this.f4855i);
            int iSave = canvas.save();
            try {
                int iM4795j = this.f4854e.m4795j();
                int iM4797l = this.f4854e.m4797l((int) ((this.f4855i.descent() - this.f4855i.ascent()) + 0.5f));
                int i16 = (iM4795j - iM4797l) / 2;
                if (f4853m) {
                    int width = i10 < 0 ? i9 - (layout.getWidth() - (iM4795j * this.f4858l)) : (iM4795j * this.f4858l) - i9;
                    int i17 = i9 + (i16 * i10);
                    int i18 = (i10 * iM4797l) + i17;
                    int i19 = i10 * width;
                    iMin = Math.min(i17, i18) + i19;
                    iMax = Math.max(i17, i18) + i19;
                } else {
                    if (i10 <= 0) {
                        i9 -= iM4795j;
                    }
                    iMin = i9 + i16;
                    iMax = iMin + iM4797l;
                }
                int iDescent = (i12 + ((int) (((this.f4855i.descent() + this.f4855i.ascent()) / 2.0f) + 0.5f))) - (iM4797l / 2);
                int i20 = iM4797l + iDescent;
                int i21 = this.f4858l;
                if (i21 == 0 || i21 == 1) {
                    this.f4856j.set(iMin, iDescent, iMax, i20);
                    this.f4855i.setStyle(this.f4858l == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.f4856j, this.f4855i);
                } else {
                    this.f4857k.set(iMin, iDescent, iMax, i20);
                    this.f4855i.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.f4857k, this.f4855i);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f4854e.m4795j();
    }
}
