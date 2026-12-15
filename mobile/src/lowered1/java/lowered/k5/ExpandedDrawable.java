package lowered.k5;

/** ExpandedDrawable.kt (k5.f) */
public final class ExpandedDrawable {
    /** Landroid/graphics/Rect; */
    public Object targetBounds;
    /** Landroid/graphics/Path; */
    public Object clipPath;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object drawable) throws Throwable {
        Object o0 = null;
        o0 = "drawable";
        api.kotlin.jvm.internal.Intrinsics.g(drawable, o0);
        ((api.android.graphics.drawable.DrawableWrapper) self).$init(drawable);
        return;
    }

    /** a(IIII)V */
    public static void a(Object self, int left, int top, int right, int bottom) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k5.ExpandedDrawable) self).targetBounds;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.graphics.Rect) o0).left;
                    if (i1 != left) { block = 6; continue; }
                case 2:
                    i1 = ((api.android.graphics.Rect) o0).top;
                    if (i1 != top) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) o0).right;
                    if (i1 != right) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    if (i0 != bottom) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init(left, top, right, bottom);
                    ((api.k5.ExpandedDrawable) self).targetBounds = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    i2 = Float.floatToRawIntBits((float) left);
                    i3 = Float.floatToRawIntBits((float) top);
                    i4 = Float.floatToRawIntBits((float) right);
                    i5 = Float.floatToRawIntBits((float) bottom);
                    o6 = api.android.graphics.Path$Direction.CW;
                    o1 = o0;
                    ((api.android.graphics.Path) o1).addOval(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    ((api.k5.ExpandedDrawable) self).clipPath = o0;
                    oA1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    top = ((api.android.graphics.Rect) oA1).isEmpty();
                    if (top != 0) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    ((api.k5.ExpandedDrawable) self).onBoundsChange(oA1);
                case 8:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object canvas) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = ((api.k5.ExpandedDrawable) self).clipPath;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.DrawableWrapper) self).$parent$draw(canvas);
                    return;
                case 2:
                    i1 = ((api.android.graphics.Canvas) canvas).save();
                    ((api.android.graphics.Canvas) canvas).clipPath(o0);
                case 3:
                    try {
                        ((api.android.graphics.drawable.DrawableWrapper) self).$parent$draw(canvas);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.graphics.Canvas) canvas).restoreToCount(i1);
                    return;
                case 5:
                    o0 = caughtError;
                    ((api.android.graphics.Canvas) canvas).restoreToCount(i1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object bounds) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bounds";
                    api.kotlin.jvm.internal.Intrinsics.g(bounds, o0);
                    o0 = ((api.k5.ExpandedDrawable) self).targetBounds;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    bounds = o0;
                case 3:
                    ((api.android.graphics.drawable.DrawableWrapper) self).$parent$onBoundsChange(bounds);
                    return;
            }
        }
    }
}
