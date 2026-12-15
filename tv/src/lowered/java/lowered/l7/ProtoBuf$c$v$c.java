package lowered.l7;

/** ProtoBuf.java (l7.v$c) */
public final class ProtoBuf$c$v$c {
    /** [Ll7/v$c; */
    public static Object[] $VALUES;
    /** Ll7/v$c; */
    public static Object ERROR;
    /** Ll7/v$c; */
    public static Object HIDDEN;
    /** Ll7/v$c; */
    public static Object WARNING;
    /** Ls7/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.l7.ProtoBuf$c$v$c.$allocate();
        o1 = "WARNING";
        i2 = 0;
        o2 = null;
        ((api.l7.ProtoBuf$c$v$c) o0).$init(o1, i2, i2, i2);
        api.l7.ProtoBuf$c$v$c.WARNING = o0;
        o1 = api.l7.ProtoBuf$c$v$c.$allocate();
        o2 = "ERROR";
        i3 = 1;
        ((api.l7.ProtoBuf$c$v$c) o1).$init(o2, i3, i3, i3);
        api.l7.ProtoBuf$c$v$c.ERROR = o1;
        o2 = api.l7.ProtoBuf$c$v$c.$allocate();
        o3 = "HIDDEN";
        i4 = 2;
        ((api.l7.ProtoBuf$c$v$c) o2).$init(o3, i4, i4, i4);
        api.l7.ProtoBuf$c$v$c.HIDDEN = o2;
        o0 = new api.l7.ProtoBuf$c$v$c[] {(api.l7.ProtoBuf$c$v$c) o0, (api.l7.ProtoBuf$c$v$c) o1, (api.l7.ProtoBuf$c$v$c) o2};
        api.l7.ProtoBuf$c$v$c.$VALUES = o0;
        o0 = api.l7.ProtoBuf$c$a$v$c$a.$allocate();
        ((api.l7.ProtoBuf$c$a$v$c$a) o0).$init();
        api.l7.ProtoBuf$c$v$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.l7.ProtoBuf$c$v$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Ll7/v$c; */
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
                    oA0 = api.l7.ProtoBuf$c$v$c.HIDDEN;
                    return oA0;
                case 5:
                    oA0 = api.l7.ProtoBuf$c$v$c.ERROR;
                    return oA0;
                case 6:
                    oA0 = api.l7.ProtoBuf$c$v$c.WARNING;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ll7/v$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$v$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$c$v$c.class);
        return arg1;
    }

    /** values()[Ll7/v$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$v$c.$VALUES;
        o0 = ((api.arrays.api_l7_v$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$c$v$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c$v$c) self).value;
        return i0;
    }
}
