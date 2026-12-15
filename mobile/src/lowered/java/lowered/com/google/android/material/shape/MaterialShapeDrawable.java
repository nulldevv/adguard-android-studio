package lowered.com.google.android.material.shape;

/** MaterialShapeDrawable.java (com.google.android.material.shape.MaterialShapeDrawable) */
public final class MaterialShapeDrawable {
    public static final int SHADOW_COMPAT_MODE_ALWAYS = 2;
    public static final int SHADOW_COMPAT_MODE_DEFAULT = 0;
    public static final int SHADOW_COMPAT_MODE_NEVER = 1;
    public static final float SHADOW_OFFSET_MULTIPLIER = 0x1.0000000000000p-2f;
    public static final float SHADOW_RADIUS_MULTIPLIER = 0x1.8000000000000p-1f;
    public static final String TAG = "MaterialShapeDrawable";
    /** Landroid/graphics/Paint; */
    public static Object clearPaint;
    /** Ljava/util/BitSet; */
    public Object containsIncompatibleShadowOp;
    /** [Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation; */
    public Object[] cornerShadowOperation;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable$MaterialShapeDrawableState; */
    public Object drawableState;
    /** [Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation; */
    public Object[] edgeShadowOperation;
    /** Landroid/graphics/Paint; */
    public Object fillPaint;
    /** Landroid/graphics/RectF; */
    public Object insetRectF;
    /** Landroid/graphics/Matrix; */
    public Object matrix;
    /** Landroid/graphics/Path; */
    public Object path;
    /** Landroid/graphics/RectF; */
    public Object pathBounds;
    public boolean pathDirty;
    /** Landroid/graphics/Path; */
    public Object pathInsetByStroke;
    /** Lcom/google/android/material/shape/ShapeAppearancePathProvider; */
    public Object pathProvider;
    /** Lcom/google/android/material/shape/ShapeAppearancePathProvider$PathListener; */
    public Object pathShadowListener;
    /** Landroid/graphics/RectF; */
    public Object rectF;
    public int resolvedTintColor;
    /** Landroid/graphics/Region; */
    public Object scratchRegion;
    public boolean shadowBitmapDrawingEnable;
    /** Lcom/google/android/material/shadow/ShadowRenderer; */
    public Object shadowRenderer;
    /** Landroid/graphics/Paint; */
    public Object strokePaint;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object strokeShapeAppearance;
    /** Landroid/graphics/PorterDuffColorFilter; */
    public Object strokeTintFilter;
    /** Landroid/graphics/PorterDuffColorFilter; */
    public Object tintFilter;
    /** Landroid/graphics/Region; */
    public Object transparentRegion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.android.graphics.Paint.$allocate();
        i1 = 1;
        ((api.android.graphics.Paint) o0).$init(i1);
        api.com.google.android.material.shape.MaterialShapeDrawable.clearPaint = o0;
        i1 = -1;
        ((api.android.graphics.Paint) o0).setColor(i1);
        o1 = api.android.graphics.PorterDuffXfermode.$allocate();
        o2 = api.android.graphics.PorterDuff$Mode.DST_OUT;
        ((api.android.graphics.PorterDuffXfermode) o1).$init(o2);
        ((api.android.graphics.Paint) o0).setXfermode(o1);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.shape.ShapeAppearanceModel.$allocate();
        ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).$init();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init(o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, arg4);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/google/android/material/shape/MaterialShapeDrawable$MaterialShapeDrawableState;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.drawable.Drawable) self).$init();
                    i0 = 4;
                    o1 = new api.com.google.android.material.shape.ShapePath$ShadowCompatOperation[i0];
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).cornerShadowOperation = o1;
                    o0 = new api.com.google.android.material.shape.ShapePath$ShadowCompatOperation[i0];
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).edgeShadowOperation = o0;
                    o0 = api.java.util.BitSet.$allocate();
                    i1 = 8;
                    ((api.java.util.BitSet) o0).$init(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).containsIncompatibleShadowOp = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).matrix = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathInsetByStroke = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).rectF = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).insetRectF = o0;
                    o0 = api.android.graphics.Region.$allocate();
                    ((api.android.graphics.Region) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).transparentRegion = o0;
                    o0 = api.android.graphics.Region.$allocate();
                    ((api.android.graphics.Region) o0).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).scratchRegion = o0;
                    o0 = api.android.graphics.Paint.$allocate();
                    i1 = 1;
                    ((api.android.graphics.Paint) o0).$init(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint = o0;
                    o2 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o2).$init(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint = o2;
                    o3 = api.com.google.android.material.shadow.ShadowRenderer.$allocate();
                    ((api.com.google.android.material.shadow.ShadowRenderer) o3).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer = o3;
                    o3 = api.android.os.Looper.getMainLooper();
                    o3 = ((api.android.os.Looper) o3).getThread();
                    o4 = api.java.lang.Thread.currentThread();
                    if (o3 != o4) { block = 2; continue; }
                case 1:
                    o3 = api.com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
                    block = 3; continue;
                case 2:
                    o3 = api.com.google.android.material.shape.ShapeAppearancePathProvider.$allocate();
                    ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o3).$init();
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathProvider = o3;
                    o3 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o3).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds = o3;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowBitmapDrawingEnable = i1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState = arg1;
                    arg1 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o2).setStyle(arg1);
                    arg1 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(arg1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateColorsForState(arg1);
                    arg1 = api.com.google.android.material.shape.MaterialShapeDrawable$1.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$1) arg1).$init(self);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathShadowListener = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).$init(arg1, o1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init$2(o0);
        return;
    }

    /** <init>(Lcom/google/android/material/shape/ShapePathModel;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/shape/MaterialShapeDrawable;)Ljava/util/BitSet; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).containsIncompatibleShadowOp;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/shape/MaterialShapeDrawable;)[Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).cornerShadowOperation;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/shape/MaterialShapeDrawable;)[Lcom/google/android/material/shape/ShapePath$ShadowCompatOperation; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).edgeShadowOperation;
        return arg1;
    }

    /** access$302(Lcom/google/android/material/shape/MaterialShapeDrawable;Z)Z */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).pathDirty = arg2;
        return arg2;
    }

    /** calculatePaintColorTintFilter(Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter; */
    public static Object calculatePaintColorTintFilter(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Paint) arg1).getColor();
                    arg2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).compositeElevationOverlayIfNeeded(iA1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).resolvedTintColor = arg2;
                    if (arg2 == iA1) { block = 3; continue; }
                case 2:
                    arg1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    ((api.android.graphics.PorterDuffColorFilter) arg1).$init(arg2, o0);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** calculatePath(Landroid/graphics/RectF;Landroid/graphics/Path;)V */
    public static void calculatePath(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePathForSize(arg1, arg2);
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).scale);
                    i1 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).matrix;
                    ((api.android.graphics.Matrix) o0).reset();
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).matrix;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).scale);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).width());
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).height());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Matrix) o0).setScale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).matrix;
                    ((api.android.graphics.Path) arg2).transform(arg1);
                case 2:
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds;
                    i0 = 1;
                    ((api.android.graphics.Path) arg2).computeBounds(arg1, i0);
                    return;
            }
        }
    }

    /** calculateStrokePath()V */
    public static void calculateStrokePath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getStrokeInsetLength());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShapeAppearanceModel();
        o2 = api.com.google.android.material.shape.MaterialShapeDrawable$2.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable$2) o2).$init(self, Float.intBitsToFloat(i0));
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).withTransformedCornerSizes(o2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeShapeAppearance = o0;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathProvider;
        o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).interpolation);
        o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsInsetByStroke();
        o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathInsetByStroke;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o1).calculatePath(o0, Float.intBitsToFloat(i2), o3, o4);
        return;
    }

    /** calculateTintColorTintFilter(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/PorterDuffColorFilter; */
    public static Object calculateTintColorTintFilter(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getState();
                    i1 = 0;
                    o1 = null;
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).compositeElevationOverlayIfNeeded(iA1);
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).resolvedTintColor = iA1;
                    oA3 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    ((api.android.graphics.PorterDuffColorFilter) oA3).$init(iA1, arg2);
                    return oA3;
            }
        }
    }

    /** calculateTintFilter(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter; */
    public static Object calculateTintFilter(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculateTintColorTintFilter(arg1, arg2, arg4);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePaintColorTintFilter(arg3, arg4);
                case 5:
                    return arg1;
            }
        }
    }

    /** createWithElevationOverlay(Landroid/content/Context;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createWithElevationOverlay(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.shape.MaterialShapeDrawable.createWithElevationOverlay(arg1, Float.intBitsToFloat(i0));
        return arg1;
    }

    /** createWithElevationOverlay(Landroid/content/Context;F)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createWithElevationOverlay$2(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.colorSurface;
        o1 = api.com.google.android.material.shape.MaterialShapeDrawable.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        i0 = api.com.google.android.material.color.MaterialColors.getColor(arg1, i0, o1);
        o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).initializeElevationOverlay(arg1);
        arg1 = api.android.content.res.ColorStateList.valueOf(i0);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setElevation(Float.intBitsToFloat(bits1));
        return o1;
    }

    /** drawCompatShadow(Landroid/graphics/Canvas;)V */
    public static void drawCompatShadow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).containsIncompatibleShadowOp;
                    i0 = ((api.java.util.BitSet) o0).cardinality();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.TAG;
                    o1 = "Compatibility shadow requested but can\'t be drawn for all operations in this shape.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 2:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer;
                    o1 = ((api.com.google.android.material.shadow.ShadowRenderer) o1).getShadowPaint();
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o1);
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = 4;
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).cornerShadowOperation;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o3).shadowCompatRadius;
                    ((api.com.google.android.material.shape.ShapePath$ShadowCompatOperation) o1).draw(o2, i3, arg1);
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).edgeShadowOperation;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o3).shadowCompatRadius;
                    ((api.com.google.android.material.shape.ShapePath$ShadowCompatOperation) o1).draw(o2, i3, arg1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowBitmapDrawingEnable;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShadowOffsetX();
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShadowOffsetY();
                    i2 = -i0;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = -i1;
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    o3 = api.com.google.android.material.shape.MaterialShapeDrawable.clearPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o2, o3);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 9:
                    return;
            }
        }
    }

    /** drawFillShape(Landroid/graphics/Canvas;)V */
    public static void drawFillShape(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
        o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        o0 = self;
        o1 = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).drawShape(o1, o2, o3, o4, o5);
        return;
    }

    /** drawShape(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/shape/ShapeAppearanceModel;Landroid/graphics/RectF;)V */
    public static void drawShape(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg4).isRoundRect(arg5);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg4).getTopRightCornerSize();
                    iA3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) arg3).getCornerSize(arg5));
                    arg4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    iA4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) arg4).interpolation);
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) * Float.intBitsToFloat(iA4));
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(arg5, Float.intBitsToFloat(iA3), Float.intBitsToFloat(iA3), arg2);
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Canvas) arg1).drawPath(arg3, arg2);
                case 3:
                    return;
            }
        }
    }

    /** getBoundsInsetByStroke()Landroid/graphics/RectF; */
    public static Object getBoundsInsetByStroke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).insetRectF;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        ((api.android.graphics.RectF) o0).set(o1);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getStrokeInsetLength());
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).insetRectF;
        ((api.android.graphics.RectF) o1).inset(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).insetRectF;
        return o0;
    }

    /** getStrokeInsetLength()F */
    public static float getStrokeInsetLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).hasStroke();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** hasCompatShadow()Z */
    public static int hasCompatShadow(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode;
                    i2 = 1;
                    if (i1 == i2) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRadius;
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (i1 == i0) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).requiresCompatShadow();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    return i2;
            }
        }
    }

    /** hasFill()Z */
    public static int hasFill(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).paintStyle;
                    o1 = api.android.graphics.Paint$Style.FILL_AND_STROKE;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.android.graphics.Paint$Style.FILL;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** hasStroke()Z */
    public static int hasStroke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).paintStyle;
                    o1 = api.android.graphics.Paint$Style.FILL_AND_STROKE;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    o1 = api.android.graphics.Paint$Style.STROKE;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** invalidateSelfIgnoreShape()V */
    public static void invalidateSelfIgnoreShape(Object self) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).$parent$invalidateSelf();
        return;
    }

    /** maybeDrawCompatShadow(Landroid/graphics/Canvas;)V */
    public static void maybeDrawCompatShadow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).hasCompatShadow();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.Canvas) arg1).save();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).prepareCanvasForShadow(arg1);
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowBitmapDrawingEnable;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawCompatShadow(arg1);
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
                case 4:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).width());
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).width();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i2 = ((api.android.graphics.Rect) o2).height();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    if (i0 < 0) { block = 7; continue; }
                case 5:
                    if (i1 < 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i2 = (int) Float.intBitsToFloat(i2);
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o3).shadowCompatRadius;
                    i3 = i3 * 2;
                    i2 = i2 + i3;
                    i2 = i2 + i0;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathBounds;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).height());
                    i3 = (int) Float.intBitsToFloat(i3);
                    o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i4 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o4).shadowCompatRadius;
                    i4 = i4 * 2;
                    i3 = i3 + i4;
                    i3 = i3 + i1;
                    o4 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o2 = api.android.graphics.Bitmap.createBitmap(i2, i3, o4);
                    o3 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o3).$init(o2);
                    o4 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i4 = ((api.android.graphics.Rect) o4).left;
                    o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i5 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o5).shadowCompatRadius;
                    i4 = i4 - i5;
                    i4 = i4 - i0;
                    i0 = Float.floatToRawIntBits((float) i4);
                    o4 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i4 = ((api.android.graphics.Rect) o4).top;
                    o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i5 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o5).shadowCompatRadius;
                    i4 = i4 - i5;
                    i4 = i4 - i1;
                    i1 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.graphics.Canvas) o3).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawCompatShadow(o3);
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Canvas) arg1).drawBitmap(o2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o3);
                    ((api.android.graphics.Bitmap) o2).recycle();
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Invalid shadow bounds. Check that the treatments result in a valid path.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** modulateAlpha(II)I */
    public static int modulateAlpha(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = arg2 >>> 7;
        arg2 = arg2 + i0;
        arg1 = arg1 * arg2;
        arg1 = arg1 >>> 8;
        return arg1;
    }

    /** prepareCanvasForShadow(Landroid/graphics/Canvas;)V */
    public static void prepareCanvasForShadow(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShadowOffsetX();
        i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShadowOffsetY();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        return;
    }

    /** updateColorsForState([I)Z */
    public static int updateColorsForState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).fillColor;
                    i1 = 1;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).fillColor;
                    i2 = ((api.android.content.res.ColorStateList) o2).getColorForState(arg1, i0);
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    ((api.android.graphics.Paint) o0).setColor(i2);
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).strokeColor;
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    i2 = ((api.android.graphics.Paint) o2).getColor();
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o3).strokeColor;
                    iA1 = ((api.android.content.res.ColorStateList) o3).getColorForState(arg1, i2);
                    if (i2 == iA1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    block = 8; continue;
                case 7:
                    i1 = i0;
                case 8:
                    return i1;
            }
        }
    }

    /** updateTintFilter()Z */
    public static int updateTintFilter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).tintFilter;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeTintFilter;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).tintList;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).tintMode;
                    o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    i5 = 1;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculateTintFilter(o3, o2, o4, i5);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).tintFilter = o2;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).strokeTintList;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).tintMode;
                    o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    i6 = 0;
                    o6 = null;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculateTintFilter(o3, o2, o4, i6);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeTintFilter = o2;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).useTintColorForShadow;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).tintList;
                    o4 = ((api.android.graphics.drawable.Drawable) self).getState();
                    i2 = ((api.android.content.res.ColorStateList) o2).getColorForState(o4, i6);
                    ((api.com.google.android.material.shadow.ShadowRenderer) o3).setShadowColor(i2);
                case 2:
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).tintFilter;
                    i0 = api.androidx.core.util.ObjectsCompat.$equals(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeTintFilter;
                    i0 = api.androidx.core.util.ObjectsCompat.$equals(o1, o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i5 = i6;
                case 6:
                    return i5;
            }
        }
    }

    /** updateZ()V */
    public static void updateZ(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0;
        long l2 = 0L;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getZ());
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i2 = 0x3f400000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
        i2 = (int) Double.longBitsToDouble(l2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).shadowCompatRadius = i2;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i2 = 0x3e800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
        i0 = (int) Double.longBitsToDouble(l2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).shadowCompatOffset = i0;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** calculatePathForSize(Landroid/graphics/RectF;Landroid/graphics/Path;)V */
    public static void calculatePathForSize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathProvider;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).shapeAppearanceModel;
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).interpolation);
        o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathShadowListener;
        o1 = o2;
        i2 = i3;
        o3 = arg1;
        o5 = arg2;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o0).calculatePath(o1, Float.intBitsToFloat(i2), o3, o4, o5);
        return;
    }

    /** compositeElevationOverlayIfNeeded(I)I */
    public static int compositeElevationOverlayIfNeeded(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getZ());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getParentAbsoluteElevation());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).elevationOverlayProvider;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o1).compositeOverlayIfNeeded(arg1, Float.intBitsToFloat(i0));
                case 2:
                    return arg1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).tintFilter;
                    ((api.android.graphics.Paint) o0).setColorFilter(o1);
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    i0 = ((api.android.graphics.Paint) o0).getAlpha();
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).alpha;
                    i2 = api.com.google.android.material.shape.MaterialShapeDrawable.modulateAlpha(i0, i2);
                    ((api.android.graphics.Paint) o1).setAlpha(i2);
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeTintFilter;
                    ((api.android.graphics.Paint) o1).setColorFilter(o2);
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o2).strokeWidth);
                    ((api.android.graphics.Paint) o1).setStrokeWidth(Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    i1 = ((api.android.graphics.Paint) o1).getAlpha();
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o3).alpha;
                    i3 = api.com.google.android.material.shape.MaterialShapeDrawable.modulateAlpha(i1, i3);
                    ((api.android.graphics.Paint) o2).setAlpha(i3);
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathDirty;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculateStrokePath();
                    o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
                    o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePath(o2, o3);
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathDirty = i2;
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).maybeDrawCompatShadow(arg1);
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).hasFill();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawFillShape(arg1);
                case 4:
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).hasStroke();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawStrokeShape(arg1);
                case 6:
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).fillPaint;
                    ((api.android.graphics.Paint) arg1).setAlpha(i0);
                    arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
                    ((api.android.graphics.Paint) arg1).setAlpha(i1);
                    return;
            }
        }
    }

    /** drawShape(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Landroid/graphics/RectF;)V */
    public static void drawShape$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o6 = arg4;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).drawShape(o2, o3, o4, o5, o6);
        return;
    }

    /** drawStrokeShape(Landroid/graphics/Canvas;)V */
    public static void drawStrokeShape(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokePaint;
        o3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathInsetByStroke;
        o4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).strokeShapeAppearance;
        o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsInsetByStroke();
        o0 = self;
        o1 = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).drawShape(o1, o2, o3, o4, o5);
        return;
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).alpha;
        return i0;
    }

    /** getBottomLeftCornerResolvedSize()F */
    public static float getBottomLeftCornerResolvedSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomLeftCornerSize();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getBottomRightCornerResolvedSize()F */
    public static float getBottomRightCornerResolvedSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomRightCornerSize();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getBoundsAsRectF()Landroid/graphics/RectF; */
    public static Object getBoundsAsRectF(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).rectF;
        o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        ((api.android.graphics.RectF) o0).set$2(o1);
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).rectF;
        return o0;
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        return o0;
    }

    /** getElevation()F */
    public static float getElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevation);
        return Float.intBitsToFloat(i0);
    }

    /** getFillColor()Landroid/content/res/ColorStateList; */
    public static Object getFillColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).fillColor;
        return o0;
    }

    /** getInterpolation()F */
    public static float getInterpolation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).interpolation);
        return Float.intBitsToFloat(i0);
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** getOutline(Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).isRoundRect();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getTopLeftCornerResolvedSize());
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o1).interpolation);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    ((api.android.graphics.Outline) arg1).setRoundRect(o1, Float.intBitsToFloat(i0));
                    return;
                case 4:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePath(o0, o1);
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    api.com.google.android.material.drawable.DrawableUtils.setOutlineToPath(arg1, o0);
                    return;
            }
        }
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).padding;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Rect) arg1).set(o0);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.android.graphics.drawable.Drawable) self).$parent$getPadding(arg1);
                    return iA1;
            }
        }
    }

    /** getPaintStyle()Landroid/graphics/Paint$Style; */
    public static Object getPaintStyle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).paintStyle;
        return o0;
    }

    /** getParentAbsoluteElevation()F */
    public static float getParentAbsoluteElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).parentAbsoluteElevation);
        return Float.intBitsToFloat(i0);
    }

    /** getPathForSize(IILandroid/graphics/Path;)V */
    public static void getPathForSize(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.graphics.RectF.$allocate();
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg2 = Float.floatToRawIntBits((float) arg2);
        i1 = 0;
        o1 = null;
        ((api.android.graphics.RectF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePathForSize(o0, arg3);
        return;
    }

    /** getResolvedTintColor()I */
    public static int getResolvedTintColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).resolvedTintColor;
        return i0;
    }

    /** getScale()F */
    public static float getScale(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).scale);
        return Float.intBitsToFloat(i0);
    }

    /** getShadowCompatRotation()I */
    public static int getShadowCompatRotation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRotation;
        return i0;
    }

    /** getShadowCompatibilityMode()I */
    public static int getShadowCompatibilityMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode;
        return i0;
    }

    /** getShadowElevation()I */
    public static int getShadowElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getElevation());
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** getShadowOffsetX()I */
    public static int getShadowOffsetX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset;
        l1 = Double.doubleToRawLongBits((double) i1);
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRotation;
        l3 = Double.doubleToRawLongBits((double) i0);
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l3)));
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l3)));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
        i0 = (int) Double.longBitsToDouble(l1);
        return i0;
    }

    /** getShadowOffsetY()I */
    public static int getShadowOffsetY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset;
        l1 = Double.doubleToRawLongBits((double) i1);
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRotation;
        l3 = Double.doubleToRawLongBits((double) i0);
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l3)));
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l3)));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
        i0 = (int) Double.longBitsToDouble(l1);
        return i0;
    }

    /** getShadowRadius()I */
    public static int getShadowRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRadius;
        return i0;
    }

    /** getShadowVerticalOffset()I */
    public static int getShadowVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset;
        return i0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        return o0;
    }

    /** getShapedViewModel()Lcom/google/android/material/shape/ShapePathModel; */
    public static Object getShapedViewModel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShapeAppearanceModel();
                    i1 = (o0 instanceof api.com.google.android.material.shape.ShapePathModel ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.ShapePathModel.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeColor;
        return o0;
    }

    /** getStrokeTintList()Landroid/content/res/ColorStateList; */
    public static Object getStrokeTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeTintList;
        return o0;
    }

    /** getStrokeWidth()F */
    public static float getStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeWidth);
        return Float.intBitsToFloat(i0);
    }

    /** getTintList()Landroid/content/res/ColorStateList; */
    public static Object getTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).tintList;
        return o0;
    }

    /** getTopLeftCornerResolvedSize()F */
    public static float getTopLeftCornerResolvedSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopLeftCornerSize();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getTopRightCornerResolvedSize()F */
    public static float getTopRightCornerResolvedSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopRightCornerSize();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getTranslationZ()F */
    public static float getTranslationZ(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).translationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getTransparentRegion()Landroid/graphics/Region; */
    public static Object getTransparentRegion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).transparentRegion;
        ((api.android.graphics.Region) o1).set(o0);
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePath(o0, o1);
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).scratchRegion;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
        o2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).transparentRegion;
        ((api.android.graphics.Region) o0).setPath(o1, o2);
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).transparentRegion;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).scratchRegion;
        o2 = api.android.graphics.Region$Op.DIFFERENCE;
        ((api.android.graphics.Region) o0).op$2(o1, o2);
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).transparentRegion;
        return o0;
    }

    /** getZ()F */
    public static float getZ(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getElevation());
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getTranslationZ());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** initializeElevationOverlay(Landroid/content/Context;)V */
    public static void initializeElevationOverlay(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o1 = api.com.google.android.material.elevation.ElevationOverlayProvider.$allocate();
        ((api.com.google.android.material.elevation.ElevationOverlayProvider) o1).$init(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevationOverlayProvider = o1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateZ();
        return;
    }

    /** invalidateSelf()V */
    public static void invalidateSelf(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathDirty = i0;
        ((api.android.graphics.drawable.Drawable) self).$parent$invalidateSelf();
        return;
    }

    /** isElevationOverlayEnabled()Z */
    public static int isElevationOverlayEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevationOverlayProvider;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o0).isThemeElevationOverlayEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isElevationOverlayInitialized()Z */
    public static int isElevationOverlayInitialized(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevationOverlayProvider;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isPointInTransparentRegion(II)Z */
    public static int isPointInTransparentRegion(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getTransparentRegion();
        arg1 = ((api.android.graphics.Region) o0).contains(arg1, arg2);
        return arg1;
    }

    /** isRoundRect()Z */
    public static int isRoundRect(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
        i0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).isRoundRect(o1);
        return i0;
    }

    /** isShadowEnabled()Z */
    public static int isShadowEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$isStateful();
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).tintList;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeTintList;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 11; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeColor;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).fillColor;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                    block = 12; continue;
                case 11:
                    i0 = 1;
                case 12:
                    return i0;
            }
        }
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState.$allocate();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).$init(o1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState = o0;
        return self;
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathDirty = i0;
        ((api.android.graphics.drawable.Drawable) self).$parent$onBoundsChange(arg1);
        return;
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateColorsForState(arg1);
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 7:
                    return iA1;
            }
        }
    }

    /** requiresCompatShadow()Z */
    public static int requiresCompatShadow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).isRoundRect();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).path;
                    i1 = ((api.android.graphics.Path) o1).isConvex();
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    i1 = 29;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).alpha;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).alpha = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
                case 2:
                    return;
            }
        }
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).colorFilter = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** setCornerSize(F)V */
    public static void setCornerSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).withCornerSize(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(oA1);
        return;
    }

    /** setCornerSize(Lcom/google/android/material/shape/CornerSize;)V */
    public static void setCornerSize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel;
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).withCornerSize(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(arg1);
        return;
    }

    /** setEdgeIntersectionCheckEnable(Z)V */
    public static void setEdgeIntersectionCheckEnable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathProvider;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o0).setEdgeIntersectionCheckEnable(arg1);
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevation);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).elevation = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateZ();
                case 2:
                    return;
            }
        }
    }

    /** setFillColor(Landroid/content/res/ColorStateList;)V */
    public static void setFillColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).fillColor;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).fillColor = arg1;
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setInterpolation(F)V */
    public static void setInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).interpolation);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).interpolation = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).pathDirty = bits1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).padding;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).padding = o1;
                case 2:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).padding;
                    ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** setPaintStyle(Landroid/graphics/Paint$Style;)V */
    public static void setPaintStyle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).paintStyle = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** setParentAbsoluteElevation(F)V */
    public static void setParentAbsoluteElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).parentAbsoluteElevation);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).parentAbsoluteElevation = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateZ();
                case 2:
                    return;
            }
        }
    }

    /** setScale(F)V */
    public static void setScale(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).scale);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).scale = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setShadowBitmapDrawingEnable(Z)V */
    public static void setShadowBitmapDrawingEnable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowBitmapDrawingEnable = arg1;
        return;
    }

    /** setShadowColor(I)V */
    public static void setShadowColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).shadowRenderer;
        ((api.com.google.android.material.shadow.ShadowRenderer) o0).setShadowColor(arg1);
        oA1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) oA1).useTintColorForShadow = i0;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** setShadowCompatRotation(I)V */
    public static void setShadowCompatRotation(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRotation;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRotation = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
                case 2:
                    return;
            }
        }
    }

    /** setShadowCompatibilityMode(I)V */
    public static void setShadowCompatibilityMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatMode = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
                case 2:
                    return;
            }
        }
    }

    /** setShadowElevation(I)V */
    public static void setShadowElevation(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setElevation(Float.intBitsToFloat(arg1));
        return;
    }

    /** setShadowEnabled(Z)V */
    public static void setShadowEnabled(Object self, int arg1) throws Throwable {
        arg1 = arg1 ^ 1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShadowCompatibilityMode(arg1);
        return;
    }

    /** setShadowRadius(I)V */
    public static void setShadowRadius(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatRadius = arg1;
        return;
    }

    /** setShadowVerticalOffset(I)V */
    public static void setShadowVerticalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shadowCompatOffset = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
                case 2:
                    return;
            }
        }
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).shapeAppearanceModel = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setShapedViewModel(Lcom/google/android/material/shape/ShapePathModel;)V */
    public static void setShapedViewModel(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(arg1);
        return;
    }

    /** setStroke(FI)V */
    public static void setStroke(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeWidth(Float.intBitsToFloat(bits1));
        oA1 = api.android.content.res.ColorStateList.valueOf(arg2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeColor(oA1);
        return;
    }

    /** setStroke(FLandroid/content/res/ColorStateList;)V */
    public static void setStroke$2(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeWidth(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeColor(arg2);
        return;
    }

    /** setStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeColor;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeColor = arg1;
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeTint(I)V */
    public static void setStrokeTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeTint(oA1);
        return;
    }

    /** setStrokeTint(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeTint$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeTintList = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** setStrokeWidth(F)V */
    public static void setStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).strokeWidth = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setTintList(oA1);
        return;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
        ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).tintList = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
        return;
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).tintMode;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).tintMode = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateTintFilter();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelfIgnoreShape();
                case 2:
                    return;
            }
        }
    }

    /** setTranslationZ(F)V */
    public static void setTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).translationZ);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).translationZ = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).updateZ();
                case 2:
                    return;
            }
        }
    }

    /** setUseTintColorForShadow(Z)V */
    public static void setUseTintColorForShadow(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).drawableState;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).useTintColorForShadow;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) o0).useTintColorForShadow = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setZ(F)V */
    public static void setZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getElevation());
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setTranslationZ(Float.intBitsToFloat(bits1));
        return;
    }
}
