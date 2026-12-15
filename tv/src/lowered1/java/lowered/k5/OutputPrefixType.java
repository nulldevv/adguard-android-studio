package lowered.k5;

/** OutputPrefixType.java (k5.O) */
public final class OutputPrefixType {
    /** [Lk5/O; */
    public static Object[] $VALUES;
    /** Lk5/O; */
    public static Object CRUNCHY;
    public static final int CRUNCHY_VALUE = 4;
    /** Lk5/O; */
    public static Object LEGACY;
    public static final int LEGACY_VALUE = 2;
    /** Lk5/O; */
    public static Object RAW;
    public static final int RAW_VALUE = 3;
    /** Lk5/O; */
    public static Object TINK;
    public static final int TINK_VALUE = 1;
    /** Lk5/O; */
    public static Object UNKNOWN_PREFIX;
    public static int UNKNOWN_PREFIX_VALUE;
    /** Lk5/O; */
    public static Object UNRECOGNIZED;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.k5.OutputPrefixType.$allocate();
        o1 = "UNKNOWN_PREFIX";
        i2 = 0;
        o2 = null;
        ((api.k5.OutputPrefixType) o0).$init(o1, i2, i2);
        api.k5.OutputPrefixType.UNKNOWN_PREFIX = o0;
        o1 = api.k5.OutputPrefixType.$allocate();
        o2 = "TINK";
        i3 = 1;
        ((api.k5.OutputPrefixType) o1).$init(o2, i3, i3);
        api.k5.OutputPrefixType.TINK = o1;
        o2 = api.k5.OutputPrefixType.$allocate();
        o3 = "LEGACY";
        i4 = 2;
        ((api.k5.OutputPrefixType) o2).$init(o3, i4, i4);
        api.k5.OutputPrefixType.LEGACY = o2;
        o3 = api.k5.OutputPrefixType.$allocate();
        o4 = "RAW";
        i5 = 3;
        ((api.k5.OutputPrefixType) o3).$init(o4, i5, i5);
        api.k5.OutputPrefixType.RAW = o3;
        o4 = api.k5.OutputPrefixType.$allocate();
        o5 = "CRUNCHY";
        i6 = 4;
        ((api.k5.OutputPrefixType) o4).$init(o5, i6, i6);
        api.k5.OutputPrefixType.CRUNCHY = o4;
        o5 = api.k5.OutputPrefixType.$allocate();
        i6 = 5;
        i7 = -1;
        o8 = "UNRECOGNIZED";
        ((api.k5.OutputPrefixType) o5).$init(o8, i6, i7);
        api.k5.OutputPrefixType.UNRECOGNIZED = o5;
        o0 = new api.k5.OutputPrefixType[] {(api.k5.OutputPrefixType) o0, (api.k5.OutputPrefixType) o1, (api.k5.OutputPrefixType) o2, (api.k5.OutputPrefixType) o3, (api.k5.OutputPrefixType) o4, (api.k5.OutputPrefixType) o5};
        api.k5.OutputPrefixType.$VALUES = o0;
        o0 = api.k5.OutputPrefixType$a.$allocate();
        ((api.k5.OutputPrefixType$a) o0).$init();
        api.k5.OutputPrefixType.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k5.OutputPrefixType) self).value = arg3;
        return;
    }

    /** forNumber(I)Lk5/O; */
    public static Object forNumber(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 10; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 6:
                    oA0 = api.k5.OutputPrefixType.CRUNCHY;
                    return oA0;
                case 7:
                    oA0 = api.k5.OutputPrefixType.RAW;
                    return oA0;
                case 8:
                    oA0 = api.k5.OutputPrefixType.LEGACY;
                    return oA0;
                case 9:
                    oA0 = api.k5.OutputPrefixType.TINK;
                    return oA0;
                case 10:
                    oA0 = api.k5.OutputPrefixType.UNKNOWN_PREFIX;
                    return oA0;
            }
        }
    }

    /** internalGetValueMap()Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalGetValueMap() throws Throwable {
        Object o0 = null;
        o0 = api.k5.OutputPrefixType.internalValueMap;
        return o0;
    }

    /** internalGetVerifier()Lcom/google/crypto/tink/shaded/protobuf/A$e; */
    public static Object internalGetVerifier() throws Throwable {
        Object o0 = null;
        o0 = api.k5.OutputPrefixType$b.a;
        return o0;
    }

    /** valueOf(I)Lk5/O; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.k5.OutputPrefixType.forNumber(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lk5/O; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k5.OutputPrefixType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k5.OutputPrefixType.class);
        return arg1;
    }

    /** values()[Lk5/O; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k5.OutputPrefixType.$VALUES;
        o0 = ((api.arrays.api_k5_O$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k5.OutputPrefixType[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k5.OutputPrefixType.UNRECOGNIZED;
                    if (self == o0) { block = 2; continue; }
                case 1:
                    i0 = ((api.k5.OutputPrefixType) self).value;
                    return i0;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Can\'t get the number of an unknown enum value.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
