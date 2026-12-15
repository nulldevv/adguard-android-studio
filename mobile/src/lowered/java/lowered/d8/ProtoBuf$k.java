package lowered.d8;

/** ProtoBuf.java (d8.k) */
public final class ProtoBuf$k {
    /** [Ld8/k; */
    public static Object[] $VALUES;
    /** Ld8/k; */
    public static Object ABSTRACT;
    /** Ld8/k; */
    public static Object FINAL;
    /** Ld8/k; */
    public static Object OPEN;
    /** Ld8/k; */
    public static Object SEALED;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.d8.ProtoBuf$k.$allocate();
        o1 = "FINAL";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$k) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$k.FINAL = o0;
        o1 = api.d8.ProtoBuf$k.$allocate();
        o2 = "OPEN";
        i3 = 1;
        ((api.d8.ProtoBuf$k) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$k.OPEN = o1;
        o2 = api.d8.ProtoBuf$k.$allocate();
        o3 = "ABSTRACT";
        i4 = 2;
        ((api.d8.ProtoBuf$k) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$k.ABSTRACT = o2;
        o3 = api.d8.ProtoBuf$k.$allocate();
        o4 = "SEALED";
        i5 = 3;
        ((api.d8.ProtoBuf$k) o3).$init(o4, i5, i5, i5);
        api.d8.ProtoBuf$k.SEALED = o3;
        o0 = new api.d8.ProtoBuf$k[] {(api.d8.ProtoBuf$k) o0, (api.d8.ProtoBuf$k) o1, (api.d8.ProtoBuf$k) o2, (api.d8.ProtoBuf$k) o3};
        api.d8.ProtoBuf$k.$VALUES = o0;
        o0 = api.d8.ProtoBuf$a$k$a.$allocate();
        ((api.d8.ProtoBuf$a$k$a) o0).$init();
        api.d8.ProtoBuf$k.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$k) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/k; */
    public static Object valueOf(int arg1) throws Throwable {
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
                    oA0 = api.d8.ProtoBuf$k.SEALED;
                    return oA0;
                case 6:
                    oA0 = api.d8.ProtoBuf$k.ABSTRACT;
                    return oA0;
                case 7:
                    oA0 = api.d8.ProtoBuf$k.OPEN;
                    return oA0;
                case 8:
                    oA0 = api.d8.ProtoBuf$k.FINAL;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/k; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$k.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$k.class);
        return arg1;
    }

    /** values()[Ld8/k; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$k.$VALUES;
        o0 = ((api.arrays.api_d8_k$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$k[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$k) self).value;
        return i0;
    }
}
