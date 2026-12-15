package lowered.com.google.android.material.carousel;

/** MaskableFrameLayout.java (com.google.android.material.carousel.MaskableFrameLayout) */
public final class MaskableFrameLayout {
    /** Landroid/graphics/RectF; */
    public Object maskRect;
    public float maskXPercentage;
    /** Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegate; */
    public Object maskableDelegate;
    /** Lcom/google/android/material/carousel/OnMaskChangedListener; */
    public Object onMaskChangedListener;
    /** Ljava/lang/Boolean; */
    public Object savedForceCompatClippingEnabled;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskXPercentage = Float.intBitsToFloat(i0);
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect = o0;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).createMaskableDelegate();
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate = o0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).savedForceCompatClippingEnabled = o0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, arg3, i0, i0);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).setShapeAppearanceModel(arg1);
        return;
    }

    /** a(Lcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/CornerSize; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.carousel.MaskableFrameLayout.lambda$setShapeAppearanceModel$0(arg1);
        return arg1;
    }

    /** b(Lcom/google/android/material/carousel/MaskableFrameLayout;Landroid/graphics/Canvas;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.carousel.MaskableFrameLayout) arg1).lambda$dispatchDraw$1(arg2);
        return;
    }

    /** createMaskableDelegate()Lcom/google/android/material/carousel/MaskableFrameLayout$MaskableDelegate; */
    public static Object createMaskableDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33.$allocate();
                    ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33) o0).$init(self);
                    return o0;
                case 2:
                    o0 = api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22.$allocate();
                    ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22) o0).$init(self);
                    return o0;
            }
        }
    }

    /** lambda$dispatchDraw$1(Landroid/graphics/Canvas;)V */
    public static void lambda$dispatchDraw$1(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$dispatchDraw(arg1);
        return;
    }

    /** lambda$setShapeAppearanceModel$0(Lcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/CornerSize; */
    public static Object lambda$setShapeAppearanceModel$0(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.shape.AbsoluteCornerSize ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.shape.AbsoluteCornerSize.class);
                    arg1 = api.com.google.android.material.shape.ClampedCornerSize.createFromCornerSize(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** onMaskChanged()V */
    public static void onMaskChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskXPercentage);
                    i3 = 0;
                    o3 = null;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    o1 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
                    i2 = ((api.android.view.View) self).getWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i4 = ((api.android.view.View) self).getHeight();
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.RectF) o1).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
                    o1 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
                    ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).onMaskChanged(self, o1);
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).onMaskChangedListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
                    ((api.com.google.android.material.carousel.OnMaskChangedListener) o0).onMaskChanged(o1);
                case 4:
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
        o1 = api.com.google.android.material.carousel.b.$allocate();
        ((api.com.google.android.material.carousel.b) o1).$init(self);
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).maybeClip(arg1, o1);
        return;
    }

    /** getMaskRectF()Landroid/graphics/RectF; */
    public static Object getMaskRectF(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
        return o0;
    }

    /** getMaskXPercentage()F */
    public static float getMaskXPercentage(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskXPercentage);
        return Float.intBitsToFloat(i0);
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).shapeAppearanceModel;
        return o0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).savedForceCompatClippingEnabled;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o1).setForceCompatClippingEnabled(self, i0);
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
        i0 = ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).isForceCompatClippingEnabled();
        o0 = api.java.lang.Boolean.valueOf(i0);
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).savedForceCompatClippingEnabled = o0;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
        i1 = 1;
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).setForceCompatClippingEnabled(self, i1);
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).onMaskChanged();
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
                    i0 = ((api.android.graphics.RectF) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o2 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskRect;
                    i0 = ((api.android.graphics.RectF) o2).contains(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setForceCompatClipping(Z)V */
    public static void setForceCompatClipping(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).setForceCompatClippingEnabled(self, arg1);
        return;
    }

    /** setMaskXPercentage(F)V */
    public static void setMaskXPercentage(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0x3f800000;
                    bits1 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskXPercentage);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskXPercentage = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.carousel.MaskableFrameLayout) self).onMaskChanged();
                case 2:
                    return;
            }
        }
    }

    /** setOnMaskChangedListener(Lcom/google/android/material/carousel/OnMaskChangedListener;)V */
    public static void setOnMaskChangedListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).onMaskChangedListener = arg1;
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.carousel.a.$allocate();
        ((api.com.google.android.material.carousel.a) o0).$init();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).withTransformedCornerSizes(o0);
        ((api.com.google.android.material.carousel.MaskableFrameLayout) self).shapeAppearanceModel = arg1;
        o0 = ((api.com.google.android.material.carousel.MaskableFrameLayout) self).maskableDelegate;
        ((api.com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate) o0).onShapeAppearanceChanged(self, arg1);
        return;
    }
}
