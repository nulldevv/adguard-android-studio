package p150Q5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import p132O5.MarkwonTheme;

/* JADX INFO: renamed from: Q5.j, reason: use source file name */
/* JADX INFO: compiled from: ThematicBreakSpan.java */
/* JADX INFO: loaded from: classes2.dex */
public class ThematicBreakSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: e */
    public final MarkwonTheme f4874e;

    /* JADX INFO: renamed from: i */
    public final Rect f4875i = ObjectsPool.m5521b();

    /* JADX INFO: renamed from: j */
    public final Paint f4876j = ObjectsPool.m5520a();

    public ThematicBreakSpan(@NonNull MarkwonTheme markwonTheme) {
        this.f4874e = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z9, Layout layout) {
        int width;
        int i16 = i11 + ((i13 - i11) / 2);
        this.f4876j.set(paint);
        this.f4874e.m4794h(this.f4876j);
        int strokeWidth = (int) ((((int) (this.f4876j.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i10 > 0) {
            width = canvas.getWidth();
        } else {
            width = i9;
            i9 -= canvas.getWidth();
        }
        this.f4875i.set(i9, i16 - strokeWidth, width, i16 + strokeWidth);
        canvas.drawRect(this.f4875i, this.f4876j);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z9) {
        return 0;
    }
}
