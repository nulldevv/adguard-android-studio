package lowered.g4;

/** g4.b */
public final class b {
    /** Landroid/graphics/Rect; */
    public Object e;
    /** Landroid/graphics/Path; */
    public Object i;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "drawable";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.graphics.drawable.DrawableWrapper) self).$init(arg1);
        return;
    }

    /** a(IIII)V */
    public static void a(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g4.b) self).e;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.graphics.Rect) o0).left;
                    if (i1 != arg1) { block = 6; continue; }
                case 2:
                    i1 = ((api.android.graphics.Rect) o0).top;
                    if (i1 != arg2) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) o0).right;
                    if (i1 != arg3) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    if (i0 != arg4) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init(arg1, arg2, arg3, arg4);
                    ((api.g4.b) self).e = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    i2 = Float.floatToRawIntBits((float) arg1);
                    i3 = Float.floatToRawIntBits((float) arg2);
                    i4 = Float.floatToRawIntBits((float) arg3);
                    i5 = Float.floatToRawIntBits((float) arg4);
                    o6 = api.android.graphics.Path$Direction.CW;
                    o1 = o0;
                    ((api.android.graphics.Path) o1).addOval(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    ((api.g4.b) self).i = o0;
                    oA1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    arg2 = ((api.android.graphics.Rect) oA1).isEmpty();
                    if (arg2 != 0) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.p.c(oA1);
                    ((api.g4.b) self).onBoundsChange(oA1);
                case 8:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.g4.b) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.DrawableWrapper) self).$parent$draw(arg1);
                    return;
                case 2:
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipPath(o0);
                case 3:
                    try {
                        ((api.android.graphics.drawable.DrawableWrapper) self).$parent$draw(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                    return;
                case 5:
                    o0 = caughtError;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bounds";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.g4.b) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    ((api.android.graphics.drawable.DrawableWrapper) self).$parent$onBoundsChange(arg1);
                    return;
            }
        }
    }
}
