package lowered.z5;

/** ErrorCorrectionLevel.java (z5.a) */
public final class ErrorCorrectionLevel {
    /** [Lz5/a; */
    public static Object[] $VALUES;
    /** [Lz5/a; */
    public static Object[] FOR_BITS;
    /** Lz5/a; */
    public static Object H;
    /** Lz5/a; */
    public static Object L;
    /** Lz5/a; */
    public static Object M;
    /** Lz5/a; */
    public static Object Q;
    public int bits;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.z5.ErrorCorrectionLevel.$allocate();
        o1 = "L";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.z5.ErrorCorrectionLevel) o0).$init(o1, i2, i3);
        api.z5.ErrorCorrectionLevel.L = o0;
        o1 = api.z5.ErrorCorrectionLevel.$allocate();
        o4 = "M";
        ((api.z5.ErrorCorrectionLevel) o1).$init(o4, i3, i2);
        api.z5.ErrorCorrectionLevel.M = o1;
        o2 = api.z5.ErrorCorrectionLevel.$allocate();
        o3 = "Q";
        i4 = 2;
        i5 = 3;
        ((api.z5.ErrorCorrectionLevel) o2).$init(o3, i4, i5);
        api.z5.ErrorCorrectionLevel.Q = o2;
        o3 = api.z5.ErrorCorrectionLevel.$allocate();
        o6 = "H";
        ((api.z5.ErrorCorrectionLevel) o3).$init(o6, i5, i4);
        api.z5.ErrorCorrectionLevel.H = o3;
        o4 = new api.z5.ErrorCorrectionLevel[] {(api.z5.ErrorCorrectionLevel) o0, (api.z5.ErrorCorrectionLevel) o1, (api.z5.ErrorCorrectionLevel) o2, (api.z5.ErrorCorrectionLevel) o3};
        api.z5.ErrorCorrectionLevel.$VALUES = o4;
        o0 = new api.z5.ErrorCorrectionLevel[] {(api.z5.ErrorCorrectionLevel) o1, (api.z5.ErrorCorrectionLevel) o0, (api.z5.ErrorCorrectionLevel) o3, (api.z5.ErrorCorrectionLevel) o2};
        api.z5.ErrorCorrectionLevel.FOR_BITS = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.z5.ErrorCorrectionLevel) self).bits = arg3;
        return;
    }

    /** forBits(I)Lz5/a; */
    public static Object forBits(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = api.z5.ErrorCorrectionLevel.FOR_BITS;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    oA0 = ((Object[]) o0)[arg1];
                    return oA0;
                case 3:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init();
                    throw (Throwable) oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lz5/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.z5.ErrorCorrectionLevel.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.z5.ErrorCorrectionLevel.class);
        return arg1;
    }

    /** values()[Lz5/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.z5.ErrorCorrectionLevel.$VALUES;
        o0 = ((api.arrays.api_z5_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.z5.ErrorCorrectionLevel[].class);
        return o0;
    }

    /** getBits()I */
    public static int getBits(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z5.ErrorCorrectionLevel) self).bits;
        return i0;
    }
}
