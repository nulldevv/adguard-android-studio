package lowered.com.google.android.material.transition.platform;

/** MaterialContainerTransform.java (com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) */
public final class MaterialContainerTransform$TransitionDrawable {
    public static final int COMPAT_SHADOW_COLOR = -7829368;
    public static final int SHADOW_COLOR = 754974720;
    public static final float SHADOW_DX_MULTIPLIER_ADJUSTMENT = 0x1.3333340000000p-2f;
    public static final float SHADOW_DY_MULTIPLIER_ADJUSTMENT = 0x1.8000000000000p+0f;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object compatShadowDrawable;
    /** Landroid/graphics/Paint; */
    public Object containerPaint;
    public float currentElevation;
    public float currentElevationDy;
    /** Landroid/graphics/RectF; */
    public Object currentEndBounds;
    /** Landroid/graphics/RectF; */
    public Object currentEndBoundsMasked;
    /** Landroid/graphics/RectF; */
    public Object currentMaskBounds;
    /** Landroid/graphics/RectF; */
    public Object currentStartBounds;
    /** Landroid/graphics/RectF; */
    public Object currentStartBoundsMasked;
    /** Landroid/graphics/Paint; */
    public Object debugPaint;
    /** Landroid/graphics/Path; */
    public Object debugPath;
    public float displayHeight;
    public float displayWidth;
    public boolean drawDebugEnabled;
    public boolean elevationShadowEnabled;
    /** Landroid/graphics/RectF; */
    public Object endBounds;
    /** Landroid/graphics/Paint; */
    public Object endContainerPaint;
    public float endElevation;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object endShapeAppearanceModel;
    /** Landroid/view/View; */
    public Object endView;
    public boolean entering;
    /** Lcom/google/android/material/transition/platform/FadeModeEvaluator; */
    public Object fadeModeEvaluator;
    /** Lcom/google/android/material/transition/platform/FadeModeResult; */
    public Object fadeModeResult;
    /** Lcom/google/android/material/transition/platform/FitModeEvaluator; */
    public Object fitModeEvaluator;
    /** Lcom/google/android/material/transition/platform/FitModeResult; */
    public Object fitModeResult;
    /** Lcom/google/android/material/transition/platform/MaskEvaluator; */
    public Object maskEvaluator;
    public float motionPathLength;
    /** Landroid/graphics/PathMeasure; */
    public Object motionPathMeasure;
    /** [F */
    public float[] motionPathPosition;
    public float progress;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public Object progressThresholds;
    /** Landroid/graphics/Paint; */
    public Object scrimPaint;
    /** Landroid/graphics/Paint; */
    public Object shadowPaint;
    /** Landroid/graphics/RectF; */
    public Object startBounds;
    /** Landroid/graphics/Paint; */
    public Object startContainerPaint;
    public float startElevation;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object startShapeAppearanceModel;
    /** Landroid/view/View; */
    public Object startView;

