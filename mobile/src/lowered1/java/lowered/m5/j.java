package lowered.m5;

/** m5.j */
public final class j {

    /** <init>(JD)V */
    public static void initialize(Object self, long arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        int iA3 = 0;
        iA3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits2));
        ((api.m5.j) self).$init(arg1, Float.intBitsToFloat(iA3));
        return;
    }

    /** <init>(JF)V */
    public static void initialize$2(Object self, long arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
        ((api.m5.a) self).$init(oA1, oA2);
        return;
    }
}
