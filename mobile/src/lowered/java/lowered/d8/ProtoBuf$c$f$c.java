package lowered.d8;

/** ProtoBuf.java (d8.f$c) */
public final class ProtoBuf$c$f$c {
    /** [Ld8/f$c; */
    public static Object[] $VALUES;
    /** Ld8/f$c; */
    public static Object CALLS;
    /** Ld8/f$c; */
    public static Object RETURNS_CONSTANT;
    /** Ld8/f$c; */
    public static Object RETURNS_NOT_NULL;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.d8.ProtoBuf$c$f$c.$allocate();
        o1 = "RETURNS_CONSTANT";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$c$f$c) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$c$f$c.RETURNS_CONSTANT = o0;
        o1 = api.d8.ProtoBuf$c$f$c.$allocate();
        o2 = "CALLS";
        i3 = 1;
        ((api.d8.ProtoBuf$c$f$c) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$c$f$c.CALLS = o1;
        o2 = api.d8.ProtoBuf$c$f$c.$allocate();
        o3 = "RETURNS_NOT_NULL";
        i4 = 2;
        ((api.d8.ProtoBuf$c$f$c) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$c$f$c.RETURNS_NOT_NULL = o2;
        o0 = new api.d8.ProtoBuf$c$f$c[] {(api.d8.ProtoBuf$c$f$c) o0, (api.d8.ProtoBuf$c$f$c) o1, (api.d8.ProtoBuf$c$f$c) o2};
        api.d8.ProtoBuf$c$f$c.$VALUES = o0;
        o0 = api.d8.ProtoBuf$c$a$f$c$a.$allocate();
        ((api.d8.ProtoBuf$c$a$f$c$a) o0).$init();
        api.d8.ProtoBuf$c$f$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$c$f$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/f$c; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 4:
                    oA0 = api.d8.ProtoBuf$c$f$c.RETURNS_NOT_NULL;
                    return oA0;
                case 5:
                    oA0 = api.d8.ProtoBuf$c$f$c.CALLS;
                    return oA0;
                case 6:
                    oA0 = api.d8.ProtoBuf$c$f$c.RETURNS_CONSTANT;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/f$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$f$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$c$f$c.class);
        return arg1;
    }

    /** values()[Ld8/f$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$f$c.$VALUES;
        o0 = ((api.arrays.api_d8_f$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$c$f$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$f$c) self).value;
        return i0;
    }
}
