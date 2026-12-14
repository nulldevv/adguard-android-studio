package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.CircularDrawingDelegate */
public final class CircularDrawingDelegate {
    public float adjustedRadius;
    public int arcDirectionFactor;
    public float displayedCornerRadius;
    public float displayedTrackThickness;

    /** <init>(Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.progressindicator.DrawingDelegate) self).$init(arg1);
        iA1 = 1;
        ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).arcDirectionFactor = iA1;
        return;
    }

    /** drawRoundedEnd(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V */
    public static void drawRoundedEnd(Object self, Object arg1, Object arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object oA5 = null;
        int i0 = 0, i1 = 0;
        ((api.android.graphics.Canvas) arg1).save();
        ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(bits5));
        oA5 = api.android.graphics.RectF.$allocate();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius);
        i1 = 0x40000000;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits3));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits3));
        bits3 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits4));
        ((api.android.graphics.RectF) oA5).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits3));
        ((api.android.graphics.Canvas) arg1).drawRoundRect(oA5, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits4), arg2);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** getSize()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
        o1 = o0;
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i1 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o1).indicatorSize;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorInset;
        i0 = i0 * 2;
        i1 = i1 + i0;
        return i1;
    }

    /** adjustCanvas(Landroid/graphics/Canvas;Landroid/graphics/Rect;F)V */
    public static void adjustCanvas(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Rect) arg2).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).getPreferredWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = ((api.android.graphics.Rect) arg2).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).getPreferredHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    i3 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o3).indicatorSize;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    i2 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o2).indicatorInset;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i6 = ((api.android.graphics.Rect) arg2).left;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i6));
                    iA2 = ((api.android.graphics.Rect) arg2).top;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5));
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    iA2 = -1028390912;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    ((api.android.graphics.Canvas) arg1).clipRect(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) arg2).indicatorDirection;
                    i0 = 1;
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA2 = i0;
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).arcDirectionFactor = iA2;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).trackThickness;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).displayedTrackThickness = Float.intBitsToFloat(iA2);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg2).trackCornerRadius;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).displayedCornerRadius = Float.intBitsToFloat(iA2);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA2 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) arg2).indicatorSize;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).trackThickness;
                    iA2 = iA2 - iA1;
                    iA1 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i4));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius = Float.intBitsToFloat(iA1);
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).isShowing();
                    iA2 = 0x3f800000;
                    i1 = 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).showAnimationBehavior;
                    if (iA1 == i1) { block = 7; continue; }
                case 5:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).isHiding();
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).hideAnimationBehavior;
                    if (iA1 != i0) { block = 8; continue; }
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(bits3));
                    oA3 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    oA3 = bridge.Runtime.cast(oA3, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    bits3 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) oA3).trackThickness;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i4));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius = Float.intBitsToFloat(iA1);
                    block = 13; continue;
                case 8:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).isShowing();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).showAnimationBehavior;
                    if (iA1 == i0) { block = 12; continue; }
                case 10:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
                    iA1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) arg1).isHiding();
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    iA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) arg1).hideAnimationBehavior;
                    if (iA1 != i1) { block = 13; continue; }
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(bits3));
                    oA3 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
                    oA3 = bridge.Runtime.cast(oA3, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    bits3 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) oA3).trackThickness;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i4));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius = Float.intBitsToFloat(iA1);
                case 13:
                    return;
            }
        }
    }

    /** fillIndicator(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V */
    public static void fillIndicator(Object self, Object arg1, Object arg2, float arg3, float arg4, int arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg2;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) arg2).setStyle(o0);
                    o0 = api.android.graphics.Paint$Cap.BUTT;
                    ((api.android.graphics.Paint) arg2).setStrokeCap(o0);
                    i0 = 1;
                    ((api.android.graphics.Paint) arg2).setAntiAlias(i0);
                    i0 = arg5;
                    ((api.android.graphics.Paint) arg2).setColor(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedTrackThickness);
                    ((api.android.graphics.Paint) arg2).setStrokeWidth(Float.intBitsToFloat(i0));
                    i8 = 0x43b40000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i8));
                    i1 = ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).arcDirectionFactor;
                    i2 = Float.floatToRawIntBits((float) i1);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits3));
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits3));
                case 4:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i8));
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i10 = i0;
                    block = 6; continue;
                case 5:
                    i0 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits4));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits3));
                    block = 4; continue;
                case 6:
                    o1 = api.android.graphics.RectF.$allocate();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).adjustedRadius);
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) o1).$init(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    i2 = i9;
                    i3 = i10;
                    o5 = arg2;
                    ((api.android.graphics.Canvas) o0).drawArc(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, o5);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedCornerRadius);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 9; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i10)));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i8));
                    if (i0 >= 0) { block = 9; continue; }
                case 8:
                    o0 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) arg2).setStyle(o0);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedTrackThickness);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedCornerRadius);
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i5 = i9;
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o0).drawRoundedEnd(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedTrackThickness);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o6).displayedCornerRadius);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i10));
                    ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) o0).drawRoundedEnd(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                case 9:
                    return;
            }
        }
    }

    /** fillTrack(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V */
    public static void fillTrack(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) o0).trackColor;
        o1 = ((api.com.google.android.material.progressindicator.DrawingDelegate) self).drawable;
        i1 = ((api.com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange) o1).getAlpha();
        i0 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i0, i1);
        o1 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) arg2).setStyle(o1);
        o1 = api.android.graphics.Paint$Cap.BUTT;
        ((api.android.graphics.Paint) arg2).setStrokeCap(o1);
        i1 = 1;
        ((api.android.graphics.Paint) arg2).setAntiAlias(i1);
        ((api.android.graphics.Paint) arg2).setColor(i0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).displayedTrackThickness);
        ((api.android.graphics.Paint) arg2).setStrokeWidth(Float.intBitsToFloat(i0));
        o2 = api.android.graphics.RectF.$allocate();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).adjustedRadius);
        i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        ((api.android.graphics.RectF) o2).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        i4 = 0x43b40000;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o1 = arg1;
        o6 = arg2;
        ((api.android.graphics.Canvas) o1).drawArc(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i5, o6);
        return;
    }

    /** getPreferredHeight()I */
    public static int getPreferredHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).getSize();
        return i0;
    }

    /** getPreferredWidth()I */
    public static int getPreferredWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.progressindicator.CircularDrawingDelegate) self).getSize();
        return i0;
    }
}
