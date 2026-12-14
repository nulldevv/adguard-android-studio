package lowered.k5;

/** k5.A */
public final class A {
    /** [Lk5/A; */
    public static Object[] $VALUES;
    /** Lk5/A; */
    public static Object SHA1;
    public static final int SHA1_VALUE = 1;
    /** Lk5/A; */
    public static Object SHA224;
    public static final int SHA224_VALUE = 5;
    /** Lk5/A; */
    public static Object SHA256;
    public static final int SHA256_VALUE = 3;
    /** Lk5/A; */
    public static Object SHA384;
    public static final int SHA384_VALUE = 2;
    /** Lk5/A; */
    public static Object SHA512;
    public static final int SHA512_VALUE = 4;
    /** Lk5/A; */
    public static Object UNKNOWN_HASH;
    public static int UNKNOWN_HASH_VALUE;
    /** Lk5/A; */
    public static Object UNRECOGNIZED;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.k5.A.$allocate();
        o1 = "UNKNOWN_HASH";
        i2 = 0;
        o2 = null;
        ((api.k5.A) o0).$init(o1, i2, i2);
        api.k5.A.UNKNOWN_HASH = o0;
        o1 = api.k5.A.$allocate();
        o2 = "SHA1";
        i3 = 1;
        ((api.k5.A) o1).$init(o2, i3, i3);
        api.k5.A.SHA1 = o1;
        o2 = api.k5.A.$allocate();
        o3 = "SHA384";
        i4 = 2;
        ((api.k5.A) o2).$init(o3, i4, i4);
        api.k5.A.SHA384 = o2;
        o3 = api.k5.A.$allocate();
        o4 = "SHA256";
        i5 = 3;
        ((api.k5.A) o3).$init(o4, i5, i5);
        api.k5.A.SHA256 = o3;
        o4 = api.k5.A.$allocate();
        o5 = "SHA512";
        i6 = 4;
        ((api.k5.A) o4).$init(o5, i6, i6);
        api.k5.A.SHA512 = o4;
        o5 = api.k5.A.$allocate();
        o6 = "SHA224";
        i7 = 5;
        ((api.k5.A) o5).$init(o6, i7, i7);
        api.k5.A.SHA224 = o5;
        o6 = api.k5.A.$allocate();
        i7 = 6;
        i8 = -1;
        o9 = "UNRECOGNIZED";
        ((api.k5.A) o6).$init(o9, i7, i8);
        api.k5.A.UNRECOGNIZED = o6;
        o0 = new api.k5.A[] {(api.k5.A) o0, (api.k5.A) o1, (api.k5.A) o2, (api.k5.A) o3, (api.k5.A) o4, (api.k5.A) o5, (api.k5.A) o6};
        api.k5.A.$VALUES = o0;
        o0 = api.k5.A$a.$allocate();
        ((api.k5.A$a) o0).$init();
        api.k5.A.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k5.A) self).value = arg3;
        return;
    }

    /** forNumber(I)Lk5/A; */
    public static Object forNumber(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 12; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 11; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 5;
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 7:
                    oA0 = api.k5.A.SHA224;
                    return oA0;
                case 8:
                    oA0 = api.k5.A.SHA512;
                    return oA0;
                case 9:
                    oA0 = api.k5.A.SHA256;
                    return oA0;
                case 10:
                    oA0 = api.k5.A.SHA384;
                    return oA0;
                case 11:
                    oA0 = api.k5.A.SHA1;
                    return oA0;
                case 12:
                    oA0 = api.k5.A.UNKNOWN_HASH;
                    return oA0;
            }
        }
    }

    /** internalGetValueMap()Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalGetValueMap() throws Throwable {
        Object o0 = null;
        o0 = api.k5.A.internalValueMap;
        return o0;
    }

    /** internalGetVerifier()Lcom/google/crypto/tink/shaded/protobuf/A$e; */
    public static Object internalGetVerifier() throws Throwable {
        Object o0 = null;
        o0 = api.k5.A$b.a;
        return o0;
    }

    /** valueOf(I)Lk5/A; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.k5.A.forNumber(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lk5/A; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k5.A.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k5.A.class);
        return arg1;
    }

    /** values()[Lk5/A; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k5.A.$VALUES;
        o0 = ((api.arrays.api_k5_A$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k5.A[].class);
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
                    o0 = api.k5.A.UNRECOGNIZED;
                    if (self == o0) { block = 2; continue; }
                case 1:
                    i0 = ((api.k5.A) self).value;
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
