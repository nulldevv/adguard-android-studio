package lowered.com.google.android.material.transition.platform;

/** FitModeEvaluators.java (com.google.android.material.transition.platform.FitModeEvaluators) */
public final class FitModeEvaluators {
    /** Lcom/google/android/material/transition/platform/FitModeEvaluator; */
    public static Object HEIGHT;
    /** Lcom/google/android/material/transition/platform/FitModeEvaluator; */
    public static Object WIDTH;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.FitModeEvaluators$1.$allocate();
        ((api.com.google.android.material.transition.platform.FitModeEvaluators$1) o0).$init();
        api.com.google.android.material.transition.platform.FitModeEvaluators.WIDTH = o0;
        o0 = api.com.google.android.material.transition.platform.FitModeEvaluators$2.$allocate();
        ((api.com.google.android.material.transition.platform.FitModeEvaluators$2) o0).$init();
        api.com.google.android.material.transition.platform.FitModeEvaluators.HEIGHT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** get(IZLandroid/graphics/RectF;Landroid/graphics/RectF;)Lcom/google/android/material/transition/platform/FitModeEvaluator; */
    public static Object get(int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    arg2 = 1;
                    if (arg1 == arg2) { block = 5; continue; }
                case 2:
                    arg2 = 2;
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    oA0 = api.com.google.android.material.transition.platform.FitModeEvaluators.HEIGHT;
                    return oA0;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Invalid fit mode: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 5:
                    oA0 = api.com.google.android.material.transition.platform.FitModeEvaluators.WIDTH;
                    return oA0;
                case 6:
                    arg1 = api.com.google.android.material.transition.platform.FitModeEvaluators.shouldAutoFitToWidth(arg2, arg3, arg4);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    oA0 = api.com.google.android.material.transition.platform.FitModeEvaluators.WIDTH;
                    block = 9; continue;
                case 8:
                    oA0 = api.com.google.android.material.transition.platform.FitModeEvaluators.HEIGHT;
                case 9:
                    return oA0;
            }
        }
    }

    /** shouldAutoFitToWidth(ZLandroid/graphics/RectF;Landroid/graphics/RectF;)Z */
    public static int shouldAutoFitToWidth(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).width());
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).height());
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).width());
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).height());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i0 = 0;
                    o0 = null;
                    i3 = 1;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    if (arg1 < 0) { block = 5; continue; }
                case 2:
                    i0 = i3;
                    block = 5; continue;
                case 3:
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA2));
                    if (arg1 < 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i0;
            }
        }
    }
}
