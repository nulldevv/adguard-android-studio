package lowered.d8;

/** ProtoBuf.java (d8.h$c) */
public final class ProtoBuf$c$h$c {
    /** [Ld8/h$c; */
    public static Object[] $VALUES;
    /** Ld8/h$c; */
    public static Object FALSE;
    /** Ld8/h$c; */
    public static Object NULL;
    /** Ld8/h$c; */
    public static Object TRUE;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.d8.ProtoBuf$c$h$c.$allocate();
        o1 = "TRUE";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$c$h$c) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$c$h$c.TRUE = o0;
        o1 = api.d8.ProtoBuf$c$h$c.$allocate();
        o2 = "FALSE";
        i3 = 1;
        ((api.d8.ProtoBuf$c$h$c) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$c$h$c.FALSE = o1;
        o2 = api.d8.ProtoBuf$c$h$c.$allocate();
        o3 = "NULL";
        i4 = 2;
        ((api.d8.ProtoBuf$c$h$c) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$c$h$c.NULL = o2;
        o0 = new api.d8.ProtoBuf$c$h$c[] {(api.d8.ProtoBuf$c$h$c) o0, (api.d8.ProtoBuf$c$h$c) o1, (api.d8.ProtoBuf$c$h$c) o2};
        api.d8.ProtoBuf$c$h$c.$VALUES = o0;
        o0 = api.d8.ProtoBuf$c$a$h$c$a.$allocate();
        ((api.d8.ProtoBuf$c$a$h$c$a) o0).$init();
        api.d8.ProtoBuf$c$h$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$c$h$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/h$c; */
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
                    oA0 = api.d8.ProtoBuf$c$h$c.NULL;
                    return oA0;
                case 5:
                    oA0 = api.d8.ProtoBuf$c$h$c.FALSE;
                    return oA0;
                case 6:
                    oA0 = api.d8.ProtoBuf$c$h$c.TRUE;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/h$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$h$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$c$h$c.class);
        return arg1;
    }

    /** values()[Ld8/h$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$c$h$c.$VALUES;
        o0 = ((api.arrays.api_d8_h$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$c$h$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$c$h$c) self).value;
        return i0;
    }
}
