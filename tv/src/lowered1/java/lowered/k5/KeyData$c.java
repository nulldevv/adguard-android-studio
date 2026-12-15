package lowered.k5;

/** KeyData.java (k5.E$c) */
public final class KeyData$c {
    /** [Lk5/E$c; */
    public static Object[] $VALUES;
    /** Lk5/E$c; */
    public static Object ASYMMETRIC_PRIVATE;
    public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
    /** Lk5/E$c; */
    public static Object ASYMMETRIC_PUBLIC;
    public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
    /** Lk5/E$c; */
    public static Object REMOTE;
    public static final int REMOTE_VALUE = 4;
    /** Lk5/E$c; */
    public static Object SYMMETRIC;
    public static final int SYMMETRIC_VALUE = 1;
    /** Lk5/E$c; */
    public static Object UNKNOWN_KEYMATERIAL;
    public static int UNKNOWN_KEYMATERIAL_VALUE;
    /** Lk5/E$c; */
    public static Object UNRECOGNIZED;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.k5.KeyData$c.$allocate();
        o1 = "UNKNOWN_KEYMATERIAL";
        i2 = 0;
        o2 = null;
        ((api.k5.KeyData$c) o0).$init(o1, i2, i2);
        api.k5.KeyData$c.UNKNOWN_KEYMATERIAL = o0;
        o1 = api.k5.KeyData$c.$allocate();
        o2 = "SYMMETRIC";
        i3 = 1;
        ((api.k5.KeyData$c) o1).$init(o2, i3, i3);
        api.k5.KeyData$c.SYMMETRIC = o1;
        o2 = api.k5.KeyData$c.$allocate();
        o3 = "ASYMMETRIC_PRIVATE";
        i4 = 2;
        ((api.k5.KeyData$c) o2).$init(o3, i4, i4);
        api.k5.KeyData$c.ASYMMETRIC_PRIVATE = o2;
        o3 = api.k5.KeyData$c.$allocate();
        o4 = "ASYMMETRIC_PUBLIC";
        i5 = 3;
        ((api.k5.KeyData$c) o3).$init(o4, i5, i5);
        api.k5.KeyData$c.ASYMMETRIC_PUBLIC = o3;
        o4 = api.k5.KeyData$c.$allocate();
        o5 = "REMOTE";
        i6 = 4;
        ((api.k5.KeyData$c) o4).$init(o5, i6, i6);
        api.k5.KeyData$c.REMOTE = o4;
        o5 = api.k5.KeyData$c.$allocate();
        i6 = 5;
        i7 = -1;
        o8 = "UNRECOGNIZED";
        ((api.k5.KeyData$c) o5).$init(o8, i6, i7);
        api.k5.KeyData$c.UNRECOGNIZED = o5;
        o0 = new api.k5.KeyData$c[] {(api.k5.KeyData$c) o0, (api.k5.KeyData$c) o1, (api.k5.KeyData$c) o2, (api.k5.KeyData$c) o3, (api.k5.KeyData$c) o4, (api.k5.KeyData$c) o5};
        api.k5.KeyData$c.$VALUES = o0;
        o0 = api.k5.KeyData$c$a.$allocate();
        ((api.k5.KeyData$c$a) o0).$init();
        api.k5.KeyData$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k5.KeyData$c) self).value = arg3;
        return;
    }

    /** forNumber(I)Lk5/E$c; */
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
                    oA0 = api.k5.KeyData$c.REMOTE;
                    return oA0;
                case 7:
                    oA0 = api.k5.KeyData$c.ASYMMETRIC_PUBLIC;
                    return oA0;
                case 8:
                    oA0 = api.k5.KeyData$c.ASYMMETRIC_PRIVATE;
                    return oA0;
                case 9:
                    oA0 = api.k5.KeyData$c.SYMMETRIC;
                    return oA0;
                case 10:
                    oA0 = api.k5.KeyData$c.UNKNOWN_KEYMATERIAL;
                    return oA0;
            }
        }
    }

    /** internalGetValueMap()Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalGetValueMap() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.internalValueMap;
        return o0;
    }

    /** internalGetVerifier()Lcom/google/crypto/tink/shaded/protobuf/A$e; */
    public static Object internalGetVerifier() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c$b.a;
        return o0;
    }

    /** valueOf(I)Lk5/E$c; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.k5.KeyData$c.forNumber(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lk5/E$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k5.KeyData$c.class);
        return arg1;
    }

    /** values()[Lk5/E$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyData$c.$VALUES;
        o0 = ((api.arrays.api_k5_E$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k5.KeyData$c[].class);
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
                    o0 = api.k5.KeyData$c.UNRECOGNIZED;
                    if (self == o0) { block = 2; continue; }
                case 1:
                    i0 = ((api.k5.KeyData$c) self).value;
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
