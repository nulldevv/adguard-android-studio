package lowered.androidx.constraintlayout.core.motion.utils;

/** KeyCycleOscillator.java (androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) */
public final class KeyCycleOscillator {
    public static final String TAG = "KeyCycleOscillator";
    /** Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object mCurveFit;
    /** Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator$CycleOscillator; */
    public Object mCycleOscillator;
    public String mType;
    public int mVariesBy;
    /** Ljava/util/ArrayList; */
    public Object mWavePoints;
    public int mWaveShape;
    public String mWaveString;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mWaveShape = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mWaveString = o1;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mVariesBy = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mWavePoints = o0;
        return;
    }

    /** makeWidgetCycle(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/KeyCycleOscillator; */
    public static Object makeWidgetCycle(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pathRotate";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet) o0).$init(arg1);
                    return o0;
                case 2:
                    o0 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CoreSpline.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CoreSpline) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** get(F)F */
    public static float get(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mCycleOscillator;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) o0).getValues(Float.intBitsToFloat(bits1)));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** getCurveFit()Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public static Object getCurveFit(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mCurveFit;
        return o0;
    }

    /** getSlope(F)F */
    public static float getSlope(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mCycleOscillator;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) o0).getSlope(Float.intBitsToFloat(bits1)));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** setCustom(Ljava/lang/Object;)V */
    public static void setCustom(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setPoint(IILjava/lang/String;IFFFF)V */
    public static void setPoint(Object self, int arg1, int arg2, Object arg3, int arg4, float arg5, float arg6, float arg7, float arg8) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg4;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWavePoints;
                    o9 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint.$allocate();
                    o3 = o9;
                    i4 = arg1;
                    i5 = bits5;
                    i6 = bits6;
                    i7 = bits7;
                    i8 = bits8;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o3).$init(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    ((api.java.util.ArrayList) o2).add(o9);
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mVariesBy = i1;
                case 2:
                    i1 = arg2;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveShape = i1;
                    o1 = arg3;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveString = o1;
                    return;
            }
        }
    }

    /** setPoint(IILjava/lang/String;IFFFFLjava/lang/Object;)V */
    public static void setPoint$2(Object self, int arg1, int arg2, Object arg3, int arg4, float arg5, float arg6, float arg7, float arg8, Object arg9) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg4;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWavePoints;
                    o9 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint.$allocate();
                    o3 = o9;
                    i4 = arg1;
                    i5 = bits5;
                    i6 = bits6;
                    i7 = bits7;
                    i8 = bits8;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o3).$init(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    ((api.java.util.ArrayList) o2).add(o9);
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mVariesBy = i1;
                case 2:
                    i1 = arg2;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveShape = i1;
                    o1 = arg9;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).setCustom(o1);
                    o1 = arg3;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveString = o1;
                    return;
            }
        }
    }

    /** setProperty(Landroidx/constraintlayout/core/motion/MotionWidget;F)V */
    public static void setProperty(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mType = arg1;
        return;
    }

    /** setup(F)V */
    public static void setup(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o16 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l3 = 0L, l8 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWavePoints;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWavePoints;
                    o3 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1) o3).$init(o0);
                    api.java.util.Collections.sort(o2, o3);
                    o2 = new double[i1];
                    i3 = 2;
                    o4 = new int[i3];
                    i5 = 1;
                    i6 = 3;
                    ((int[]) o4)[i5] = i6;
                    i6 = 0;
                    o6 = null;
                    ((int[]) o4)[i6] = i1;
                    o7 = api.java.lang.Double.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o7, o4);
                    o4 = bridge.Runtime.cast(o4, double[][].class);
                    o7 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator.$allocate();
                    i8 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveShape;
                    o9 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWaveString;
                    i10 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mVariesBy;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) o7).$init(i8, o9, i10, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mCycleOscillator = o7;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mWavePoints;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i14 = i6;
                case 3:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint.class);
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o7).mPeriod);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l11 = 4576918229304087675L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l11));
                    ((double[]) o2)[i14] = Double.longBitsToDouble(l8);
                    o8 = ((Object[]) o4)[i14];
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o7).mValue);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    ((double[]) o8)[i6] = Double.longBitsToDouble(l11);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o7).mOffset);
                    o16 = o4;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    ((double[]) o8)[i5] = Double.longBitsToDouble(l3);
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o7).mPhase);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    i15 = 2;
                    ((double[]) o8)[i15] = Double.longBitsToDouble(l3);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mCycleOscillator;
                    i9 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o7).mPosition;
                    o7 = o3;
                    i8 = i14;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) o7).setPoint(i8, i9, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13));
                    i14 = i14 + i5;
                    i3 = i15;
                    o4 = o16;
                    block = 3; continue;
                case 5:
                    o16 = o4;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mCycleOscillator;
                    i3 = bits1;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) o1).setup(Float.intBitsToFloat(i3));
                    o1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i6, o2, o4);
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o0).mCurveFit = o1;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mType;
                    o1 = api.java.text.DecimalFormat.$allocate();
                    o2 = "##.##";
                    ((api.java.text.DecimalFormat) o1).$init(o2);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mWavePoints;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "[";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o3).mPosition;
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o0 = " , ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$WavePoint) o3).mValue);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    o0 = ((api.java.text.NumberFormat) o1).format(Double.longBitsToDouble(l5));
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "] ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** variesByPath()Z */
    public static int variesByPath(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).mVariesBy;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }
}
