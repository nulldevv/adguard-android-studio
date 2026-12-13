package p087I6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;

/* JADX INFO: renamed from: I6.a, reason: use source file name */
/* JADX INFO: compiled from: BlockQuoteSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class BlockQuoteSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5419e;

    /* JADX INFO: renamed from: i */
    public final Rect f5420i = ObjectsPool.m6370b();

    /* JADX INFO: renamed from: j */
    public final Paint f5421j = ObjectsPool.m6369a();

    public BlockQuoteSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f5419e = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        int iM3854k = this.f5419e.m3854k();
        this.f5421j.set(paint);
        this.f5419e.m3845a(this.f5421j);
        int i17 = i11 * iM3854k;
        int i18 = i10 + i17;
        int i19 = i17 + i18;
        this.f5420i.set(Math.min(i18, i19), i12, Math.max(i18, i19), i14);
        canvas.drawRect(this.f5420i, this.f5421j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f5419e.m3853j();
    }
}
