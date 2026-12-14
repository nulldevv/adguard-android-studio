package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.LinearDrawingDelegate */
public final class LinearDrawingDelegate {
    public float displayedCornerRadius;
    /** Landroid/graphics/Path; */
    public Object displayedTrackPath;
    public float displayedTrackThickness;
    public float trackLength;

    /** <init>(Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.progressindicator.DrawingDelegate) self).$init(arg1);
        iA1 = 0x43960000;
        ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).trackLength = Float.intBitsToFloat(iA1);
        return;
    }

    /** adjustCanvas(Landroid/graphics/Canvas;Landroid/graphics/Rect;F)V */
    public static void adjustCanvas(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Rect) arg2).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).trackLength = Float.intBitsToFloat(i0);
                    o0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg2).left;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) arg2).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = ((api.android.graphics.Rect) arg2).top;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = ((api.android.graphics.Rect) arg2).height();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    iA2 = ((api.android.graphics.Rect) arg2).height();
                    o4 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i4 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o4).trackThickness;
                    iA2 = iA2 - i4;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i3));
                    i4 = 0;
                    o4 = null;
                    iA2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(iA2)));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) arg2).drawHorizontallyInverse;
                    i1 = -1082130432;
                    i2 = 0x3f800000;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 2:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg2).isShowing();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).showAnimationBehavior;
                    i5 = 1;
                    if (iA2 == i5) { block = 6; continue; }
                case 4:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg2).isHiding();
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).hideAnimationBehavior;
                    i5 = 2;
                    if (iA2 != i5) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                case 7:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg2).isShowing();
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA2 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg2).isHiding();
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).trackThickness;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i2));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i1));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(iA2));
                case 10:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).trackLength);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Canvas) arg1).clipRect(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).trackThickness;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackThickness = Float.intBitsToFloat(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).trackCornerRadius;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedCornerRadius = Float.intBitsToFloat(iA1);
                    return;
            }
        }
    }

    /** fillIndicator(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V */
    public static void fillIndicator(Object self, Object arg1, Object arg2, float arg3, float arg4, int arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).trackLength);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedCornerRadius);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i3));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits4));
                    oA4 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) arg2).setStyle(oA4);
                    bits4 = 1;
                    ((api.android.graphics.Paint) arg2).setAntiAlias(bits4);
                    ((api.android.graphics.Paint) arg2).setColor(arg5);
                    ((api.android.graphics.Canvas) arg1).save();
                    oA4 = ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackPath;
                    ((api.android.graphics.Canvas) arg1).clipPath(oA4);
                    oA4 = api.android.graphics.RectF.$allocate();
                    arg5 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackThickness);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    arg5 = Float.floatToRawIntBits(Float.intBitsToFloat(arg5) / Float.intBitsToFloat(i2));
                    ((api.android.graphics.RectF) oA4).$init(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(arg5));
                    bits3 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedCornerRadius);
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(oA4, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits3), arg2);
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** fillTrack(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V */
    public static void fillTrack(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackColor;
        o1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
        i1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o1).getAlpha();
        i0 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i0, i1);
        o1 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) arg2).setStyle(o1);
        i1 = 1;
        ((api.android.graphics.Paint) arg2).setAntiAlias(i1);
        ((api.android.graphics.Paint) arg2).setColor(i0);
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackPath = o0;
        o1 = api.android.graphics.RectF.$allocate();
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).trackLength);
        i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
        i4 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
        i5 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackThickness);
        i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i4));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
        ((api.android.graphics.RectF) o1).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6), Float.intBitsToFloat(i2), Float.intBitsToFloat(i5));
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedCornerRadius);
        o3 = api.android.graphics.Path$Direction.CCW;
        ((api.android.graphics.Path) o0).addRoundRect(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
        o0 = ((api.com.google.android.material.progressindicator.LinearDrawingDelegate) self).displayedTrackPath;
        ((api.android.graphics.Canvas) arg1).drawPath(o0, arg2);
        return;
    }

    /** getPreferredHeight()I */
    public static int getPreferredHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackThickness;
        return i0;
    }

    /** getPreferredWidth()I */
    public static int getPreferredWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        return i0;
    }
}
