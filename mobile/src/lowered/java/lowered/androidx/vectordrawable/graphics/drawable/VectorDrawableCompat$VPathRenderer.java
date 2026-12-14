package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer */
public final class VectorDrawableCompat$VPathRenderer {
    /** Landroid/graphics/Matrix; */
    public static Object IDENTITY_MATRIX;
    public float mBaseHeight;
    public float mBaseWidth;
    public int mChangingConfigurations;
    /** Landroid/graphics/Paint; */
    public Object mFillPaint;
    /** Landroid/graphics/Matrix; */
    public Object mFinalPathMatrix;
    /** Ljava/lang/Boolean; */
    public Object mIsStateful;
    /** Landroid/graphics/Path; */
    public Object mPath;
    /** Landroid/graphics/PathMeasure; */
    public Object mPathMeasure;
    /** Landroid/graphics/Path; */
    public Object mRenderPath;
    public int mRootAlpha;
    /** Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VGroup; */
    public Object mRootGroup;
    public String mRootName;
    /** Landroid/graphics/Paint; */
    public Object mStrokePaint;
    /** Landroidx/collection/ArrayMap; */
    public Object mVGTargetsMap;
    public float mViewportHeight;
    public float mViewportWidth;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.IDENTITY_MATRIX = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseWidth = Float.intBitsToFloat(i0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseHeight = Float.intBitsToFloat(i0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportWidth = Float.intBitsToFloat(i0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportHeight = Float.intBitsToFloat(i0);
        i0 = 255;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootAlpha = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootName = o0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful = o0;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mVGTargetsMap = o0;
        o0 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootGroup = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPath = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath = o0;
        return;
    }

    /** <init>(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VPathRenderer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseWidth = Float.intBitsToFloat(i0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseHeight = Float.intBitsToFloat(i0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportWidth = Float.intBitsToFloat(i0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportHeight = Float.intBitsToFloat(i0);
                    i0 = 255;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootAlpha = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootName = o0;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful = o0;
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o0).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mVGTargetsMap = o0;
                    o1 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.$allocate();
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mRootGroup;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o1).$init(o2, o0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootGroup = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mPath;
                    ((api.android.graphics.Path) o1).$init(o2);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPath = o1;
                    o1 = api.android.graphics.Path.$allocate();
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mRenderPath;
                    ((api.android.graphics.Path) o1).$init(o2);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath = o1;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mBaseWidth);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseWidth = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mBaseHeight);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mBaseHeight = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mViewportWidth);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportWidth = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mViewportHeight);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportHeight = Float.intBitsToFloat(i1);
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mChangingConfigurations;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mChangingConfigurations = i1;
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mRootAlpha;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootAlpha = i1;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mRootName;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootName = o1;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mRootName;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.collection.SimpleArrayMap) o0).put(o1, self);
                case 2:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) arg1).mIsStateful;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful = arg1;
                    return;
            }
        }
    }

    /** cross(FFFF)F */
    public static float cross(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits3));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits2));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(bits0);
    }

    /** drawGroupTree(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VGroup;Landroid/graphics/Matrix;Landroid/graphics/Canvas;IILandroid/graphics/ColorFilter;)V */
    public static void drawGroupTree(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mStackedMatrix;
                    ((api.android.graphics.Matrix) o0).set(arg2);
                    arg2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mStackedMatrix;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mLocalMatrix;
                    ((api.android.graphics.Matrix) arg2).preConcat(o0);
                    ((api.android.graphics.Canvas) arg3).save();
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (iA2 >= i0) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).get(iA2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject.class);
                    i1 = (o0 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.class);
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mStackedMatrix;
                    o2 = self;
                    o5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    o8 = arg6;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o2).drawGroupTree(o3, o4, o5, i6, i7, o8);
                    block = 6; continue;
                case 4:
                    i1 = (o0 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath.class);
                    o2 = self;
                    o3 = arg1;
                    o5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    o8 = arg6;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o2).drawPath(o3, o4, o5, i6, i7, o8);
                case 6:
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 7:
                    ((api.android.graphics.Canvas) arg3).restore();
                    return;
            }
        }
    }

    /** drawPath(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VGroup;Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VPath;Landroid/graphics/Canvas;IILandroid/graphics/ColorFilter;)V */
    public static void drawPath(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportWidth);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i0));
                    arg5 = Float.floatToRawIntBits((float) arg5);
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mViewportHeight);
                    arg5 = Float.floatToRawIntBits(Float.intBitsToFloat(arg5) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg5)));
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) arg1).mStackedMatrix;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Matrix) o1).set(arg1);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Matrix) o1).postScale(Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg5));
                    iA1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).getMatrixScale(arg1));
                    arg4 = 0;
                    oA4 = null;
                    arg5 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg4));
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPath;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg2).toPath(oA5);
                    oA5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPath;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    ((api.android.graphics.Path) o1).reset();
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg2).isClipPath();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    iA2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg2).mFillRule;
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    arg2 = api.android.graphics.Path$FillType.WINDING;
                    block = 6; continue;
                case 5:
                    arg2 = api.android.graphics.Path$FillType.EVEN_ODD;
                case 6:
                    ((api.android.graphics.Path) arg1).setFillType(arg2);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    arg2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Path) arg1).addPath(oA5, arg2);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    ((api.android.graphics.Canvas) arg3).clipPath(arg1);
                    block = 36; continue;
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.class);
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mTrimPathStart);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg4));
                    i3 = 0x3f800000;
                    i4 = 1;
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mTrimPathEnd);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 == 0) { block = 15; continue; }
                case 9:
                    i2 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mTrimPathOffset);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) % Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mTrimPathEnd);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) % Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    o2 = api.android.graphics.PathMeasure.$allocate();
                    ((api.android.graphics.PathMeasure) o2).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure = o2;
                case 11:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPath;
                    i6 = 0;
                    o6 = null;
                    ((api.android.graphics.PathMeasure) o2).setPath(o3, i6);
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o2).getLength());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    ((api.android.graphics.Path) oA5).reset();
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5));
                    if (i3 <= 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    ((api.android.graphics.PathMeasure) o3).getSegment(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), oA5, i4);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    ((api.android.graphics.PathMeasure) o1).getSegment(Float.intBitsToFloat(arg4), Float.intBitsToFloat(i5), oA5, i4);
                    block = 14; continue;
                case 13:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mPathMeasure;
                    ((api.android.graphics.PathMeasure) o2).getSegment(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5), oA5, i4);
                case 14:
                    ((api.android.graphics.Path) oA5).rLineTo(Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg4));
                case 15:
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Path) oA4).addPath(oA5, o1);
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mFillColor;
                    arg4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).willDraw();
                    arg5 = 255;
                    i1 = 0;
                    o1 = null;
                    i2 = 0x437f0000;
                    if (arg4 == 0) { block = 25; continue; }
                case 16:
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mFillColor;
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFillPaint;
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    o3 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o3).$init(i4);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFillPaint = o3;
                    o5 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o3).setStyle(o5);
                case 18:
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFillPaint;
                    i5 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).isGradient();
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    oA4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).getShader();
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Shader) oA4).setLocalMatrix(o5);
                    ((api.android.graphics.Paint) o3).setShader(oA4);
                    arg4 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mFillAlpha);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) * Float.intBitsToFloat(i2));
                    arg4 = api.java.lang.Math.round(Float.intBitsToFloat(arg4));
                    ((api.android.graphics.Paint) o3).setAlpha(arg4);
                    block = 21; continue;
                case 20:
                    ((api.android.graphics.Paint) o3).setShader(o1);
                    ((api.android.graphics.Paint) o3).setAlpha(arg5);
                    arg4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).getColor();
                    i5 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mFillAlpha);
                    arg4 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.applyAlpha(arg4, Float.intBitsToFloat(i5));
                    ((api.android.graphics.Paint) o3).setColor(arg4);
                case 21:
                    ((api.android.graphics.Paint) o3).setColorFilter(arg6);
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    i5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg2).mFillRule;
                    if (i5 != 0) { block = 23; continue; }
                case 22:
                    o5 = api.android.graphics.Path$FillType.WINDING;
                    block = 24; continue;
                case 23:
                    o5 = api.android.graphics.Path$FillType.EVEN_ODD;
                case 24:
                    ((api.android.graphics.Path) oA4).setFillType(o5);
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    ((api.android.graphics.Canvas) arg3).drawPath(oA4, o3);
                case 25:
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeColor;
                    arg4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).willDraw();
                    if (arg4 == 0) { block = 36; continue; }
                case 26:
                    oA4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeColor;
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mStrokePaint;
                    if (o3 != null) { block = 28; continue; }
                case 27:
                    o3 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o3).$init(i4);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mStrokePaint = o3;
                    o4 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o3).setStyle(o4);
                case 28:
                    o3 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mStrokePaint;
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeLineJoin;
                    if (o4 == null) { block = 30; continue; }
                case 29:
                    ((api.android.graphics.Paint) o3).setStrokeJoin(o4);
                case 30:
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeLineCap;
                    if (o4 == null) { block = 32; continue; }
                case 31:
                    ((api.android.graphics.Paint) o3).setStrokeCap(o4);
                case 32:
                    i4 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeMiterlimit);
                    ((api.android.graphics.Paint) o3).setStrokeMiter(Float.intBitsToFloat(i4));
                    i4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).isGradient();
                    if (i4 == 0) { block = 34; continue; }
                case 33:
                    oA4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).getShader();
                    oA5 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mFinalPathMatrix;
                    ((api.android.graphics.Shader) oA4).setLocalMatrix(oA5);
                    ((api.android.graphics.Paint) o3).setShader(oA4);
                    arg4 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeAlpha);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) * Float.intBitsToFloat(i2));
                    arg4 = api.java.lang.Math.round(Float.intBitsToFloat(arg4));
                    ((api.android.graphics.Paint) o3).setAlpha(arg4);
                    block = 35; continue;
                case 34:
                    ((api.android.graphics.Paint) o3).setShader(o1);
                    ((api.android.graphics.Paint) o3).setAlpha(arg5);
                    arg4 = ((api.androidx.core.content.res.ComplexColorCompat) oA4).getColor();
                    arg5 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeAlpha);
                    arg4 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.applyAlpha(arg4, Float.intBitsToFloat(arg5));
                    ((api.android.graphics.Paint) o3).setColor(arg4);
                case 35:
                    ((api.android.graphics.Paint) o3).setColorFilter(arg6);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg2).mStrokeWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    ((api.android.graphics.Paint) o3).setStrokeWidth(Float.intBitsToFloat(iA1));
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRenderPath;
                    ((api.android.graphics.Canvas) arg3).drawPath(arg1, o3);
                case 36:
                    return;
            }
        }
    }

    /** getMatrixScale(Landroid/graphics/Matrix;)F */
    public static float getMatrixScale(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l2 = 0L, l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 4;
                    o1 = new float[i1];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
                    ((float[]) o1)[2] = Float.intBitsToFloat(1065353216);
                    ((float[]) o1)[3] = Float.intBitsToFloat(0);
                    ((api.android.graphics.Matrix) arg1).mapVectors(o1);
                    iA1 = 0;
                    arg1 = null;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[iA1]);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    i4 = 1;
                    i5 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l5)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i3 = 2;
                    i5 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    i7 = 3;
                    i8 = Float.floatToRawIntBits(((float[]) o1)[i7]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l5), Double.longBitsToDouble(l8)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    iA1 = Float.floatToRawIntBits(((float[]) o1)[iA1]);
                    i4 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    i3 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i7]);
                    iA1 = Float.floatToRawIntBits(api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.cross(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                case 2:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;IILandroid/graphics/ColorFilter;)V */
    public static void draw(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i4 = 0, i5 = 0;
        o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootGroup;
        o2 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.IDENTITY_MATRIX;
        o0 = self;
        o3 = arg1;
        i4 = arg2;
        i5 = arg3;
        o6 = arg4;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) o0).drawGroupTree(o1, o2, o3, i4, i5, o6);
        return;
    }

    /** getAlpha()F */
    public static float getAlpha(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).getRootAlpha();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 0x437f0000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getRootAlpha()I */
    public static int getRootAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootAlpha;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootGroup;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o0).isStateful();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful = o0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mIsStateful;
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
            }
        }
    }

    /** onStateChanged([I)Z */
    public static int onStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootGroup;
        iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) o0).onStateChanged(arg1);
        return iA1;
    }

    /** setAlpha(F)V */
    public static void setAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = 0x437f0000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).setRootAlpha(bits1);
        return;
    }

    /** setRootAlpha(I)V */
    public static void setRootAlpha(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer) self).mRootAlpha = arg1;
        return;
    }
}
