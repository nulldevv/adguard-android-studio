package lowered.com.google.android.material.shape;

/** AdjustedCornerSize.java (com.google.android.material.shape.AdjustedCornerSize) */
public final class AdjustedCornerSize {
    public float adjustment;
    /** Lcom/google/android/material/shape/CornerSize; */
    public Object other;

    /** <init>(FLcom/google/android/material/shape/CornerSize;)V */
    public static void initialize(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                case 1:
                    i0 = (arg2 instanceof api.com.google.android.material.shape.AdjustedCornerSize ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.shape.AdjustedCornerSize.class);
                    arg2 = ((api.com.google.android.material.shape.AdjustedCornerSize) arg2).other;
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.AdjustedCornerSize.class);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.AdjustedCornerSize) o0).adjustment);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    block = 1; continue;
                case 3:
                    ((api.com.google.android.material.shape.AdjustedCornerSize) self).other = arg2;
                    ((api.com.google.android.material.shape.AdjustedCornerSize) self).adjustment = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.android.material.shape.AdjustedCornerSize ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.shape.AdjustedCornerSize.class);
                    o1 = ((api.com.google.android.material.shape.AdjustedCornerSize) self).other;
                    o3 = ((api.com.google.android.material.shape.AdjustedCornerSize) arg1).other;
                    i1 = ((api.java.lang.Object) o1).$equals(o3);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.AdjustedCornerSize) self).adjustment);
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.AdjustedCornerSize) arg1).adjustment);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** getCornerSize(Landroid/graphics/RectF;)F */
    public static float getCornerSize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.com.google.android.material.shape.AdjustedCornerSize) self).other;
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(arg1));
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.AdjustedCornerSize) self).adjustment);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
        i0 = 0;
        o0 = null;
        iA1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1)));
        return Float.intBitsToFloat(iA1);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.shape.AdjustedCornerSize) self).other;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.AdjustedCornerSize) self).adjustment);
        o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i0 = api.java.util.Arrays.$hashCode(o0);
        return i0;
    }
}
