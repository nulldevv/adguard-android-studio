package lowered.k5;

/** KeyStatusType.java (k5.F) */
public final class KeyStatusType {
    /** [Lk5/F; */
    public static Object[] $VALUES;
    /** Lk5/F; */
    public static Object DESTROYED;
    public static final int DESTROYED_VALUE = 3;
    /** Lk5/F; */
    public static Object DISABLED;
    public static final int DISABLED_VALUE = 2;
    /** Lk5/F; */
    public static Object ENABLED;
    public static final int ENABLED_VALUE = 1;
    /** Lk5/F; */
    public static Object UNKNOWN_STATUS;
    public static int UNKNOWN_STATUS_VALUE;
    /** Lk5/F; */
    public static Object UNRECOGNIZED;
    /** Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.k5.KeyStatusType.$allocate();
        o1 = "UNKNOWN_STATUS";
        i2 = 0;
        o2 = null;
        ((api.k5.KeyStatusType) o0).$init(o1, i2, i2);
        api.k5.KeyStatusType.UNKNOWN_STATUS = o0;
        o1 = api.k5.KeyStatusType.$allocate();
        o2 = "ENABLED";
        i3 = 1;
        ((api.k5.KeyStatusType) o1).$init(o2, i3, i3);
        api.k5.KeyStatusType.ENABLED = o1;
        o2 = api.k5.KeyStatusType.$allocate();
        o3 = "DISABLED";
        i4 = 2;
        ((api.k5.KeyStatusType) o2).$init(o3, i4, i4);
        api.k5.KeyStatusType.DISABLED = o2;
        o3 = api.k5.KeyStatusType.$allocate();
        o4 = "DESTROYED";
        i5 = 3;
        ((api.k5.KeyStatusType) o3).$init(o4, i5, i5);
        api.k5.KeyStatusType.DESTROYED = o3;
        o4 = api.k5.KeyStatusType.$allocate();
        i5 = 4;
        i6 = -1;
        o7 = "UNRECOGNIZED";
        ((api.k5.KeyStatusType) o4).$init(o7, i5, i6);
        api.k5.KeyStatusType.UNRECOGNIZED = o4;
        o0 = new api.k5.KeyStatusType[] {(api.k5.KeyStatusType) o0, (api.k5.KeyStatusType) o1, (api.k5.KeyStatusType) o2, (api.k5.KeyStatusType) o3, (api.k5.KeyStatusType) o4};
        api.k5.KeyStatusType.$VALUES = o0;
        o0 = api.k5.KeyStatusType$a.$allocate();
        ((api.k5.KeyStatusType$a) o0).$init();
        api.k5.KeyStatusType.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k5.KeyStatusType) self).value = arg3;
        return;
    }

    /** forNumber(I)Lk5/F; */
    public static Object forNumber(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 5:
                    oA0 = api.k5.KeyStatusType.DESTROYED;
                    return oA0;
                case 6:
                    oA0 = api.k5.KeyStatusType.DISABLED;
                    return oA0;
                case 7:
                    oA0 = api.k5.KeyStatusType.ENABLED;
                    return oA0;
                case 8:
                    oA0 = api.k5.KeyStatusType.UNKNOWN_STATUS;
                    return oA0;
            }
        }
    }

    /** internalGetValueMap()Lcom/google/crypto/tink/shaded/protobuf/A$d; */
    public static Object internalGetValueMap() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyStatusType.internalValueMap;
        return o0;
    }

    /** internalGetVerifier()Lcom/google/crypto/tink/shaded/protobuf/A$e; */
    public static Object internalGetVerifier() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyStatusType$b.a;
        return o0;
    }

    /** valueOf(I)Lk5/F; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.k5.KeyStatusType.forNumber(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lk5/F; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyStatusType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k5.KeyStatusType.class);
        return arg1;
    }

    /** values()[Lk5/F; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k5.KeyStatusType.$VALUES;
        o0 = ((api.arrays.api_k5_F$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k5.KeyStatusType[].class);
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
                    o0 = api.k5.KeyStatusType.UNRECOGNIZED;
                    if (self == o0) { block = 2; continue; }
                case 1:
                    i0 = ((api.k5.KeyStatusType) self).value;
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
