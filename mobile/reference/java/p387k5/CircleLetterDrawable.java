package p387k5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: k5.e, reason: use source file name */
/* JADX INFO: compiled from: CircleLetterDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, m34209d2 = {"Lk5/e;", "Landroid/graphics/drawable/Drawable;", "", "letter", "", "circleColor", "textColor", "", "letterSize", "<init>", "(CIIF)V", "Landroid/graphics/Canvas;", "canvas", "Le7/E;", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "a", "C", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "textPaint", "c", "shapePaint", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CircleLetterDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final char letter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Paint textPaint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Paint shapePaint;

    public CircleLetterDrawable(char c10, @ColorInt int i10, @ColorInt int i11, float f10) {
        this.letter = c10;
        Paint paint = new Paint();
        paint.setTextSize(f10);
        paint.setColor(i11);
        paint.setAntiAlias(true);
        this.textPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(i10);
        paint2.setAntiAlias(true);
        this.shapePaint = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        int iHeight = getBounds().height();
        float fWidth = getBounds().width();
        float f10 = iHeight;
        RectF rectF = new RectF(0.0f, 0.0f, fWidth, f10);
        canvas.drawRoundRect(rectF, rectF.bottom, rectF.right, this.shapePaint);
        Rect rect = new Rect();
        this.textPaint.getTextBounds(String.valueOf(this.letter), 0, 1, rect);
        canvas.drawText(String.valueOf(this.letter), ((fWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((f10 / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, this.textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.textPaint.setAlpha(alpha);
        this.shapePaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.textPaint.setColorFilter(colorFilter);
        this.shapePaint.setColorFilter(colorFilter);
    }
}
