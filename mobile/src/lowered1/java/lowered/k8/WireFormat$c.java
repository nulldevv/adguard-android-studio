package lowered.k8;

/** WireFormat.java (k8.z$c) */
public final class WireFormat$c {
    /** [Lk8/z$c; */
    public static Object[] $VALUES;
    /** Lk8/z$c; */
    public static Object BOOLEAN;
    /** Lk8/z$c; */
    public static Object BYTE_STRING;
    /** Lk8/z$c; */
    public static Object DOUBLE;
    /** Lk8/z$c; */
    public static Object ENUM;
    /** Lk8/z$c; */
    public static Object FLOAT;
    /** Lk8/z$c; */
    public static Object INT;
    /** Lk8/z$c; */
    public static Object LONG;
    /** Lk8/z$c; */
    public static Object MESSAGE;
    /** Lk8/z$c; */
    public static Object STRING;
    /** Ljava/lang/Object; */
    public Object defaultDefault;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l2 = 0L, l4 = 0L;
        o0 = api.k8.WireFormat$c.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.java.lang.Integer.valueOf(i1);
        o3 = "INT";
        ((api.k8.WireFormat$c) o0).$init(o3, i1, o2);
        api.k8.WireFormat$c.INT = o0;
        o1 = api.k8.WireFormat$c.$allocate();
        l2 = 0L;
        o2 = api.java.lang.Long.valueOf(l2);
        o3 = "LONG";
        i4 = 1;
        ((api.k8.WireFormat$c) o1).$init(o3, i4, o2);
        api.k8.WireFormat$c.LONG = o1;
        o2 = api.k8.WireFormat$c.$allocate();
        i3 = 0;
        o3 = null;
        o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
        o4 = "FLOAT";
        i5 = 2;
        ((api.k8.WireFormat$c) o2).$init(o4, i5, o3);
        api.k8.WireFormat$c.FLOAT = o2;
        o3 = api.k8.WireFormat$c.$allocate();
        l4 = 0L;
        o4 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l4));
        o5 = "DOUBLE";
        i6 = 3;
        ((api.k8.WireFormat$c) o3).$init(o5, i6, o4);
        api.k8.WireFormat$c.DOUBLE = o3;
        o4 = api.k8.WireFormat$c.$allocate();
        o5 = api.java.lang.Boolean.FALSE;
        o6 = "BOOLEAN";
        i7 = 4;
        ((api.k8.WireFormat$c) o4).$init(o6, i7, o5);
        api.k8.WireFormat$c.BOOLEAN = o4;
        o5 = api.k8.WireFormat$c.$allocate();
        i6 = 5;
        o7 = "";
        o8 = "STRING";
        ((api.k8.WireFormat$c) o5).$init(o8, i6, o7);
        api.k8.WireFormat$c.STRING = o5;
        o6 = api.k8.WireFormat$c.$allocate();
        i7 = 6;
        o8 = api.k8.ByteString.e;
        o9 = "BYTE_STRING";
        ((api.k8.WireFormat$c) o6).$init(o9, i7, o8);
        api.k8.WireFormat$c.BYTE_STRING = o6;
        o7 = api.k8.WireFormat$c.$allocate();
        o8 = "ENUM";
        i9 = 7;
        i10 = 0;
        o10 = null;
        ((api.k8.WireFormat$c) o7).$init(o8, i9, o10);
        api.k8.WireFormat$c.ENUM = o7;
        o8 = api.k8.WireFormat$c.$allocate();
        o9 = "MESSAGE";
        i11 = 8;
        ((api.k8.WireFormat$c) o8).$init(o9, i11, o10);
        api.k8.WireFormat$c.MESSAGE = o8;
        o0 = new api.k8.WireFormat$c[] {(api.k8.WireFormat$c) o0, (api.k8.WireFormat$c) o1, (api.k8.WireFormat$c) o2, (api.k8.WireFormat$c) o3, (api.k8.WireFormat$c) o4, (api.k8.WireFormat$c) o5, (api.k8.WireFormat$c) o6, (api.k8.WireFormat$c) o7, (api.k8.WireFormat$c) o8};
        api.k8.WireFormat$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k8.WireFormat$c) self).defaultDefault = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lk8/z$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k8.WireFormat$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k8.WireFormat$c.class);
        return arg1;
    }

    /** values()[Lk8/z$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k8.WireFormat$c.$VALUES;
        o0 = ((api.arrays.api_k8_z$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k8.WireFormat$c[].class);
        return o0;
    }
}
