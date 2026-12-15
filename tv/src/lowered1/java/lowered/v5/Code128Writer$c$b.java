package lowered.v5;

/** Code128Writer.java (v5.d$c$b) */
public final class Code128Writer$c$b {
    /** [Lv5/d$c$b; */
    public static Object[] $VALUES;
    /** Lv5/d$c$b; */
    public static Object A;
    /** Lv5/d$c$b; */
    public static Object B;
    /** Lv5/d$c$b; */
    public static Object C;
    /** Lv5/d$c$b; */
    public static Object NONE;
    /** Lv5/d$c$b; */
    public static Object SHIFT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.v5.Code128Writer$c$b.$allocate();
        o1 = "A";
        i2 = 0;
        o2 = null;
        ((api.v5.Code128Writer$c$b) o0).$init(o1, i2);
        api.v5.Code128Writer$c$b.A = o0;
        o1 = api.v5.Code128Writer$c$b.$allocate();
        o2 = "B";
        i3 = 1;
        ((api.v5.Code128Writer$c$b) o1).$init(o2, i3);
        api.v5.Code128Writer$c$b.B = o1;
        o2 = api.v5.Code128Writer$c$b.$allocate();
        o3 = "C";
        i4 = 2;
        ((api.v5.Code128Writer$c$b) o2).$init(o3, i4);
        api.v5.Code128Writer$c$b.C = o2;
        o3 = api.v5.Code128Writer$c$b.$allocate();
        o4 = "SHIFT";
        i5 = 3;
        ((api.v5.Code128Writer$c$b) o3).$init(o4, i5);
        api.v5.Code128Writer$c$b.SHIFT = o3;
        o4 = api.v5.Code128Writer$c$b.$allocate();
        o5 = "NONE";
        i6 = 4;
        ((api.v5.Code128Writer$c$b) o4).$init(o5, i6);
        api.v5.Code128Writer$c$b.NONE = o4;
        o0 = new api.v5.Code128Writer$c$b[] {(api.v5.Code128Writer$c$b) o0, (api.v5.Code128Writer$c$b) o1, (api.v5.Code128Writer$c$b) o2, (api.v5.Code128Writer$c$b) o3, (api.v5.Code128Writer$c$b) o4};
        api.v5.Code128Writer$c$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lv5/d$c$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.v5.Code128Writer$c$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.v5.Code128Writer$c$b.class);
        return arg1;
    }

    /** values()[Lv5/d$c$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.v5.Code128Writer$c$b.$VALUES;
        o0 = ((api.arrays.api_v5_d$c$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.v5.Code128Writer$c$b[].class);
        return o0;
    }
}
