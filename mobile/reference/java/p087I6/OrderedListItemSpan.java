package p087I6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;
import p127M6.LeadingMarginUtils;

/* JADX INFO: renamed from: I6.h, reason: use source file name */
/* JADX INFO: compiled from: OrderedListItemSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class OrderedListItemSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5439e;

    /* JADX INFO: renamed from: i */
    public final String f5440i;

    /* JADX INFO: renamed from: j */
    public final Paint f5441j = ObjectsPool.m6369a();

    /* JADX INFO: renamed from: k */
    public int f5442k;

    public OrderedListItemSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str) {
        this.f5439e = markwonTheme;
        this.f5440i = str;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        if (z9 && LeadingMarginUtils.m7893b(i15, charSequence, this)) {
            this.f5441j.set(paint);
            this.f5439e.m3851g(this.f5441j);
            int iMeasureText = (int) (this.f5441j.measureText(this.f5440i) + 0.5f);
            int iM3853j = this.f5439e.m3853j();
            if (iMeasureText > iM3853j) {
                this.f5442k = iMeasureText;
                iM3853j = iMeasureText;
            } else {
                this.f5442k = 0;
            }
            canvas.drawText(this.f5440i, i11 > 0 ? (i10 + (iM3853j * i11)) - iMeasureText : i10 + (i11 * iM3853j) + (iM3853j - iMeasureText), i13, this.f5441j);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return Math.max(this.f5442k, this.f5439e.m3853j());
    }
}
