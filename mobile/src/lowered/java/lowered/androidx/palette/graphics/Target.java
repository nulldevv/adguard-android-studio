package lowered.androidx.palette.graphics;

/** androidx.palette.graphics.Target */
public final class Target {
    /** Landroidx/palette/graphics/Target; */
    public static Object DARK_MUTED;
    /** Landroidx/palette/graphics/Target; */
    public static Object DARK_VIBRANT;
    public static final int INDEX_MAX = 2;
    public static final int INDEX_MIN = 0;
    public static final int INDEX_TARGET = 1;
    public static final int INDEX_WEIGHT_LUMA = 1;
    public static final int INDEX_WEIGHT_POP = 2;
    public static final int INDEX_WEIGHT_SAT = 0;
    /** Landroidx/palette/graphics/Target; */
    public static Object LIGHT_MUTED;
    /** Landroidx/palette/graphics/Target; */
    public static Object LIGHT_VIBRANT;
    public static final float MAX_DARK_LUMA = 0x1.cccccc0000000p-2f;
    public static final float MAX_MUTED_SATURATION = 0x1.99999a0000000p-2f;
    public static final float MAX_NORMAL_LUMA = 0x1.6666660000000p-1f;
    public static final float MIN_LIGHT_LUMA = 0x1.19999a0000000p-1f;
    public static final float MIN_NORMAL_LUMA = 0x1.3333340000000p-2f;
    public static final float MIN_VIBRANT_SATURATION = 0x1.6666660000000p-2f;
    /** Landroidx/palette/graphics/Target; */
    public static Object MUTED;
    public static final float TARGET_DARK_LUMA = 0x1.0a3d700000000p-2f;
    public static final float TARGET_LIGHT_LUMA = 0x1.7ae1480000000p-1f;
    public static final float TARGET_MUTED_SATURATION = 0x1.3333340000000p-2f;
    public static final float TARGET_NORMAL_LUMA = 0x1.0000000000000p-1f;
    public static final float TARGET_VIBRANT_SATURATION = 0x1.0000000000000p+0f;
    /** Landroidx/palette/graphics/Target; */
    public static Object VIBRANT;
    public static final float WEIGHT_LUMA = 0x1.0a3d700000000p-1f;
    public static final float WEIGHT_POPULATION = 0x1.eb851e0000000p-3f;
    public static final float WEIGHT_SATURATION = 0x1.eb851e0000000p-3f;
    public boolean mIsExclusive;
    /** [F */
    public float[] mLightnessTargets;
    /** [F */
    public float[] mSaturationTargets;
    /** [F */
    public float[] mWeights;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.LIGHT_VIBRANT = o0;
        api.androidx.palette.graphics.Target.setDefaultLightLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultVibrantSaturationValues(o0);
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.VIBRANT = o0;
        api.androidx.palette.graphics.Target.setDefaultNormalLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultVibrantSaturationValues(o0);
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.DARK_VIBRANT = o0;
        api.androidx.palette.graphics.Target.setDefaultDarkLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultVibrantSaturationValues(o0);
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.LIGHT_MUTED = o0;
        api.androidx.palette.graphics.Target.setDefaultLightLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultMutedSaturationValues(o0);
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.MUTED = o0;
        api.androidx.palette.graphics.Target.setDefaultNormalLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultMutedSaturationValues(o0);
        o0 = api.androidx.palette.graphics.Target.$allocate();
        ((api.androidx.palette.graphics.Target) o0).$init();
        api.androidx.palette.graphics.Target.DARK_MUTED = o0;
        api.androidx.palette.graphics.Target.setDefaultDarkLightnessValues(o0);
        api.androidx.palette.graphics.Target.setDefaultMutedSaturationValues(o0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 3;
        o1 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mSaturationTargets = o1;
        o2 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mLightnessTargets = o2;
        o0 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mWeights = o0;
        i0 = 1;
        ((api.androidx.palette.graphics.Target) self).mIsExclusive = i0;
        api.androidx.palette.graphics.Target.setTargetDefaultValues(o1);
        api.androidx.palette.graphics.Target.setTargetDefaultValues(o2);
        ((api.androidx.palette.graphics.Target) self).setDefaultWeights();
        return;
    }

