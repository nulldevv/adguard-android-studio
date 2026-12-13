package p387k5;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: k5.f, reason: use source file name */
/* JADX INFO: compiled from: ExpandedDrawable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"Lk5/f;", "Landroid/graphics/drawable/DrawableWrapper;", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", "left", "top", "right", "bottom", "Le7/E;", "a", "(IIII)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "e", "Landroid/graphics/Rect;", "targetBounds", "Landroid/graphics/Path;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/graphics/Path;", "clipPath", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExpandedDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Rect targetBounds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Path clipPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandedDrawable(Drawable drawable) {
        super(drawable);
        Intrinsics3.m34267g(drawable, "drawable");
    }

    /* JADX INFO: renamed from: a */
    public final void m33760a(int left, int top, int right, int bottom) {
        Rect rect = this.targetBounds;
        if (rect != null && rect.left == left && rect.top == top && rect.right == right && rect.bottom == bottom) {
            return;
        }
        this.targetBounds = new Rect(left, top, right, bottom);
        Path path = new Path();
        path.addOval(left, top, right, bottom, Path.Direction.CW);
        this.clipPath = path;
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        Intrinsics3.m34264d(bounds);
        onBoundsChange(bounds);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        Path path = this.clipPath;
        if (path == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            super.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics3.m34267g(bounds, "bounds");
        Rect rect = this.targetBounds;
        if (rect != null) {
            bounds = rect;
        }
        super.onBoundsChange(bounds);
    }
}
