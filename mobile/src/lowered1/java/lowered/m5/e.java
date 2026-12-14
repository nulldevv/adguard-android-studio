package lowered.m5;

/** m5.e */
public final class e {

    /** <init>(FF)V */
    public static void initialize(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
        ((api.m5.a) self).$init(oA1, oA2);
        return;
    }

    /** <init>(FI)V */
    public static void initialize$2(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        arg2 = Float.floatToRawIntBits((float) arg2);
        ((api.m5.e) self).$init(Float.intBitsToFloat(bits1), Float.intBitsToFloat(arg2));
        return;
    }

    /** <init>(IF)V */
    public static void initialize$3(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.m5.e) self).$init(Float.intBitsToFloat(arg1), Float.intBitsToFloat(bits2));
        return;
    }

    /** <init>(II)V */
    public static void initialize$4(Object self, int arg1, int arg2) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg2 = Float.floatToRawIntBits((float) arg2);
        ((api.m5.e) self).$init(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
        return;
    }
}