    /** <init>(Landroidx/palette/graphics/Target;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 3;
        o1 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mSaturationTargets = o1;
        o2 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mLightnessTargets = o2;
        o0 = new float[i0];
        ((api.androidx.palette.graphics.Target) self).mWeights = o0;
        i3 = 1;
        ((api.androidx.palette.graphics.Target) self).mIsExclusive = i3;
        o3 = ((api.androidx.palette.graphics.Target) arg1).mSaturationTargets;
        i4 = java.lang.reflect.Array.getLength(o1);
        i5 = 0;
        o5 = null;
        api.java.lang.System.arraycopy(o3, i5, o1, i5, i4);
        o1 = ((api.androidx.palette.graphics.Target) arg1).mLightnessTargets;
        i3 = java.lang.reflect.Array.getLength(o2);
        api.java.lang.System.arraycopy(o1, i5, o2, i5, i3);
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mWeights;
        i1 = java.lang.reflect.Array.getLength(o0);
        api.java.lang.System.arraycopy(arg1, i5, o0, i5, i1);
        return;
    }

    /** setDefaultDarkLightnessValues(Landroidx/palette/graphics/Target;)V */
    public static void setDefaultDarkLightnessValues(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mLightnessTargets;
        i0 = 1;
        i1 = 0x3e851eb8;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 2;
        i1 = 0x3ee66666;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** setDefaultLightLightnessValues(Landroidx/palette/graphics/Target;)V */
    public static void setDefaultLightLightnessValues(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mLightnessTargets;
        i0 = 0;
        o0 = null;
        i1 = 0x3f0ccccd;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 1;
        i1 = 0x3f3d70a4;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** setDefaultMutedSaturationValues(Landroidx/palette/graphics/Target;)V */
    public static void setDefaultMutedSaturationValues(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mSaturationTargets;
        i0 = 1;
        i1 = 0x3e99999a;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 2;
        i1 = 0x3ecccccd;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** setDefaultNormalLightnessValues(Landroidx/palette/graphics/Target;)V */
    public static void setDefaultNormalLightnessValues(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mLightnessTargets;
        i0 = 0;
        o0 = null;
        i1 = 0x3e99999a;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 1;
        i1 = 0x3f000000;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 2;
        i1 = 0x3f333333;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** setDefaultVibrantSaturationValues(Landroidx/palette/graphics/Target;)V */
    public static void setDefaultVibrantSaturationValues(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.palette.graphics.Target) arg1).mSaturationTargets;
        i0 = 0;
        o0 = null;
        i1 = 0x3eb33333;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 1;
        i1 = 0x3f800000;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** setDefaultWeights()V */
    public static void setDefaultWeights(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
        i1 = 0;
        o1 = null;
        i2 = 0x3e75c28f;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i1 = 1;
        i3 = 0x3f051eb8;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i3);
        i1 = 2;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        return;
    }

    /** setTargetDefaultValues([F)V */
    public static void setTargetDefaultValues(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 1;
        i1 = 0x3f000000;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        i0 = 2;
        i1 = 0x3f800000;
        ((float[]) arg1)[i0] = Float.intBitsToFloat(i1);
        return;
    }

    /** getLightnessWeight()F */
    public static float getLightnessWeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
        i1 = 1;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getMaximumLightness()F */
    public static float getMaximumLightness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mLightnessTargets;
        i1 = 2;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getMaximumSaturation()F */
    public static float getMaximumSaturation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mSaturationTargets;
        i1 = 2;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getMinimumLightness()F */
    public static float getMinimumLightness(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mLightnessTargets;
        i1 = 0;
        o1 = null;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getMinimumSaturation()F */
    public static float getMinimumSaturation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mSaturationTargets;
        i1 = 0;
        o1 = null;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getPopulationWeight()F */
    public static float getPopulationWeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
        i1 = 2;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getSaturationWeight()F */
    public static float getSaturationWeight(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
        i1 = 0;
        o1 = null;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getTargetLightness()F */
    public static float getTargetLightness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mLightnessTargets;
        i1 = 1;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** getTargetSaturation()F */
    public static float getTargetSaturation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.palette.graphics.Target) self).mSaturationTargets;
        i1 = 1;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        return Float.intBitsToFloat(i0);
    }

    /** isExclusive()Z */
    public static int isExclusive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.palette.graphics.Target) self).mIsExclusive;
        return i0;
    }

    /** normalizeWeights()V */
    public static void normalizeWeights(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i4 = i1;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 5; continue; }
                case 2:
                    o5 = ((api.androidx.palette.graphics.Target) self).mWeights;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i3]);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i6 <= 0) { block = 4; continue; }
                case 3:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    o0 = ((api.androidx.palette.graphics.Target) self).mWeights;
                    i0 = java.lang.reflect.Array.getLength(o0);
                case 7:
                    if (i2 >= i0) { block = 11; continue; }
                case 8:
                    o3 = ((api.androidx.palette.graphics.Target) self).mWeights;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i2]);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i6 <= 0) { block = 10; continue; }
                case 9:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i5);
                case 10:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 11:
                    return;
            }
        }
    }
}
