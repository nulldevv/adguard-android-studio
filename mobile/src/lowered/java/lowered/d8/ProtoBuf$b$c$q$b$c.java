package lowered.d8;

/** ProtoBuf.java (d8.q$b$c) */
public final class ProtoBuf$b$c$q$b$c {
    /** [Ld8/q$b$c; */
    public static Object[] $VALUES;
    /** Ld8/q$b$c; */
    public static Object IN;
    /** Ld8/q$b$c; */
    public static Object INV;
    /** Ld8/q$b$c; */
    public static Object OUT;
    /** Ld8/q$b$c; */
    public static Object STAR;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.d8.ProtoBuf$b$c$q$b$c.$allocate();
        o1 = "IN";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$b$c$q$b$c) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$b$c$q$b$c.IN = o0;
        o1 = api.d8.ProtoBuf$b$c$q$b$c.$allocate();
        o2 = "OUT";
        i3 = 1;
        ((api.d8.ProtoBuf$b$c$q$b$c) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$b$c$q$b$c.OUT = o1;
        o2 = api.d8.ProtoBuf$b$c$q$b$c.$allocate();
        o3 = "INV";
        i4 = 2;
        ((api.d8.ProtoBuf$b$c$q$b$c) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$b$c$q$b$c.INV = o2;
        o3 = api.d8.ProtoBuf$b$c$q$b$c.$allocate();
        o4 = "STAR";
        i5 = 3;
        ((api.d8.ProtoBuf$b$c$q$b$c) o3).$init(o4, i5, i5, i5);
        api.d8.ProtoBuf$b$c$q$b$c.STAR = o3;
        o0 = new api.d8.ProtoBuf$b$c$q$b$c[] {(api.d8.ProtoBuf$b$c$q$b$c) o0, (api.d8.ProtoBuf$b$c$q$b$c) o1, (api.d8.ProtoBuf$b$c$q$b$c) o2, (api.d8.ProtoBuf$b$c$q$b$c) o3};
        api.d8.ProtoBuf$b$c$q$b$c.$VALUES = o0;
        o0 = api.d8.ProtoBuf$b$c$a$q$b$c$a.$allocate();
        ((api.d8.ProtoBuf$b$c$a$q$b$c$a) o0).$init();
        api.d8.ProtoBuf$b$c$q$b$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$b$c$q$b$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/q$b$c; */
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
                    oA0 = api.d8.ProtoBuf$b$c$q$b$c.STAR;
                    return oA0;
                case 6:
                    oA0 = api.d8.ProtoBuf$b$c$q$b$c.INV;
                    return oA0;
                case 7:
                    oA0 = api.d8.ProtoBuf$b$c$q$b$c.OUT;
                    return oA0;
                case 8:
                    oA0 = api.d8.ProtoBuf$b$c$q$b$c.IN;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/q$b$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$c$q$b$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$b$c$q$b$c.class);
        return arg1;
    }

    /** values()[Ld8/q$b$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$b$c$q$b$c.$VALUES;
        o0 = ((api.arrays.api_d8_q$b$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$b$c$q$b$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$b$c$q$b$c) self).value;
        return i0;
    }
}
