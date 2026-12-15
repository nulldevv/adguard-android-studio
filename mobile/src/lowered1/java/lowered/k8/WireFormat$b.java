package lowered.k8;

/** WireFormat.java (k8.z$b) */
public final class WireFormat$b {
    /** [Lk8/z$b; */
    public static Object[] $VALUES;
    /** Lk8/z$b; */
    public static Object BOOL;
    /** Lk8/z$b; */
    public static Object BYTES;
    /** Lk8/z$b; */
    public static Object DOUBLE;
    /** Lk8/z$b; */
    public static Object ENUM;
    /** Lk8/z$b; */
    public static Object FIXED32;
    /** Lk8/z$b; */
    public static Object FIXED64;
    /** Lk8/z$b; */
    public static Object FLOAT;
    /** Lk8/z$b; */
    public static Object GROUP;
    /** Lk8/z$b; */
    public static Object INT32;
    /** Lk8/z$b; */
    public static Object INT64;
    /** Lk8/z$b; */
    public static Object MESSAGE;
    /** Lk8/z$b; */
    public static Object SFIXED32;
    /** Lk8/z$b; */
    public static Object SFIXED64;
    /** Lk8/z$b; */
    public static Object SINT32;
    /** Lk8/z$b; */
    public static Object SINT64;
    /** Lk8/z$b; */
    public static Object STRING;
    /** Lk8/z$b; */
    public static Object UINT32;
    /** Lk8/z$b; */
    public static Object UINT64;
    /** Lk8/z$c; */
    public Object javaType;
    public int wireType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i10 = 0, i13 = 0;
        o0 = api.k8.WireFormat$b.$allocate();
        o1 = api.k8.WireFormat$c.DOUBLE;
        o2 = "DOUBLE";
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.k8.WireFormat$b) o0).$init(o2, i3, o1, i4);
        api.k8.WireFormat$b.DOUBLE = o0;
        o1 = api.k8.WireFormat$b.$allocate();
        o2 = api.k8.WireFormat$c.FLOAT;
        o5 = "FLOAT";
        i6 = 5;
        ((api.k8.WireFormat$b) o1).$init(o5, i4, o2, i6);
        api.k8.WireFormat$b.FLOAT = o1;
        o2 = api.k8.WireFormat$b.$allocate();
        o5 = api.k8.WireFormat$c.LONG;
        o7 = "INT64";
        i8 = 2;
        ((api.k8.WireFormat$b) o2).$init(o7, i8, o5, i3);
        api.k8.WireFormat$b.INT64 = o2;
        o7 = api.k8.WireFormat$b.$allocate();
        o9 = "UINT64";
        i10 = 3;
        ((api.k8.WireFormat$b) o7).$init(o9, i10, o5, i3);
        api.k8.WireFormat$b.UINT64 = o7;
        o9 = api.k8.WireFormat$b.$allocate();
        o11 = api.k8.WireFormat$c.INT;
        o12 = "INT32";
        i13 = 4;
        ((api.k8.WireFormat$b) o9).$init(o12, i13, o11, i3);
        api.k8.WireFormat$b.INT32 = o9;
        o12 = api.k8.WireFormat$b.$allocate();
        o14 = "FIXED64";
        ((api.k8.WireFormat$b) o12).$init(o14, i6, o5, i4);
        api.k8.WireFormat$b.FIXED64 = o12;
        o14 = api.k8.WireFormat$b.$allocate();
        o15 = "FIXED32";
        i13 = 6;
        ((api.k8.WireFormat$b) o14).$init(o15, i13, o11, i6);
        api.k8.WireFormat$b.FIXED32 = o14;
        o15 = api.k8.WireFormat$b.$allocate();
        i13 = 7;
        o4 = api.k8.WireFormat$c.BOOLEAN;
        o6 = "BOOL";
        ((api.k8.WireFormat$b) o15).$init(o6, i13, o4, i3);
        api.k8.WireFormat$b.BOOL = o15;
        o4 = api.k8.WireFormat$b$a.$allocate();
        i6 = 8;
        o13 = api.k8.WireFormat$c.STRING;
        o3 = "STRING";
        ((api.k8.WireFormat$b$a) o4).$init(o3, i6, o13, i8);
        api.k8.WireFormat$b.STRING = o4;
        o3 = api.k8.WireFormat$b$b.$allocate();
        o13 = api.k8.WireFormat$c.MESSAGE;
        o6 = "GROUP";
        i8 = 9;
        ((api.k8.WireFormat$b$b) o3).$init(o6, i8, o13, i10);
        api.k8.WireFormat$b.GROUP = o3;
        o6 = api.k8.WireFormat$b$c.$allocate();
        o8 = "MESSAGE";
        i10 = 10;
        o16 = o3;
        i3 = 2;
        ((api.k8.WireFormat$b$c) o6).$init(o8, i10, o13, i3);
        api.k8.WireFormat$b.MESSAGE = o6;
        o8 = api.k8.WireFormat$b$d.$allocate();
        i13 = 11;
        o10 = api.k8.WireFormat$c.BYTE_STRING;
        o17 = o6;
        o6 = "BYTES";
        ((api.k8.WireFormat$b$d) o8).$init(o6, i13, o10, i3);
        api.k8.WireFormat$b.BYTES = o8;
        o3 = api.k8.WireFormat$b.$allocate();
        o6 = "UINT32";
        i10 = 12;
        i13 = 0;
        o13 = null;
        ((api.k8.WireFormat$b) o3).$init(o6, i10, o11, i13);
        api.k8.WireFormat$b.UINT32 = o3;
        o6 = api.k8.WireFormat$b.$allocate();
        i10 = 13;
        o18 = o3;
        o3 = api.k8.WireFormat$c.ENUM;
        o19 = o8;
        o8 = "ENUM";
        ((api.k8.WireFormat$b) o6).$init(o8, i10, o3, i13);
        api.k8.WireFormat$b.ENUM = o6;
        o3 = api.k8.WireFormat$b.$allocate();
        o8 = "SFIXED32";
        i13 = 14;
        i10 = 5;
        ((api.k8.WireFormat$b) o3).$init(o8, i13, o11, i10);
        api.k8.WireFormat$b.SFIXED32 = o3;
        o8 = api.k8.WireFormat$b.$allocate();
        o10 = "SFIXED64";
        i13 = 15;
        o20 = o3;
        i3 = 1;
        ((api.k8.WireFormat$b) o8).$init(o10, i13, o5, i3);
        api.k8.WireFormat$b.SFIXED64 = o8;
        o3 = api.k8.WireFormat$b.$allocate();
        o10 = "SINT32";
        i13 = 16;
        o21 = o8;
        i8 = 0;
        o8 = null;
        ((api.k8.WireFormat$b) o3).$init(o10, i13, o11, i8);
        api.k8.WireFormat$b.SINT32 = o3;
        o10 = api.k8.WireFormat$b.$allocate();
        o11 = "SINT64";
        i13 = 17;
        ((api.k8.WireFormat$b) o10).$init(o11, i13, o5, i8);
        api.k8.WireFormat$b.SINT64 = o10;
        i5 = 18;
        o5 = new api.k8.WireFormat$b[i5];
        ((Object[]) o5)[i8] = o0;
        i0 = 1;
        ((Object[]) o5)[i0] = o1;
        i0 = 2;
        ((Object[]) o5)[i0] = o2;
        i0 = 3;
        ((Object[]) o5)[i0] = o7;
        i0 = 4;
        ((Object[]) o5)[i0] = o9;
        i0 = 5;
        ((Object[]) o5)[i0] = o12;
        i0 = 6;
        ((Object[]) o5)[i0] = o14;
        i0 = 7;
        ((Object[]) o5)[i0] = o15;
        i0 = 8;
        ((Object[]) o5)[i0] = o4;
        i0 = 9;
        ((Object[]) o5)[i0] = o16;
        i0 = 10;
        ((Object[]) o5)[i0] = o17;
        i0 = 11;
        ((Object[]) o5)[i0] = o19;
        i0 = 12;
        ((Object[]) o5)[i0] = o18;
        i0 = 13;
        ((Object[]) o5)[i0] = o6;
        i0 = 14;
        ((Object[]) o5)[i0] = o20;
        i0 = 15;
        ((Object[]) o5)[i0] = o21;
        i0 = 16;
        ((Object[]) o5)[i0] = o3;
        ((Object[]) o5)[i13] = o10;
        api.k8.WireFormat$b.$VALUES = o5;
        return;
    }

    /** <init>(Ljava/lang/String;ILk8/z$c;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k8.WireFormat$b) self).javaType = arg3;
        ((api.k8.WireFormat$b) self).wireType = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;ILk8/z$c;ILk8/z$a;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.k8.WireFormat$b) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lk8/z$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k8.WireFormat$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k8.WireFormat$b.class);
        return arg1;
    }

    /** values()[Lk8/z$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k8.WireFormat$b.$VALUES;
        o0 = ((api.arrays.api_k8_z$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k8.WireFormat$b[].class);
        return o0;
    }

    /** getJavaType()Lk8/z$c; */
    public static Object getJavaType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.WireFormat$b) self).javaType;
        return o0;
    }

    /** getWireType()I */
    public static int getWireType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.WireFormat$b) self).wireType;
        return i0;
    }

    /** isPackable()Z */
    public static int isPackable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
