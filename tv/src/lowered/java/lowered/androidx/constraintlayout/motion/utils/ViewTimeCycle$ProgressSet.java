package lowered.androidx.constraintlayout.motion.utils;

/** androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet */
public final class ViewTimeCycle$ProgressSet {
    public boolean mNoMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet) self).mNoMethod = i0;
        return;
    }

    /** setProperty(Landroid/view/View;FJLandroidx/constraintlayout/core/motion/utils/KeyCache;)Z */
    public static int setProperty(Object self, Object arg1, float arg2, long arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA2 = null;
        int i2 = 0, i4 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unable to setProgress";
                    o1 = "ViewTimeCycle";
                    i2 = (arg1 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    o1 = self;
                    i2 = bits2;
                    l3 = arg3;
                    o5 = arg1;
                    o6 = arg4;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.utils.ViewTimeCycle) o1).get(Float.intBitsToFloat(i2), l3, o5, o6));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setProgress(Float.intBitsToFloat(iA1));
                    block = 15; continue;
                case 2:
                    i2 = ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet) self).mNoMethod;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    try {
                        o2 = ((api.java.lang.Object) arg1).$getClass();
                        o3 = "setProgress";
                        o4 = api.java.lang.Float.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o2).getMethod(o3, o4);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 1;
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$ProgressSet) self).mNoMethod = i2;
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o2 == null) { block = 15; continue; }
                case 8:
                    o3 = self;
                    i4 = bits2;
                    l5 = arg3;
                    o7 = arg1;
                    o8 = arg4;
                case 9:
                    try {
                        bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.utils.ViewTimeCycle) o3).get(Float.intBitsToFloat(i4), l5, o7, o8));
                        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                        oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                        ((api.java.lang.reflect.Method) o2).invoke(arg1, oA2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 15; continue;
                case 11:
                    arg1 = caughtError;
                    block = 13; continue;
                case 12:
                    arg1 = caughtError;
                    block = 14; continue;
                case 13:
                    api.io.sentry.android.core.w0.e(o1, o0, arg1);
                    block = 15; continue;
                case 14:
                    api.io.sentry.android.core.w0.e(o1, o0, arg1);
                case 15:
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mContinue;
                    return iA1;
            }
        }
    }
}