    /** <init>(Landroid/transition/PathMotion;Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearanceModel;FLandroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearanceModel;FIIIIZZLcom/google/android/material/transition/platform/FadeModeEvaluator;Lcom/google/android/material/transition/platform/FitModeEvaluator;Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, Object arg6, Object arg7, Object arg8, float arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, Object arg16, Object arg17, Object arg18, int arg19) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits9 = Float.floatToRawIntBits(arg9);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = self;
        o1 = arg3;
        ((api.android.graphics.drawable.Drawable) self).$init();
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).containerPaint = o2;
        o3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o3).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).startContainerPaint = o3;
        o4 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o4).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).endContainerPaint = o4;
        o5 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o5).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).shadowPaint = o5;
        o5 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o5).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).scrimPaint = o5;
        o6 = api.com.google.android.material.transition.platform.MaskEvaluator.$allocate();
        ((api.com.google.android.material.transition.platform.MaskEvaluator) o6).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).maskEvaluator = o6;
        i6 = 2;
        o7 = new float[i6];
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).motionPathPosition = o7;
        o8 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o8).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).compatShadowDrawable = o8;
        o9 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o9).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).debugPaint = o9;
        o10 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o10).$init();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).debugPath = o10;
        o10 = arg2;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).startView = o10;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).startBounds = o1;
        o11 = arg4;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).startShapeAppearanceModel = o11;
        i11 = bits5;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).startElevation = Float.intBitsToFloat(i11);
        o11 = arg6;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).endView = o11;
        o11 = arg7;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).endBounds = o11;
        o12 = arg8;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).endShapeAppearanceModel = o12;
        i12 = bits9;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).endElevation = Float.intBitsToFloat(i12);
        i12 = arg14;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).entering = i12;
        i12 = arg15;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).elevationShadowEnabled = i12;
        o12 = arg16;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).fadeModeEvaluator = o12;
        o12 = arg17;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).fitModeEvaluator = o12;
        o12 = arg18;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).progressThresholds = o12;
        i12 = arg19;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).drawDebugEnabled = i12;
        o10 = ((api.android.view.View) arg2).getContext();
        o12 = "window";
        o10 = ((api.android.content.Context) o10).getSystemService(o12);
        o10 = bridge.Runtime.cast(o10, api.android.view.WindowManager.class);
        o12 = api.android.util.DisplayMetrics.$allocate();
        ((api.android.util.DisplayMetrics) o12).$init();
        o10 = ((api.android.view.WindowManager) o10).getDefaultDisplay();
        ((api.android.view.Display) o10).getMetrics(o12);
        i10 = ((api.android.util.DisplayMetrics) o12).widthPixels;
        i10 = Float.floatToRawIntBits((float) i10);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).displayWidth = Float.intBitsToFloat(i10);
        i10 = ((api.android.util.DisplayMetrics) o12).heightPixels;
        i10 = Float.floatToRawIntBits((float) i10);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).displayHeight = Float.intBitsToFloat(i10);
        i10 = arg10;
        ((api.android.graphics.Paint) o2).setColor(i10);
        i2 = arg11;
        ((api.android.graphics.Paint) o3).setColor(i2);
        i2 = arg12;
        ((api.android.graphics.Paint) o4).setColor(i2);
        i2 = 0;
        o2 = null;
        o3 = api.android.content.res.ColorStateList.valueOf(i2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o8).setFillColor(o3);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o8).setShadowCompatibilityMode(i6);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o8).setShadowBitmapDrawingEnable(i2);
        i3 = -7829368;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o8).setShadowColor(i3);
        o3 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o3).$init(o1);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).currentStartBounds = o3;
        o4 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o4).$init(o3);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).currentStartBoundsMasked = o4;
        o4 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o4).$init(o3);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).currentEndBounds = o4;
        o3 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o3).$init(o4);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).currentEndBoundsMasked = o3;
        o3 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.getMotionPathPoint(arg3);
        o4 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.getMotionPathPoint(arg7);
        i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).x);
        i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).y);
        i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o4).x);
        i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o4).y);
        o10 = arg1;
        o3 = ((api.android.transition.PathMotion) arg1).getPath(Float.intBitsToFloat(i6), Float.intBitsToFloat(i3), Float.intBitsToFloat(i8), Float.intBitsToFloat(i4));
        o4 = api.android.graphics.PathMeasure.$allocate();
        ((api.android.graphics.PathMeasure) o4).$init(o3, i2);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).motionPathMeasure = o4;
        i3 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o4).getLength());
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o0).motionPathLength = Float.intBitsToFloat(i3);
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).centerX());
        ((float[]) o7)[i2] = Float.intBitsToFloat(i3);
        i2 = 1;
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
        ((float[]) o7)[i2] = Float.intBitsToFloat(i1);
        o1 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) o5).setStyle(o1);
        o1 = api.com.google.android.material.transition.platform.TransitionUtils.createColorShader(arg13);
        ((api.android.graphics.Paint) o5).setShader(o1);
        o1 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) o9).setStyle(o1);
        i1 = 0x41200000;
        ((api.android.graphics.Paint) o9).setStrokeWidth(Float.intBitsToFloat(i1));
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).updateProgress(Float.intBitsToFloat(i1));
        return;
    }

    /** <init>(Landroid/transition/PathMotion;Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearanceModel;FLandroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearanceModel;FIIIIZZLcom/google/android/material/transition/platform/FadeModeEvaluator;Lcom/google/android/material/transition/platform/FitModeEvaluator;Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup;ZLcom/google/android/material/transition/platform/MaterialContainerTransform$1;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, Object arg6, Object arg7, Object arg8, float arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, Object arg16, Object arg17, Object arg18, int arg19, Object arg20) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits9 = Float.floatToRawIntBits(arg9);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).$init(arg1, arg2, arg3, arg4, Float.intBitsToFloat(bits5), arg6, arg7, arg8, Float.intBitsToFloat(bits9), arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19);
        return;
    }

    /** access$200(Lcom/google/android/material/transition/platform/MaterialContainerTransform$TransitionDrawable;F)V */
    public static void access$200(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) arg1).setProgress(Float.intBitsToFloat(bits1));
        return;
    }

    /** access$800(Lcom/google/android/material/transition/platform/MaterialContainerTransform$TransitionDrawable;)Landroid/view/View; */
    public static Object access$800(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) arg1).startView;
        return arg1;
    }

    /** access$900(Lcom/google/android/material/transition/platform/MaterialContainerTransform$TransitionDrawable;)Landroid/view/View; */
    public static Object access$900(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) arg1).endView;
        return arg1;
    }

    /** calculateElevationDxMultiplier(Landroid/graphics/RectF;F)F */
    public static float calculateElevationDxMultiplier(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0, iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
        i0 = 0x40000000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(bits1));
        bits1 = 0x3f800000;
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) - Float.intBitsToFloat(bits1));
        bits1 = 0x3e99999a;
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(iA0);
    }

    /** calculateElevationDyMultiplier(Landroid/graphics/RectF;F)F */
    public static float calculateElevationDyMultiplier(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerY());
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(bits1));
        bits1 = 0x3fc00000;
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(iA0);
    }

    /** drawDebugCumulativePath(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Path;I)V */
    public static void drawDebugCumulativePath(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.getMotionPathPoint(arg2);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progress);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Path) arg3).reset();
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    ((api.android.graphics.Path) arg3).moveTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    ((api.android.graphics.Path) arg3).lineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    arg2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).debugPaint;
                    ((api.android.graphics.Paint) arg2).setColor(arg4);
                    arg2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(arg3, arg2);
                case 3:
                    return;
            }
        }
    }

    /** drawDebugRect(Landroid/graphics/Canvas;Landroid/graphics/RectF;I)V */
    public static void drawDebugRect(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).debugPaint;
        ((api.android.graphics.Paint) o0).setColor(arg3);
        oA3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).debugPaint;
        ((api.android.graphics.Canvas) arg1).drawRect(arg2, oA3);
        return;
    }

    /** drawElevationShadow(Landroid/graphics/Canvas;)V */
    public static void drawElevationShadow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Canvas) arg1).save();
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
                    o0 = ((api.com.google.android.material.transition.platform.MaskEvaluator) o0).getPath();
                    o1 = api.android.graphics.Region$Op.DIFFERENCE;
                    ((api.android.graphics.Canvas) arg1).clipPath(o0, o1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawElevationShadowWithPaintShadowLayer(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawElevationShadowWithMaterialShapeDrawable(arg1);
                case 3:
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** drawElevationShadowWithMaterialShapeDrawable(Landroid/graphics/Canvas;)V */
    public static void drawElevationShadowWithMaterialShapeDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).compatShadowDrawable;
        o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
        i2 = (int) Float.intBitsToFloat(i2);
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
        i3 = (int) Float.intBitsToFloat(i3);
        i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
        i4 = (int) Float.intBitsToFloat(i4);
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
        i1 = (int) Float.intBitsToFloat(i1);
        ((api.android.graphics.drawable.Drawable) o0).setBounds(i2, i3, i4, i1);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).compatShadowDrawable;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevation);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(i1));
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).compatShadowDrawable;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevationDy);
        i1 = (int) Float.intBitsToFloat(i1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShadowVerticalOffset(i1);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).compatShadowDrawable;
        o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
        o1 = ((api.com.google.android.material.transition.platform.MaskEvaluator) o1).getCurrentShapeAppearanceModel();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(o1);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).compatShadowDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
        return;
    }

    /** drawElevationShadowWithPaintShadowLayer(Landroid/graphics/Canvas;)V */
    public static void drawElevationShadowWithPaintShadowLayer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
                    o0 = ((api.com.google.android.material.transition.platform.MaskEvaluator) o0).getCurrentShapeAppearanceModel();
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
                    i1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).isRoundRect(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopLeftCornerSize();
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).shadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), o2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
                    o0 = ((api.com.google.android.material.transition.platform.MaskEvaluator) o0).getPath();
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).shadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o1);
                case 3:
                    return;
            }
        }
    }

    /** drawEndView(Landroid/graphics/Canvas;)V */
    public static void drawEndView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endContainerPaint;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maybeDrawContainerColor(arg1, o0);
        o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBounds;
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
        i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult;
        i5 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o0).endScale);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult;
        i6 = ((api.com.google.android.material.transition.platform.FadeModeResult) o0).endAlpha;
        o7 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable$2.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable$2) o7).$init(self);
        o1 = arg1;
        api.com.google.android.material.transition.platform.TransitionUtils.transform(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, o7);
        return;
    }

    /** drawStartView(Landroid/graphics/Canvas;)V */
    public static void drawStartView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startContainerPaint;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maybeDrawContainerColor(arg1, o0);
        o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
        i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult;
        i5 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o0).startScale);
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult;
        i6 = ((api.com.google.android.material.transition.platform.FadeModeResult) o0).startAlpha;
        o7 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable$1.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable$1) o7).$init(self);
        o1 = arg1;
        api.com.google.android.material.transition.platform.TransitionUtils.transform(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, o7);
        return;
    }

    /** getMotionPathPoint(Landroid/graphics/RectF;)Landroid/graphics/PointF; */
    public static Object getMotionPathPoint(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.android.graphics.PointF.$allocate();
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
        iA0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).top);
        ((api.android.graphics.PointF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA0));
        return o0;
    }

    /** maybeDrawContainerColor(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V */
    public static void maybeDrawContainerColor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Paint) arg2).getColor();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.Paint) arg2).getAlpha();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o0, arg2);
                case 3:
                    return;
            }
        }
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progress);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).updateProgress(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** updateProgress(F)V */
    public static void updateProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progress = Float.intBitsToFloat(bits1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).scrimPaint;
                    i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).entering;
                    i2 = 0x437f0000;
                    i8 = 0;
                    o8 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(i8), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1)));
                    block = 3; continue;
                case 2:
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(i2), Float.intBitsToFloat(i8), Float.intBitsToFloat(bits1)));
                case 3:
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.graphics.Paint) o0).setAlpha(i1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathMeasure;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathLength);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathPosition;
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i1), o2, o3);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathPosition;
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i4 = 1;
                    i5 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    i9 = 0x3f800000;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i9));
                    if (i6 > 0) { block = 7; continue; }
                case 4:
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i8));
                    if (i7 >= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i10 = i2;
                    i11 = i5;
                    block = 11; continue;
                case 7:
                    if (i6 <= 0) { block = 9; continue; }
                case 8:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i9));
                    i7 = 0x3c23d700;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    i7 = 0x3f7d70a4;
                    block = 10; continue;
                case 9:
                    i7 = 0x3c23d70a;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i7));
                    i10 = -1082130432;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i10));
                case 10:
                    o10 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathMeasure;
                    i11 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathLength);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i7));
                    ((api.android.graphics.PathMeasure) o10).getPosTan(Float.intBitsToFloat(i11), o0, o3);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).motionPathPosition;
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i6));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i0));
                    block = 6; continue;
                case 11:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$500(o0);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1000(o0));
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$500(o0);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1100(o0));
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeEvaluator;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startBounds;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startBounds;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endBounds;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endBounds;
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    i1 = bits1;
                    o0 = ((api.com.google.android.material.transition.platform.FitModeEvaluator) o0).evaluate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult = o0;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o0).currentStartWidth);
                    i3 = 0x40000000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i10));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o0).currentStartHeight);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i11));
                    ((api.android.graphics.RectF) o1).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i11), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBounds;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o1).currentEndWidth);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.FitModeResult) o1).currentEndHeight);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i11));
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i11), Float.intBitsToFloat(i10), Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
                    ((api.android.graphics.RectF) o0).set(o1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBounds;
                    ((api.android.graphics.RectF) o0).set(o1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$600(o0);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1000(o0));
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$600(o1);
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1100(o1));
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    o1 = api.androidx.core.util.Preconditions.checkNotNull(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeEvaluator;
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult;
                    i2 = ((api.com.google.android.material.transition.platform.FitModeEvaluator) o2).shouldMaskStartBounds(o3);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    block = 14; continue;
                case 13:
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                case 14:
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i0));
                case 17:
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeEvaluator;
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fitModeResult;
                    ((api.com.google.android.material.transition.platform.FitModeEvaluator) o1).applyMask(o3, Float.intBitsToFloat(i0), o2);
                    o0 = api.android.graphics.RectF.$allocate();
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).left);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).top);
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).top);
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).right);
                    o4 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).right);
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    o4 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).bottom);
                    o5 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o5).bottom);
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5)));
                    ((api.android.graphics.RectF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds = o0;
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startShapeAppearanceModel;
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endShapeAppearanceModel;
                    o4 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
                    o5 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    o6 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o7 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$700(o1);
                    i1 = bits1;
                    ((api.com.google.android.material.transition.platform.MaskEvaluator) o0).evaluate(Float.intBitsToFloat(i1), o2, o3, o4, o5, o6, o7);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startElevation);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endElevation);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevation = Float.intBitsToFloat(i0);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).displayWidth);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.calculateElevationDxMultiplier(o0, Float.intBitsToFloat(i1)));
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentMaskBounds;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).displayHeight);
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.calculateElevationDyMultiplier(o1, Float.intBitsToFloat(i2)));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevation);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevationDy = Float.intBitsToFloat(i1);
                    o3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).shadowPaint;
                    i4 = 0x2d000000;
                    ((api.android.graphics.Paint) o3).setShadowLayer(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), i4);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$400(o0);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1000(o0));
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).progressThresholds;
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$400(o1);
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.access$1100(o1));
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    o1 = api.androidx.core.util.Preconditions.checkNotNull(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeEvaluator;
                    i3 = 0x3eb33333;
                    o0 = ((api.com.google.android.material.transition.platform.FadeModeEvaluator) o2).evaluate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult = o0;
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startContainerPaint;
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).startContainerPaint;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult;
                    i1 = ((api.com.google.android.material.transition.platform.FadeModeResult) o1).startAlpha;
                    ((api.android.graphics.Paint) o0).setAlpha(i1);
                case 19:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endContainerPaint;
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).endContainerPaint;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult;
                    i1 = ((api.com.google.android.material.transition.platform.FadeModeResult) o1).endAlpha;
                    ((api.android.graphics.Paint) o0).setAlpha(i1);
                case 21:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).scrimPaint;
                    i0 = ((api.android.graphics.Paint) o0).getAlpha();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).scrimPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
                case 2:
                    i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    block = 5; continue;
                case 4:
                    i0 = -1;
                case 5:
                    i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).elevationShadowEnabled;
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentElevation);
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawElevationShadow(arg1);
                case 8:
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maskEvaluator;
                    ((api.com.google.android.material.transition.platform.MaskEvaluator) o1).clip(arg1);
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).containerPaint;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).maybeDrawContainerColor(arg1, o1);
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).fadeModeResult;
                    i1 = ((api.com.google.android.material.transition.platform.FadeModeResult) o1).endOnTop;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawStartView(arg1);
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawEndView(arg1);
                    block = 11; continue;
                case 10:
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawEndView(arg1);
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawStartView(arg1);
                case 11:
                    i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugEnabled;
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
                    o1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).debugPath;
                    i2 = -65281;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugCumulativePath(arg1, o0, o1, i2);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBoundsMasked;
                    i1 = -256;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugRect(arg1, o0, i1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentStartBounds;
                    i1 = -16711936;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugRect(arg1, o0, i1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBoundsMasked;
                    i1 = -16711681;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugRect(arg1, o0, i1);
                    o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).currentEndBounds;
                    i1 = -16776961;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) self).drawDebugRect(arg1, o0, i1);
                case 13:
                    return;
            }
        }
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Setting alpha on is not supported";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Setting a color filter is not supported";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }
}
