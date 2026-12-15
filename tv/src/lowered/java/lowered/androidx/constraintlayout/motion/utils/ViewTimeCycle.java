package lowered.androidx.constraintlayout.motion.utils;

/** ViewTimeCycle.java (androidx.constraintlayout.motion.utils.ViewTimeCycle) */
public abstract class ViewTimeCycle {
    public static final String TAG = "ViewTimeCycle";

    /** setProperty(Landroid/view/View;FJLandroidx/constraintlayout/core/motion/utils/KeyCache;)Z */
    public abstract boolean setProperty(Object arg1, float arg2, long arg3, Object arg4);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).$init();
        return;
    }

    /** makeCustomSpline(Ljava/lang/String;Landroid/util/SparseArray;)Landroidx/constraintlayout/motion/utils/ViewTimeCycle; */
    public static Object makeCustomSpline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$CustomSet.$allocate();
        ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$CustomSet) o0).$init(arg1, arg2);
        return o0;
    }

    /** makeSpline(Ljava/lang/String;J)Landroidx/constraintlayout/motion/utils/ViewTimeCycle; */
    public static Object makeSpline(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1249320806: block = 35; continue;
                        case -1249320805: block = 32; continue;
                        case -1225497657: block = 29; continue;
                        case -1225497656: block = 26; continue;
                        case -1225497655: block = 23; continue;
                        case -1001078227: block = 20; continue;
                        case -908189618: block = 17; continue;
                        case -908189617: block = 14; continue;
                        case -40300674: block = 11; continue;
                        case -4379043: block = 8; continue;
                        case 37232917: block = 5; continue;
                        case 92909918: block = 2; continue;
                    }
                case 1:
                    block = 38; continue;
                case 2:
                    o0 = "alpha";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 38; continue;
                case 4:
                    i1 = 11;
                    block = 38; continue;
                case 5:
                    o0 = "transitionPathRotate";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 38; continue;
                case 7:
                    i1 = 10;
                    block = 38; continue;
                case 8:
                    o0 = "elevation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 38; continue;
                case 10:
                    i1 = 9;
                    block = 38; continue;
                case 11:
                    o0 = "rotation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 38; continue;
                case 13:
                    i1 = 8;
                    block = 38; continue;
                case 14:
                    o0 = "scaleY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 38; continue;
                case 16:
                    i1 = 7;
                    block = 38; continue;
                case 17:
                    o0 = "scaleX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 38; continue;
                case 19:
                    i1 = 6;
                    block = 38; continue;
                case 20:
                    o0 = "progress";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 38; continue;
                case 22:
                    i1 = 5;
                    block = 38; continue;
                case 23:
                    o0 = "translationZ";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    block = 38; continue;
                case 25:
                    i1 = 4;
                    block = 38; continue;
                case 26:
                    o0 = "translationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 28; continue; }
                case 27:
                    block = 38; continue;
                case 28:
                    i1 = 3;
                    block = 38; continue;
                case 29:
                    o0 = "translationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    block = 38; continue;
                case 31:
                    i1 = 2;
                    block = 38; continue;
                case 32:
                    o0 = "rotationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 34; continue; }
                case 33:
                    block = 38; continue;
                case 34:
                    i1 = 1;
                    block = 38; continue;
                case 35:
                    o0 = "rotationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    i1 = 0;
                    o1 = null;
                case 38:
                    switch (i1) {
                        case 0: block = 51; continue;
                        case 1: block = 50; continue;
                        case 2: block = 49; continue;
                        case 3: block = 48; continue;
                        case 4: block = 47; continue;
                        case 5: block = 46; continue;
                        case 6: block = 45; continue;
                        case 7: block = 44; continue;
                        case 8: block = 43; continue;
                        case 9: block = 42; continue;
                        case 10: block = 41; continue;
                        case 11: block = 40; continue;
                    }
                case 39:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 40:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$AlphaSet) arg1).$init();
                    block = 52; continue;
                case 41:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$PathRotate.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$PathRotate) arg1).$init();
                    block = 52; continue;
                case 42:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ElevationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ElevationSet) arg1).$init();
                    block = 52; continue;
                case 43:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationSet) arg1).$init();
                    block = 52; continue;
                case 44:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ScaleYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ScaleYset) arg1).$init();
                    block = 52; continue;
                case 45:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ScaleXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ScaleXset) arg1).$init();
                    block = 52; continue;
                case 46:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet) arg1).$init();
                    block = 52; continue;
                case 47:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationZset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationZset) arg1).$init();
                    block = 52; continue;
                case 48:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationYset) arg1).$init();
                    block = 52; continue;
                case 49:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$TranslationXset) arg1).$init();
                    block = 52; continue;
                case 50:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationYset) arg1).$init();
                    block = 52; continue;
                case 51:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$RotationXset) arg1).$init();
                case 52:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) arg1).setStartTime(arg2);
                    return arg1;
            }
        }
    }

    /** get(FJLandroid/view/View;Landroidx/constraintlayout/core/motion/utils/KeyCache;)F */
    public static float get(Object self, float arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l1 = 0L, l5 = 0L, l6 = 0L, l12 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCurveFit;
                    i6 = bits1;
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCache;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o5).getPos$2(Double.longBitsToDouble(l6), o8);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCache;
                    i6 = 1;
                    i7 = Float.floatToRawIntBits(((float[]) o5)[i6]);
                    i8 = 0;
                    o8 = null;
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    i10 = 2;
                    i11 = 0;
                    o11 = null;
                    if (i9 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue = i11;
                    i1 = Float.floatToRawIntBits(((float[]) o5)[i10]);
                    return Float.intBitsToFloat(i1);
                case 2:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mType;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCache) o4).getFloatValue(o3, o5, i11));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i5);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i8);
                case 5:
                    l12 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_time;
                    l12 = l1 - l12;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle);
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l12 = Double.doubleToRawLongBits((double) l12);
                    l16 = 4472406533629990549L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l16));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l6));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l12));
                    l5 = 4607182418800017408L;
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) % Double.longBitsToDouble(l5));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle = Float.intBitsToFloat(i5);
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mType;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCache) o4).setFloatValue(o3, o6, i11, Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_time = l1;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCache;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i11]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).last_cycle);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).calcWave(Float.intBitsToFloat(i2)));
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mCache;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i10]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i8));
                    if (i1 != 0) { block = 9; continue; }
                case 6:
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = i11;
                    block = 10; continue;
                case 9:
                    i6 = 1;
                case 10:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o0).mContinue = i6;
                    return Float.intBitsToFloat(i2);
            }
        }
    }
}
