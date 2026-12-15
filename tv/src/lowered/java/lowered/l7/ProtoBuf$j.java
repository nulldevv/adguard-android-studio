package lowered.l7;

/** ProtoBuf.java (l7.j) */
public final class ProtoBuf$j {
    /** [Ll7/j; */
    public static Object[] $VALUES;
    /** Ll7/j; */
    public static Object DECLARATION;
    /** Ll7/j; */
    public static Object DELEGATION;
    /** Ll7/j; */
    public static Object FAKE_OVERRIDE;
    /** Ll7/j; */
    public static Object SYNTHESIZED;
    /** Ls7/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.l7.ProtoBuf$j.$allocate();
        o1 = "DECLARATION";
        i2 = 0;
        o2 = null;
        ((api.l7.ProtoBuf$j) o0).$init(o1, i2, i2, i2);
        api.l7.ProtoBuf$j.DECLARATION = o0;
        o1 = api.l7.ProtoBuf$j.$allocate();
        o2 = "FAKE_OVERRIDE";
        i3 = 1;
        ((api.l7.ProtoBuf$j) o1).$init(o2, i3, i3, i3);
        api.l7.ProtoBuf$j.FAKE_OVERRIDE = o1;
        o2 = api.l7.ProtoBuf$j.$allocate();
        o3 = "DELEGATION";
        i4 = 2;
        ((api.l7.ProtoBuf$j) o2).$init(o3, i4, i4, i4);
        api.l7.ProtoBuf$j.DELEGATION = o2;
        o3 = api.l7.ProtoBuf$j.$allocate();
        o4 = "SYNTHESIZED";
        i5 = 3;
        ((api.l7.ProtoBuf$j) o3).$init(o4, i5, i5, i5);
        api.l7.ProtoBuf$j.SYNTHESIZED = o3;
        o0 = new api.l7.ProtoBuf$j[] {(api.l7.ProtoBuf$j) o0, (api.l7.ProtoBuf$j) o1, (api.l7.ProtoBuf$j) o2, (api.l7.ProtoBuf$j) o3};
        api.l7.ProtoBuf$j.$VALUES = o0;
        o0 = api.l7.ProtoBuf$a$j$a.$allocate();
        ((api.l7.ProtoBuf$a$j$a) o0).$init();
        api.l7.ProtoBuf$j.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.l7.ProtoBuf$j) self).value = arg4;
        return;
    }

    /** valueOf(I)Ll7/j; */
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
                    oA0 = api.l7.ProtoBuf$j.SYNTHESIZED;
                    return oA0;
                case 6:
                    oA0 = api.l7.ProtoBuf$j.DELEGATION;
                    return oA0;
                case 7:
                    oA0 = api.l7.ProtoBuf$j.FAKE_OVERRIDE;
                    return oA0;
                case 8:
                    oA0 = api.l7.ProtoBuf$j.DECLARATION;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ll7/j; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$j.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$j.class);
        return arg1;
    }

    /** values()[Ll7/j; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$j.$VALUES;
        o0 = ((api.arrays.api_l7_j$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$j[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$j) self).value;
        return i0;
    }
}
