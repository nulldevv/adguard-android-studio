package lowered.androidx.core.view.animation;

/** androidx.core.view.animation.PathInterpolatorApi14 */
public final class PathInterpolatorApi14 {
    public static final float PRECISION = 0x1.0624de0000000p-9f;
    /** [F */
    public float[] mX;
    /** [F */
    public float[] mY;

    /** <init>(FF)V */
    public static void initialize(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        oA1 = api.androidx.core.view.animation.PathInterpolatorApi14.createQuad(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        ((api.androidx.core.view.animation.PathInterpolatorApi14) self).$init(oA1);
        return;
    }

    /** <init>(FFFF)V */
    public static void initialize$2(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA1 = null;
        oA1 = api.androidx.core.view.animation.PathInterpolatorApi14.createCubic(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
        ((api.androidx.core.view.animation.PathInterpolatorApi14) self).$init(oA1);
        return;
    }

    /** <init>(Landroid/graphics/Path;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.PathMeasure.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.PathMeasure) o0).$init(arg1, i1);
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o0).getLength());
                    i2 = 0x3b03126f;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = i2 + 1;
                    o4 = new float[i3];
                    ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mX = o4;
                    o4 = new float[i3];
                    ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mY = o4;
                    i4 = 2;
                    o4 = new float[i4];
                    i5 = i1;
                case 1:
                    if (i5 >= i3) { block = 3; continue; }
                case 2:
                    i6 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(iA1));
                    i7 = Float.floatToRawIntBits((float) i2);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i6), o4, o7);
                    o6 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mX;
                    i7 = Float.floatToRawIntBits(((float[]) o4)[i1]);
                    ((float[]) o6)[i5] = Float.intBitsToFloat(i7);
                    o6 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mY;
                    i7 = 1;
                    i7 = Float.floatToRawIntBits(((float[]) o4)[i7]);
                    ((float[]) o6)[i5] = Float.intBitsToFloat(i7);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** createCubic(FFFF)Landroid/graphics/Path; */
    public static Object createCubic(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o7).$init();
        i0 = 0;
        o0 = null;
        ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        i5 = 0x3f800000;
        i6 = 0x3f800000;
        o0 = o7;
        i1 = bits0;
        i2 = bits1;
        i3 = bits2;
        i4 = bits3;
        ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        return o7;
    }

    /** createQuad(FF)Landroid/graphics/Path; */
    public static Object createQuad(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.android.graphics.Path) o0).moveTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
        i1 = 0x3f800000;
        ((api.android.graphics.Path) o0).quadTo(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
        return o0;
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    o1 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mX;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 1;
                    i1 = i1 - i2;
                    i3 = 0;
                    o3 = null;
                case 5:
                    i4 = i1 - i3;
                    if (i4 <= i2) { block = 9; continue; }
                case 6:
                    i4 = i3 + i1;
                    i4 = i4 / 2;
                    o5 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mX;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i4]);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i5));
                    if (i5 >= 0) { block = 8; continue; }
                case 7:
                    i1 = i4;
                    block = 5; continue;
                case 8:
                    i3 = i4;
                    block = 5; continue;
                case 9:
                    o2 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mX;
                    i4 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mY;
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i3]);
                    return Float.intBitsToFloat(bits1);
                case 11:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i4));
                    o0 = ((api.androidx.core.view.animation.PathInterpolatorApi14) self).mY;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i3]);
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i2);
            }
        }
    }
}
