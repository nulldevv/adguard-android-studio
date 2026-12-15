package lowered.d8;

/** ProtoBuf.java (d8.f$d) */
public final class ProtoBuf$d$f$d {
    /** [Ld8/f$d; */
    public static Object[] $VALUES;
    /** Ld8/f$d; */
    public static Object AT_LEAST_ONCE;
    /** Ld8/f$d; */
    public static Object AT_MOST_ONCE;
    /** Ld8/f$d; */
    public static Object EXACTLY_ONCE;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.d8.ProtoBuf$d$f$d.$allocate();
        o1 = "AT_MOST_ONCE";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$d$f$d) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$d$f$d.AT_MOST_ONCE = o0;
        o1 = api.d8.ProtoBuf$d$f$d.$allocate();
        o2 = "EXACTLY_ONCE";
        i3 = 1;
        ((api.d8.ProtoBuf$d$f$d) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$d$f$d.EXACTLY_ONCE = o1;
        o2 = api.d8.ProtoBuf$d$f$d.$allocate();
        o3 = "AT_LEAST_ONCE";
        i4 = 2;
        ((api.d8.ProtoBuf$d$f$d) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$d$f$d.AT_LEAST_ONCE = o2;
        o0 = new api.d8.ProtoBuf$d$f$d[] {(api.d8.ProtoBuf$d$f$d) o0, (api.d8.ProtoBuf$d$f$d) o1, (api.d8.ProtoBuf$d$f$d) o2};
        api.d8.ProtoBuf$d$f$d.$VALUES = o0;
        o0 = api.d8.ProtoBuf$d$a$f$d$a.$allocate();
        ((api.d8.ProtoBuf$d$a$f$d$a) o0).$init();
        api.d8.ProtoBuf$d$f$d.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$d$f$d) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/f$d; */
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
                    oA0 = api.d8.ProtoBuf$d$f$d.AT_LEAST_ONCE;
                    return oA0;
                case 5:
                    oA0 = api.d8.ProtoBuf$d$f$d.EXACTLY_ONCE;
                    return oA0;
                case 6:
                    oA0 = api.d8.ProtoBuf$d$f$d.AT_MOST_ONCE;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/f$d; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d$f$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$d$f$d.class);
        return arg1;
    }

    /** values()[Ld8/f$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$d$f$d.$VALUES;
        o0 = ((api.arrays.api_d8_f$d$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$d$f$d[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$d$f$d) self).value;
        return i0;
    }
}
