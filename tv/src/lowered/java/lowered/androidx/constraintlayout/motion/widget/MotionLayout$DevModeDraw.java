package lowered.androidx.constraintlayout.motion.widget;

/** MotionLayout.java (androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) */
public final class MotionLayout$DevModeDraw {
    public static final int DEBUG_PATH_TICKS_PER_MS = 16;
    public int DIAMOND_SIZE;
    public int GRAPH_COLOR;
    public int KEYFRAME_COLOR;
    public int RED_COLOR;
    public int SHADOW_COLOR;
    /** Landroid/graphics/Rect; */
    public Object mBounds;
    /** Landroid/graphics/DashPathEffect; */
    public Object mDashPathEffect;
    /** Landroid/graphics/Paint; */
    public Object mFillPaint;
    public int mKeyFrameCount;
    /** [F */
    public float[] mKeyFramePoints;
    /** Landroid/graphics/Paint; */
    public Object mPaint;
    /** Landroid/graphics/Paint; */
    public Object mPaintGraph;
    /** Landroid/graphics/Paint; */
    public Object mPaintKeyframes;
    /** Landroid/graphics/Path; */
    public Object mPath;
    /** [I */
    public int[] mPathMode;
    /** [F */
    public float[] mPoints;
    public boolean mPresentationMode;
    /** [F */
    public float[] mRectangle;
    public int mShadowTranslate;
    /** Landroid/graphics/Paint; */
    public Object mTextPaint;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0 = arg1;
                    ((api.java.lang.Object) self).$init();
                    i0 = -21965;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).RED_COLOR = i0;
                    i1 = -2067046;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).KEYFRAME_COLOR = i1;
                    i2 = -13391360;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).GRAPH_COLOR = i2;
                    i3 = 0x77000000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).SHADOW_COLOR = i3;
                    i3 = 10;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).DIAMOND_SIZE = i3;
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mBounds = o3;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPresentationMode = i3;
                    i3 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mShadowTranslate = i3;
                    o4 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o4).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint = o4;
                    ((api.android.graphics.Paint) o4).setAntiAlias(i3);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    ((api.android.graphics.Paint) o4).setColor(i0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i4 = 0x40000000;
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i4));
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    o5 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o0).setStyle(o5);
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes = o0;
                    ((api.android.graphics.Paint) o0).setAntiAlias(i3);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i4));
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    ((api.android.graphics.Paint) o0).setStyle(o5);
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph = o0;
                    ((api.android.graphics.Paint) o0).setAntiAlias(i3);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    ((api.android.graphics.Paint) o0).setColor(i2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i4));
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    ((api.android.graphics.Paint) o0).setStyle(o5);
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint = o0;
                    ((api.android.graphics.Paint) o0).setAntiAlias(i3);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint;
                    ((api.android.graphics.Paint) o0).setColor(i2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
                    i1 = 0x41400000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(iA1));
                    iA1 = 8;
                    arg1 = new float[iA1];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle = arg1;
                    arg1 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) arg1).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mFillPaint = arg1;
                    ((api.android.graphics.Paint) arg1).setAntiAlias(i3);
                    arg1 = api.android.graphics.DashPathEffect.$allocate();
                    i0 = 0x41000000;
                    i1 = 2;
                    o1 = new float[i1];
                    ((float[]) o1)[0] = Float.intBitsToFloat(1082130432);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1090519040);
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.DashPathEffect) arg1).$init(o1, Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mDashPathEffect = arg1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    ((api.android.graphics.Paint) o1).setPathEffect(arg1);
                    iA1 = 100;
                    arg1 = new float[iA1];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFramePoints = arg1;
                    iA1 = 50;
                    arg1 = new int[iA1];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPathMode = arg1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPresentationMode;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mFillPaint;
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(i0));
                    iA1 = 4;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mShadowTranslate = iA1;
                case 2:
                    return;
            }
        }
    }

    /** drawBasicPath(Landroid/graphics/Canvas;)V */
    public static void drawBasicPath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
        ((api.android.graphics.Canvas) arg1).drawLines(o0, o1);
        return;
    }

    /** drawPathAsConfigured(Landroid/graphics/Canvas;)V */
    public static void drawPathAsConfigured(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFrameCount;
                    if (i0 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPathMode;
                    i3 = ((int[]) o3)[i0];
                    i4 = 1;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    i1 = i4;
                case 4:
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    i2 = i4;
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawPathRelative(arg1);
                case 9:
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawPathCartesian(arg1);
                case 11:
                    return;
            }
        }
    }

    /** drawPathCartesian(Landroid/graphics/Canvas;)V */
    public static void drawPathCartesian(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o11 = null, o12 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o0 = self;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPoints;
        i2 = 0;
        o2 = null;
        i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
        i3 = 1;
        i4 = Float.floatToRawIntBits(((float[]) o1)[i3]);
        i5 = java.lang.reflect.Array.getLength(o1);
        i5 = i5 + -2;
        i5 = Float.floatToRawIntBits(((float[]) o1)[i5]);
        i6 = java.lang.reflect.Array.getLength(o1);
        i6 = i6 - i3;
        i1 = Float.floatToRawIntBits(((float[]) o1)[i6]);
        i7 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
        i8 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1)));
        i9 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
        i10 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1)));
        o11 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o6 = arg1;
        ((api.android.graphics.Canvas) o6).drawLine(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), o11);
        i13 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
        i14 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1)));
        i15 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
        i16 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1)));
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o12 = arg1;
        o17 = o1;
        ((api.android.graphics.Canvas) o12).drawLine(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17);
        return;
    }

    /** drawPathCartesianTicks(Landroid/graphics/Canvas;FF)V */
    public static void drawPathCartesianTicks(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0;
        long l2 = 0L, l14 = 0L, l16 = 0L;
        o0 = self;
        o7 = arg1;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPoints;
        i2 = 0;
        o2 = null;
        i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
        i3 = 1;
        i8 = Float.floatToRawIntBits(((float[]) o1)[i3]);
        i4 = java.lang.reflect.Array.getLength(o1);
        i4 = i4 + -2;
        i4 = Float.floatToRawIntBits(((float[]) o1)[i4]);
        i5 = java.lang.reflect.Array.getLength(o1);
        i5 = i5 - i3;
        i9 = Float.floatToRawIntBits(((float[]) o1)[i5]);
        i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4)));
        i10 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
        i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4)));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i3));
        i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
        i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(bits3));
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o12 = "";
        ((api.java.lang.StringBuilder) o5).append(o12);
        i13 = 0x42c80000;
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i13));
        i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
        i14 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i14)));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i14));
        l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
        l16 = 4602678819172646912L;
        l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l16));
        i6 = (int) Double.longBitsToDouble(l14);
        i6 = Float.floatToRawIntBits((float) i6);
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i13));
        ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i6));
        o5 = ((api.java.lang.StringBuilder) o5).$toString();
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).getTextBounds(o5, o6);
        i14 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i14));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mBounds;
        i6 = ((api.android.graphics.Rect) o6).width();
        i6 = i6 / 2;
        i6 = Float.floatToRawIntBits((float) i6);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i6));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
        i1 = 0x41a00000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i1));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.android.graphics.Canvas) o7).drawText(o5, Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), o6);
        i4 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4)));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o1 = arg1;
        i2 = bits2;
        i3 = bits3;
        i5 = bits3;
        ((api.android.graphics.Canvas) o1).drawLine(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o12);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i13));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i8));
        i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l16));
        i2 = (int) Double.longBitsToDouble(l2);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i13));
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).getTextBounds(o1, o2);
        i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i14));
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mBounds;
        i2 = ((api.android.graphics.Rect) o2).height();
        i2 = i2 / 2;
        i2 = Float.floatToRawIntBits((float) i2);
        i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i2));
        i2 = 0x40a00000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i2));
        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11));
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.android.graphics.Canvas) o7).drawText(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i10), o3);
        i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o1 = arg1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits2;
        ((api.android.graphics.Canvas) o1).drawLine(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
        return;
    }

    /** drawPathRelative(Landroid/graphics/Canvas;)V */
    public static void drawPathRelative(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints;
        i1 = 0;
        o1 = null;
        i3 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i1 = 1;
        i4 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i2 = java.lang.reflect.Array.getLength(o0);
        i2 = i2 + -2;
        i5 = Float.floatToRawIntBits(((float[]) o0)[i2]);
        i2 = java.lang.reflect.Array.getLength(o0);
        i2 = i2 - i1;
        i6 = Float.floatToRawIntBits(((float[]) o0)[i2]);
        o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
        o2 = arg1;
        ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
        return;
    }

    /** drawPathRelativeTicks(Landroid/graphics/Canvas;FF)V */
    public static void drawPathRelativeTicks(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints;
        i1 = 0;
        o1 = null;
        i1 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        i2 = 1;
        i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
        i4 = java.lang.reflect.Array.getLength(o0);
        i4 = i4 + -2;
        i4 = Float.floatToRawIntBits(((float[]) o0)[i4]);
        i5 = java.lang.reflect.Array.getLength(o0);
        i5 = i5 - i2;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i5]);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
        l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
        l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l5 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7)));
        i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i1));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i1));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i0));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i2));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i0));
        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
        o5 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o5).$init();
        ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
        ((api.android.graphics.Path) o5).lineTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(bits2));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(bits3));
        l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l0), Double.longBitsToDouble(l3)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o3 = "";
        ((api.java.lang.StringBuilder) o1).append(o3);
        i3 = 0x42c80000;
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i2));
        i2 = (int) Float.intBitsToFloat(i4);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o4 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).getTextBounds(o4, o1);
        i1 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mBounds;
        i1 = ((api.android.graphics.Rect) o1).width();
        i1 = i1 / 2;
        i1 = Float.floatToRawIntBits((float) i1);
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        i7 = -1046478848;
        o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint;
        o3 = arg1;
        ((api.android.graphics.Canvas) o3).drawTextOnPath(o4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
        o11 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
        o6 = arg1;
        i7 = bits2;
        i8 = bits3;
        ((api.android.graphics.Canvas) o6).drawLine(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), o11);
        return;
    }

    /** drawPathScreenTicks(Landroid/graphics/Canvas;FFII)V */
    public static void drawPathScreenTicks(Object self, Object arg1, float arg2, float arg3, int arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o13 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l2 = 0L, l10 = 0L;
        o0 = self;
        o7 = arg1;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o8 = "";
        ((api.java.lang.StringBuilder) o1).append(o8);
        i2 = arg4 / 2;
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
        i9 = 0x42c80000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i9));
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).this$0;
        i3 = ((api.android.view.View) o3).getWidth();
        i3 = i3 - arg4;
        i3 = Float.floatToRawIntBits((float) i3);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l10 = 4602678819172646912L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l10));
        i2 = (int) Double.longBitsToDouble(l2);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i9));
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).getTextBounds(o1, o2);
        i12 = 0x40000000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i12));
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mBounds;
        i3 = ((api.android.graphics.Rect) o3).width();
        i3 = i3 / 2;
        i3 = Float.floatToRawIntBits((float) i3);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
        i13 = 0;
        o13 = null;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i13));
        i3 = 0x41a00000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i3));
        o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.android.graphics.Canvas) o7).drawText(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4);
        i14 = 0x3f800000;
        i4 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o1 = arg1;
        i2 = bits2;
        i3 = bits3;
        i5 = bits3;
        ((api.android.graphics.Canvas) o1).drawLine(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o8);
        i2 = arg5 / 2;
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i9));
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).this$0;
        i3 = ((api.android.view.View) o3).getHeight();
        i3 = i3 - arg5;
        i3 = Float.floatToRawIntBits((float) i3);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l10));
        i2 = (int) Double.longBitsToDouble(l2);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i9));
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).getTextBounds(o1, o2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i12));
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mBounds;
        i3 = ((api.android.graphics.Rect) o3).height();
        i3 = i3 / 2;
        i3 = Float.floatToRawIntBits((float) i3);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
        i3 = 0x40a00000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i3));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i2));
        o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mTextPaint;
        ((api.android.graphics.Canvas) o7).drawText(o1, Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), o4);
        i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)));
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o1 = arg1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits2;
        ((api.android.graphics.Canvas) o1).drawLine(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
        return;
    }

    /** drawRectangle(Landroid/graphics/Canvas;Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void drawRectangle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    ((api.android.graphics.Path) o0).reset();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 50;
                    if (i1 > i2) { block = 3; continue; }
                case 2:
                    i3 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg2).buildRect(Float.intBitsToFloat(i3), o2, i0);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i5 = 1;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.android.graphics.Path) o2).moveTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle;
                    i4 = 2;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i5 = 3;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.android.graphics.Path) o2).lineTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle;
                    i4 = 4;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i5 = 5;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.android.graphics.Path) o2).lineTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mRectangle;
                    i4 = 6;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i5 = 7;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.android.graphics.Path) o2).lineTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    ((api.android.graphics.Path) o2).close();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i0 = 0x44000000;
                    ((api.android.graphics.Paint) arg2).setColor(i0);
                    iA2 = 0x40000000;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA2));
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(arg2, o0);
                    iA2 = -1073741824;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA2));
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i0 = -65536;
                    ((api.android.graphics.Paint) arg2).setColor(i0);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(arg2, o0);
                    return;
            }
        }
    }

    /** drawTicks(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void drawTicks(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o9 = null, o10 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i8 = arg2;
                    o9 = arg4;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) o9).mView;
                    i10 = 0;
                    o10 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getWidth();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o9).mView;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i11 = i0;
                    i12 = i1;
                    block = 3; continue;
                case 2:
                    i11 = i10;
                    i12 = i11;
                case 3:
                    i13 = 1;
                    i14 = i13;
                case 4:
                    i0 = arg3 + -1;
                    i15 = 2;
                    if (i14 >= i0) { block = 26; continue; }
                case 5:
                    i0 = 4;
                    if (i8 != i0) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPathMode;
                    i2 = i14 + -1;
                    i1 = ((int[]) o1)[i2];
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 25; continue;
                case 8:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mKeyFramePoints;
                    i2 = i14 * 2;
                    i5 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    i2 = i2 + i13;
                    i4 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    ((api.android.graphics.Path) o1).reset();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    i2 = 0x41200000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    ((api.android.graphics.Path) o1).moveTo(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    ((api.android.graphics.Path) o1).lineTo(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    ((api.android.graphics.Path) o1).lineTo(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i2));
                    ((api.android.graphics.Path) o1).lineTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    ((api.android.graphics.Path) o1).close();
                    i1 = i14 + -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o9).getKeyFrame(i1);
                    i16 = 0;
                    o16 = null;
                    if (i8 != i0) { block = 17; continue; }
                case 9:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPathMode;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != i13) { block = 12; continue; }
                case 10:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i16));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i16));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).drawPathRelativeTicks(o7, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 11:
                    i17 = i4;
                    i18 = i5;
                    block = 16; continue;
                case 12:
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i16));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i16));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).drawPathCartesianTicks(o7, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 11; continue;
                case 14:
                    if (i0 != i15) { block = 11; continue; }
                case 15:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i16));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i16));
                    o0 = self;
                    o1 = arg1;
                    i17 = i4;
                    i4 = i11;
                    i18 = i5;
                    i5 = i12;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).drawPathScreenTicks(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5);
                case 16:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mFillPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o0, o1);
                    block = 18; continue;
                case 17:
                    i17 = i4;
                    i18 = i5;
                case 18:
                    if (i8 != i15) { block = 20; continue; }
                case 19:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i16));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) - Float.intBitsToFloat(i16));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).drawPathRelativeTicks(o7, Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                case 20:
                    i0 = 3;
                    if (i8 != i0) { block = 22; continue; }
                case 21:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i16));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) - Float.intBitsToFloat(i16));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).drawPathCartesianTicks(o7, Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                case 22:
                    i0 = 6;
                    if (i8 != i0) { block = 24; continue; }
                case 23:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i16));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) - Float.intBitsToFloat(i16));
                    o0 = self;
                    o1 = arg1;
                    i4 = i11;
                    i5 = i12;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).drawPathScreenTicks(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5);
                case 24:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPath;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mFillPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o0, o1);
                case 25:
                    i14 = i14 + 1;
                    block = 4; continue;
                case 26:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPoints;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i13) { block = 28; continue; }
                case 27:
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i10]);
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i13]);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPaintKeyframes;
                    i3 = 0x41000000;
                    ((api.android.graphics.Canvas) o7).drawCircle(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), o2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPoints;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 - i15;
                    i1 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i13;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o6).mPaintKeyframes;
                    ((api.android.graphics.Canvas) o7).drawCircle(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), o2);
                case 28:
                    return;
            }
        }
    }

    /** drawTranslation(Landroid/graphics/Canvas;FFFF)V */
    public static void drawTranslation(Object self, Object arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o6 = null, o7 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = self;
        o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o1 = arg1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits4;
        i5 = bits5;
        ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
        o12 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).mPaintGraph;
        o7 = arg1;
        i8 = bits2;
        i9 = bits3;
        i10 = bits4;
        i11 = bits5;
        ((api.android.graphics.Canvas) o7).drawLine(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), o12);
        return;
    }

    /** draw(Landroid/graphics/Canvas;Ljava/util/HashMap;II)V */
    public static void draw(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 20; continue; }
                case 1:
                    i0 = ((api.java.util.HashMap) arg2).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    ((api.android.graphics.Canvas) arg1).save();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    i0 = ((api.android.view.View) o0).isInEditMode();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = arg4 & 1;
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    o1 = ((api.android.view.View) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    i2 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$100(o2);
                    o1 = ((api.android.content.res.Resources) o1).getResourceName(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ":";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getProgress());
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = i1 + -30;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mTextPaint;
                    i3 = 0x41200000;
                    ((api.android.graphics.Canvas) arg1).drawText(o0, Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).this$0;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = i1 + -29;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i3 = 0x41300000;
                    ((api.android.graphics.Canvas) arg1).drawText(o0, Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), o2);
                case 6:
                    arg2 = ((api.java.util.HashMap) arg2).values();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 19; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).getDrawPath();
                    i2 = 1;
                    if (arg4 <= 0) { block = 11; continue; }
                case 9:
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    i1 = i2;
                case 11:
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    block = 7; continue;
                case 13:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFramePoints;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPathMode;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).buildKeyFrames(o3, o4);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFrameCount = i3;
                    if (i1 < i2) { block = 7; continue; }
                case 14:
                    i2 = arg3 / 16;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints;
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i4 = i2 * 2;
                    if (i3 == i4) { block = 17; continue; }
                case 16:
                    i3 = i2 * 2;
                    o3 = new float[i3];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints = o3;
                    o3 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o3).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPath = o3;
                case 17:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mShadowTranslate;
                    i4 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i4 = 0x77000000;
                    ((api.android.graphics.Paint) o3).setColor(i4);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mFillPaint;
                    ((api.android.graphics.Paint) o3).setColor(i4);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    ((api.android.graphics.Paint) o3).setColor(i4);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    ((api.android.graphics.Paint) o3).setColor(i4);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPoints;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).buildPath(o3, i2);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFrameCount;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawAll(arg1, i1, i2, o0);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaint;
                    i3 = -21965;
                    ((api.android.graphics.Paint) o2).setColor(i3);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintKeyframes;
                    i3 = -2067046;
                    ((api.android.graphics.Paint) o2).setColor(i3);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mFillPaint;
                    ((api.android.graphics.Paint) o2).setColor(i3);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mPaintGraph;
                    i3 = -13391360;
                    ((api.android.graphics.Paint) o2).setColor(i3);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mShadowTranslate;
                    i3 = -i2;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mKeyFrameCount;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawAll(arg1, i1, i2, o0);
                    i2 = 5;
                    if (i1 != i2) { block = 7; continue; }
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawRectangle(arg1, o0);
                    block = 7; continue;
                case 19:
                    ((api.android.graphics.Canvas) arg1).restore();
                case 20:
                    return;
            }
        }
    }

    /** drawAll(Landroid/graphics/Canvas;IILandroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void drawAll(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawPathAsConfigured(arg1);
                case 2:
                    i0 = 2;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawPathRelative(arg1);
                case 4:
                    i0 = 3;
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawPathCartesian(arg1);
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawBasicPath(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).drawTicks(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getTextBounds(Ljava/lang/String;Landroid/graphics/Paint;)V */
    public static void getTextBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = ((api.java.lang.String) arg1).length();
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) self).mBounds;
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Paint) arg2).getTextBounds(arg1, i2, i0, o1);
        return;
    }
}
