package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;

/* JADX INFO: renamed from: Q5.a, reason: use source file name */
/* JADX INFO: compiled from: BlockQuoteSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class BlockQuoteSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4850e;

    /* JADX INFO: renamed from: i */
    public final Rect f4851i = ObjectsPool.m5521b();

    /* JADX INFO: renamed from: j */
    public final Paint f4852j = ObjectsPool.m5520a();

    public BlockQuoteSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f4850e = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        int iM4796k = this.f4850e.m4796k();
        this.f4852j.set(paint);
        this.f4850e.m4787a(this.f4852j);
        int i16 = i10 * iM4796k;
        int i17 = i9 + i16;
        int i18 = i16 + i17;
        this.f4851i.set(Math.min(i17, i18), i11, Math.max(i17, i18), i13);
        canvas.drawRect(this.f4851i, this.f4852j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return this.f4850e.m4795j();
    }
}
