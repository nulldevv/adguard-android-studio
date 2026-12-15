package lowered.com.google.android.material.internal;

/** ClippableRoundedCornerLayout.java (com.google.android.material.internal.ClippableRoundedCornerLayout) */
public final class ClippableRoundedCornerLayout {
    /** Landroid/graphics/Path; */
    public Object path;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        return;
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$dispatchDraw(arg1);
                    return;
                case 2:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    ((api.android.graphics.Canvas) arg1).clipPath(o1);
                    ((api.android.view.View) self).$parent$dispatchDraw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    return;
            }
        }
    }

    /** resetClipBoundsAndCornerRadius()V */
    public static void resetClipBoundsAndCornerRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path = o0;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** updateClipBoundsAndCornerRadius(FFFFF)V */
    public static void updateClipBoundsAndCornerRadius(Object self, float arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
        ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).updateClipBoundsAndCornerRadius(o0, Float.intBitsToFloat(bits5));
        return;
    }

    /** updateClipBoundsAndCornerRadius(Landroid/graphics/Rect;F)V */
    public static void updateClipBoundsAndCornerRadius$2(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg1).left;
        i2 = Float.floatToRawIntBits((float) i0);
        i0 = ((api.android.graphics.Rect) arg1).top;
        i3 = Float.floatToRawIntBits((float) i0);
        i0 = ((api.android.graphics.Rect) arg1).right;
        i4 = Float.floatToRawIntBits((float) i0);
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        i5 = Float.floatToRawIntBits((float) iA1);
        o1 = self;
        i6 = bits2;
        ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) o1).updateClipBoundsAndCornerRadius(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        return;
    }

    /** updateClipBoundsAndCornerRadius(Landroid/graphics/RectF;F)V */
    public static void updateClipBoundsAndCornerRadius$3(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path = o0;
                case 2:
                    o0 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    ((api.android.graphics.Path) o0).reset();
                    o0 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    o1 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) o0).addRoundRect(arg1, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits2), o1);
                    arg1 = ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) self).path;
                    ((api.android.graphics.Path) arg1).close();
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }
}
