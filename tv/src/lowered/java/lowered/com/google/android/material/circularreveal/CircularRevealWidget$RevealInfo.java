package lowered.com.google.android.material.circularreveal;

/** CircularRevealWidget.java (com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) */
public final class CircularRevealWidget$RevealInfo {
    public static final float INVALID_RADIUS = 0x1.fffffe0000000p+127f;
    public float centerX;
    public float centerY;
    public float radius;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(FFF)V */
    public static void initialize$2(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).centerX = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).centerY = Float.intBitsToFloat(bits2);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).radius = Float.intBitsToFloat(bits3);
        return;
    }

    /** <init>(Lcom/google/android/material/circularreveal/CircularRevealWidget$1;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).$init();
        return;
    }

    /** <init>(Lcom/google/android/material/circularreveal/CircularRevealWidget$RevealInfo;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).centerX);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).centerY);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).radius);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
        return;
    }

    /** isInvalid()Z */
    public static int isInvalid(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).radius);
                    i1 = 0x7f7fffff;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** set(FFF)V */
    public static void set(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).centerX = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).centerY = Float.intBitsToFloat(bits2);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).radius = Float.intBitsToFloat(bits3);
        return;
    }

    /** set(Lcom/google/android/material/circularreveal/CircularRevealWidget$RevealInfo;)V */
    public static void set$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).centerX);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).centerY);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) arg1).radius);
        ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) self).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
        return;
    }
}
