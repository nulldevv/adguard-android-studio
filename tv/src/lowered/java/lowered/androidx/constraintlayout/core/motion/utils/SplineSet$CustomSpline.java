package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline */
public final class SplineSet$CustomSpline {
    public String mAttributeName;
    /** Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar; */
    public Object mConstraintAttributeList;
    /** [F */
    public float[] mTempValues;

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).$init();
        o0 = ",";
        arg1 = ((api.java.lang.String) arg1).split(o0);
        i0 = 1;
        arg1 = ((Object[]) arg1)[i0];
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mAttributeName = arg1;
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList = arg2;
        return;
    }

    /** setPoint(IF)V */
    public static void setPoint(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.RuntimeException.$allocate();
        oA2 = "don\'t call for custom attribute call setPoint(pos, ConstraintAttribute)";
        ((api.java.lang.RuntimeException) oA1).$init(oA2);
        throw (Throwable) oA1;
    }

    /** setPoint(ILandroidx/constraintlayout/core/motion/CustomVariable;)V */
    public static void setPoint$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o0).append(arg1, arg2);
        return;
    }

    /** setProperty(Landroidx/constraintlayout/core/motion/MotionWidget;F)V */
    public static void setProperty(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int i0 = 0;
        long l1 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit;
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mTempValues;
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos$2(Double.longBitsToDouble(l1), oA2);
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
        i0 = 0;
        o0 = null;
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) oA2).valueAt(i0);
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mTempValues;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) oA2).setInterpolatedValue(arg1, o0);
        return;
    }

    /** setProperty(Landroidx/constraintlayout/core/motion/utils/TypedValues;F)V */
    public static void setProperty$2(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.MotionWidget.class);
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).setProperty(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** setup(I)V */
    public static void setup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l7 = 0L, l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o0).size();
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o1).valueAt(i2);
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).numberOfInterpolatedValues();
                    o3 = new double[i0];
                    o4 = new float[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mTempValues = o4;
                    i4 = 2;
                    o4 = new int[i4];
                    i5 = 1;
                    ((int[]) o4)[i5] = i1;
                    ((int[]) o4)[i2] = i0;
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o4);
                    o1 = bridge.Runtime.cast(o1, double[][].class);
                    i4 = i2;
                case 1:
                    if (i4 >= i0) { block = 6; continue; }
                case 2:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o5).keyAt(i4);
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mConstraintAttributeList;
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o6).valueAt(i4);
                    l7 = Double.doubleToRawLongBits((double) i5);
                    l9 = 4576918229304087675L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
                    ((double[]) o3)[i4] = Double.longBitsToDouble(l7);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mTempValues;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o6).getValuesToInterpolate(o5);
                    i5 = i2;
                case 3:
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) self).mTempValues;
                    i7 = java.lang.reflect.Array.getLength(o6);
                    if (i5 >= i7) { block = 5; continue; }
                case 4:
                    o7 = ((Object[]) o1)[i4];
                    i6 = Float.floatToRawIntBits(((float[]) o6)[i5]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    ((double[]) o7)[i5] = Double.longBitsToDouble(l8);
                    i5 = i5 + 1;
                    block = 3; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 6:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(arg1, o3, o1);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit = oA1;
                    return;
            }
        }
    }
}
