package p087I6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p067G6.MarkwonTheme;

/* JADX INFO: renamed from: I6.j, reason: use source file name */
/* JADX INFO: compiled from: ThematicBreakSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class ThematicBreakSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f5443e;

    /* JADX INFO: renamed from: i */
    public final Rect f5444i = ObjectsPool.m6370b();

    /* JADX INFO: renamed from: j */
    public final Paint f5445j = ObjectsPool.m6369a();

    public ThematicBreakSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f5443e = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z9, Layout layout) {
        int width;
        int i17 = i12 + ((i14 - i12) / 2);
        this.f5445j.set(paint);
        this.f5443e.m3852h(this.f5445j);
        int strokeWidth = (int) ((((int) (this.f5445j.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i11 > 0) {
            width = canvas.getWidth();
        } else {
            width = i10;
            i10 -= canvas.getWidth();
        }
        this.f5444i.set(i10, i17 - strokeWidth, width, i17 + strokeWidth);
        canvas.drawRect(this.f5444i, this.f5445j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return 0;
    }
}
