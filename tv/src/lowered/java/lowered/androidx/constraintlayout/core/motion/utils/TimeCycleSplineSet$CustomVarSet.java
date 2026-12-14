package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet */
public final class TimeCycleSplineSet$CustomVarSet {
    public String mAttributeName;
    /** [F */
    public float[] mCache;
    /** Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar; */
    public Object mConstraintAttributeList;
    /** [F */
    public float[] mTempValues;
    /** Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$FloatArray; */
    public Object mWaveProperties;

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).$init();
        o0 = api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$FloatArray.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$FloatArray) o0).$init();
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mWaveProperties = o0;
        o0 = ",";
        arg1 = ((api.java.lang.String) arg1).split(o0);
        i0 = 1;
        arg1 = ((Object[]) arg1)[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mAttributeName = arg1;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList = arg2;
        return;
    }

    /** setPoint(IFFIF)V */
    public static void setPoint(Object self, int arg1, float arg2, float arg3, int arg4, float arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.RuntimeException.$allocate();
        oA2 = "don\'t call for custom attribute call setPoint(pos, ConstraintAttribute,...)";
        ((api.java.lang.RuntimeException) oA1).$init(oA2);
        throw (Throwable) oA1;
    }

    /** setPoint(ILandroidx/constraintlayout/core/motion/CustomVariable;FIF)V */
    public static void setPoint$2(Object self, int arg1, Object arg2, float arg3, int arg4, float arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList;
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o0).append(arg1, arg2);
        arg2 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mWaveProperties;
        i0 = 2;
        o0 = new float[i0];
        i1 = 0;
        o1 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits3);
        bits3 = 1;
        ((float[]) o0)[bits3] = Float.intBitsToFloat(bits5);
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$FloatArray) arg2).append(arg1, o0);
        arg1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape;
        arg1 = api.java.lang.Math.max(arg1, arg4);
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape = arg1;
        return;
    }

    /** setProperty(Landroidx/constraintlayout/core/motion/MotionWidget;FJLandroidx/constraintlayout/core/motion/utils/KeyCache;)Z */
    public static int setProperty(Object self, Object arg1, float arg2, long arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l2 = 0L, l5 = 0L, l8 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    l2 = arg3;
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCurveFit;
                    i5 = bits2;
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mTempValues;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o4).getPos$2(Double.longBitsToDouble(l5), o7);
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mTempValues;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i5 = i5 + -2;
                    i5 = Float.floatToRawIntBits(((float[]) o4)[i5]);
                    i6 = java.lang.reflect.Array.getLength(o4);
                    i7 = 1;
                    i6 = i6 - i7;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i6]);
                    l8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_time;
                    l8 = l2 - l8;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    if (i6 == 0) { block = 3; continue; }
                case 1:
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mAttributeName;
                    o12 = arg4;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCache) o12).getFloatValue(o1, o6, i11));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i6);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i10);
                case 3:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle);
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l8 = Double.doubleToRawLongBits((double) l8);
                    l14 = 4472406533629990549L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l14));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l14));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l8));
                    l8 = 4607182418800017408L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) % Double.longBitsToDouble(l8));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_time = l2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).calcWave(Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue = i11;
                    i3 = i11;
                case 4:
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mCache;
                    i8 = java.lang.reflect.Array.getLength(o6);
                    if (i3 >= i8) { block = 9; continue; }
                case 5:
                    i8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue;
                    o9 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mTempValues;
                    i9 = Float.floatToRawIntBits(((float[]) o9)[i3]);
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l14 = 0L;
                    i12 = bridge.Runtime.cmpl(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14));
                    if (i12 == 0) { block = 7; continue; }
                case 6:
                    i12 = i7;
                    block = 8; continue;
                case 7:
                    i12 = i11;
                case 8:
                    i8 = i8 | i12;
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue = i8;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i2));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i4));
                    ((float[]) o6)[i3] = Float.intBitsToFloat(i9);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mConstraintAttributeList;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o2).valueAt(i11);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o0).mCache;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).setInterpolatedValue(o1, o3);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i10));
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue = i7;
                case 11:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue;
                    return i1;
            }
        }
    }

    /** setup(I)V */
    public static void setup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o0).size();
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o1).valueAt(i2);
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).numberOfInterpolatedValues();
                    o3 = new double[i0];
                    i4 = i1 + 2;
                    o5 = new float[i4];
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mTempValues = o5;
                    o5 = new float[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mCache = o5;
                    i5 = 2;
                    o5 = new int[i5];
                    i6 = 1;
                    ((int[]) o5)[i6] = i4;
                    ((int[]) o5)[i2] = i0;
                    o4 = api.java.lang.Double.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o4, o5);
                    o4 = bridge.Runtime.cast(o4, double[][].class);
                    i5 = i2;
                case 1:
                    if (i5 >= i0) { block = 6; continue; }
                case 2:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList;
                    i7 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o7).keyAt(i5);
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mConstraintAttributeList;
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o8).valueAt(i5);
                    o9 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mWaveProperties;
                    o9 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$FloatArray) o9).valueAt(i5);
                    l10 = Double.doubleToRawLongBits((double) i7);
                    l12 = 4576918229304087675L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l12));
                    ((double[]) o3)[i5] = Double.longBitsToDouble(l10);
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mTempValues;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o8).getValuesToInterpolate(o7);
                    i7 = i2;
                case 3:
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) self).mTempValues;
                    i10 = java.lang.reflect.Array.getLength(o8);
                    if (i7 >= i10) { block = 5; continue; }
                case 4:
                    o10 = ((Object[]) o4)[i5];
                    i8 = Float.floatToRawIntBits(((float[]) o8)[i7]);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    ((double[]) o10)[i7] = Double.longBitsToDouble(l11);
                    i7 = i7 + 1;
                    block = 3; continue;
                case 5:
                    o7 = ((Object[]) o4)[i5];
                    i8 = Float.floatToRawIntBits(((float[]) o9)[i2]);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    ((double[]) o7)[i1] = Double.longBitsToDouble(l10);
                    i8 = i1 + 1;
                    i9 = Float.floatToRawIntBits(((float[]) o9)[i6]);
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    ((double[]) o7)[i8] = Double.longBitsToDouble(l9);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 6:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(arg1, o3, o4);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mCurveFit = oA1;
                    return;
            }
        }
    }
}
