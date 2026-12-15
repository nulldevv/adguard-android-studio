package lowered.v5;

/** Code128Writer.java (v5.d$b) */
public final class Code128Writer$b {
    /** [Lv5/d$b; */
    public static Object[] $VALUES;
    /** Lv5/d$b; */
    public static Object FNC_1;
    /** Lv5/d$b; */
    public static Object ONE_DIGIT;
    /** Lv5/d$b; */
    public static Object TWO_DIGITS;
    /** Lv5/d$b; */
    public static Object UNCODABLE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.v5.Code128Writer$b.$allocate();
        o1 = "UNCODABLE";
        i2 = 0;
        o2 = null;
        ((api.v5.Code128Writer$b) o0).$init(o1, i2);
        api.v5.Code128Writer$b.UNCODABLE = o0;
        o1 = api.v5.Code128Writer$b.$allocate();
        o2 = "ONE_DIGIT";
        i3 = 1;
        ((api.v5.Code128Writer$b) o1).$init(o2, i3);
        api.v5.Code128Writer$b.ONE_DIGIT = o1;
        o2 = api.v5.Code128Writer$b.$allocate();
        o3 = "TWO_DIGITS";
        i4 = 2;
        ((api.v5.Code128Writer$b) o2).$init(o3, i4);
        api.v5.Code128Writer$b.TWO_DIGITS = o2;
        o3 = api.v5.Code128Writer$b.$allocate();
        o4 = "FNC_1";
        i5 = 3;
        ((api.v5.Code128Writer$b) o3).$init(o4, i5);
        api.v5.Code128Writer$b.FNC_1 = o3;
        o0 = new api.v5.Code128Writer$b[] {(api.v5.Code128Writer$b) o0, (api.v5.Code128Writer$b) o1, (api.v5.Code128Writer$b) o2, (api.v5.Code128Writer$b) o3};
        api.v5.Code128Writer$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lv5/d$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.v5.Code128Writer$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.v5.Code128Writer$b.class);
        return arg1;
    }

    /** values()[Lv5/d$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.v5.Code128Writer$b.$VALUES;
        o0 = ((api.arrays.api_v5_d$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.v5.Code128Writer$b[].class);
        return o0;
    }
}
