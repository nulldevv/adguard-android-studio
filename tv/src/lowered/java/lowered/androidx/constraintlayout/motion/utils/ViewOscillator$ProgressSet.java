package lowered.androidx.constraintlayout.motion.utils;

/** androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet */
public final class ViewOscillator$ProgressSet {
    public boolean mNoMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.utils.ViewOscillator) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet) self).mNoMethod = i0;
        return;
    }

    /** setProperty(Landroid/view/View;F)V */
    public static void setProperty(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unable to setProgress";
                    o1 = "ViewOscillator";
                    i2 = (arg1 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).get(Float.intBitsToFloat(bits2)));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(bits2));
                    block = 14; continue;
                case 2:
                    i2 = ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet) self).mNoMethod;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return;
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
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet) self).mNoMethod = i2;
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o2 == null) { block = 14; continue; }
                case 8:
                    try {
                        bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).get(Float.intBitsToFloat(bits2)));
                        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                        oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                        ((api.java.lang.reflect.Method) o2).invoke(arg1, oA2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 14; continue;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    arg1 = caughtError;
                    block = 13; continue;
                case 12:
                    api.io.sentry.android.core.w0.e(o1, o0, arg1);
                    block = 14; continue;
                case 13:
                    api.io.sentry.android.core.w0.e(o1, o0, arg1);
                case 14:
                    return;
            }
        }
    }
}
