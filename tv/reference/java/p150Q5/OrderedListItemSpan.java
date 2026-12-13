package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;
import p186U5.LeadingMarginUtils;

/* JADX INFO: renamed from: Q5.h, reason: use source file name */
/* JADX INFO: compiled from: OrderedListItemSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class OrderedListItemSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4870e;

    /* JADX INFO: renamed from: i */
    public final String f4871i;

    /* JADX INFO: renamed from: j */
    public final Paint f4872j = ObjectsPool.m5520a();

    /* JADX INFO: renamed from: k */
    public int f4873k;

    public OrderedListItemSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str) {
        this.f4870e = markwonTheme;
        this.f4871i = str;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        if (z9 && LeadingMarginUtils.m6592b(i14, charSequence, this)) {
            this.f4872j.set(paint);
            this.f4870e.m4793g(this.f4872j);
            int iMeasureText = (int) (this.f4872j.measureText(this.f4871i) + 0.5f);
            int iM4795j = this.f4870e.m4795j();
            if (iMeasureText > iM4795j) {
                this.f4873k = iMeasureText;
                iM4795j = iMeasureText;
            } else {
                this.f4873k = 0;
            }
            canvas.drawText(this.f4871i, i10 > 0 ? (i9 + (iM4795j * i10)) - iMeasureText : i9 + (i10 * iM4795j) + (iM4795j - iMeasureText), i12, this.f4872j);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return Math.max(this.f4873k, this.f4870e.m4795j());
    }
}
