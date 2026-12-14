package lowered.androidx.constraintlayout.utils.widget;

/** androidx.constraintlayout.utils.widget.MotionTelltales */
public final class MotionTelltales {
    public static final String TAG = "MotionTelltales";
    /** Landroid/graphics/Matrix; */
    public Object mInvertMatrix;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    /** Landroid/graphics/Paint; */
    public Object mPaintTelltales;
    public int mTailColor;
    public float mTailScale;
    public int mVelocityMode;
    /** [F */
    public float[] velocity;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).$init(arg1);
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mPaintTelltales = o0;
        i0 = 2;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).velocity = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mInvertMatrix = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mVelocityMode = i0;
        i0 = -65281;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor = i0;
        i0 = 0x3e800000;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailScale = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).$init(arg1, arg2);
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mPaintTelltales = o0;
        i0 = 2;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).velocity = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mInvertMatrix = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mVelocityMode = i0;
        i0 = -65281;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor = i0;
        i0 = 0x3e800000;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailScale = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).$init(arg1, arg2, arg3);
        oA3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mPaintTelltales = oA3;
        arg3 = 2;
        oA3 = new float[arg3];
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).velocity = oA3;
        oA3 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mInvertMatrix = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mVelocityMode = arg3;
        arg3 = -65281;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor = arg3;
        arg3 = 0x3e800000;
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailScale = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).init(arg1, arg2);
        return;
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 11; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.MotionTelltales;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                case 2:
                    if (i0 >= iA2) { block = 10; continue; }
                case 3:
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndex(i0);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.MotionTelltales_telltales_tailColor;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor;
                    i1 = ((api.android.content.res.TypedArray) arg1).getColor(i1, i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor = i1;
                    block = 9; continue;
                case 5:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.MotionTelltales_telltales_velocityMode;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mVelocityMode;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mVelocityMode = i1;
                    block = 9; continue;
                case 7:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.MotionTelltales_telltales_tailScale;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailScale);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailScale = Float.intBitsToFloat(i1);
                case 9:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 10:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 11:
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mPaintTelltales;
                    iA2 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mTailColor;
                    ((api.android.graphics.Paint) arg1).setColor(iA2);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) self).mPaintTelltales;
                    iA2 = 0x40a00000;
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(iA2));
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o11 = null, o12 = null, o17 = null, o22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = 5;
                    i8 = 1;
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).$parent$onDraw(arg1);
                    o0 = ((api.android.view.View) self).getMatrix();
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mInvertMatrix;
                    ((api.android.graphics.Matrix) o0).invert(o1);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mMotionLayout;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mMotionLayout = o0;
                case 3:
                    return;
                case 4:
                    i9 = ((api.android.view.View) self).getWidth();
                    i10 = ((api.android.view.View) self).getHeight();
                    o11 = new float[i7];
                    ((float[]) o11)[0] = Float.intBitsToFloat(1036831949);
                    ((float[]) o11)[1] = Float.intBitsToFloat(1048576000);
                    ((float[]) o11)[2] = Float.intBitsToFloat(1056964608);
                    ((float[]) o11)[3] = Float.intBitsToFloat(1061158912);
                    ((float[]) o11)[4] = Float.intBitsToFloat(1063675494);
                    i12 = 0;
                    o12 = null;
                    i13 = i12;
                case 5:
                    if (i13 >= i7) { block = 10; continue; }
                case 6:
                    i14 = Float.floatToRawIntBits(((float[]) o11)[i13]);
                    i15 = i12;
                case 7:
                    if (i15 >= i7) { block = 9; continue; }
                case 8:
                    i16 = Float.floatToRawIntBits(((float[]) o11)[i15]);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mMotionLayout;
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).velocity;
                    i5 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mVelocityMode;
                    o1 = self;
                    i2 = i16;
                    i3 = i14;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getViewVelocity(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, i5);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mInvertMatrix;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).velocity;
                    ((api.android.graphics.Matrix) o0).mapVectors(o1);
                    i0 = Float.floatToRawIntBits((float) i9);
                    i18 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i16));
                    i0 = Float.floatToRawIntBits((float) i10);
                    i19 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i14));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).velocity;
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i12]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mTailScale);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i20 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i8]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i21 = Float.floatToRawIntBits(Float.intBitsToFloat(i19) - Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mInvertMatrix;
                    ((api.android.graphics.Matrix) o1).mapVectors(o0);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionTelltales) o6).mPaintTelltales;
                    o17 = arg1;
                    o22 = o0;
                    ((api.android.graphics.Canvas) o17).drawLine(Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), o22);
                    i15 = i15 + i8;
                    block = 7; continue;
                case 9:
                    i13 = i13 + i8;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }
}
