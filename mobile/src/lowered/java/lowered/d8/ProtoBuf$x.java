package lowered.d8;

/** ProtoBuf.java (d8.x) */
public final class ProtoBuf$x {
    /** [Ld8/x; */
    public static Object[] $VALUES;
    /** Ld8/x; */
    public static Object INTERNAL;
    /** Ld8/x; */
    public static Object LOCAL;
    /** Ld8/x; */
    public static Object PRIVATE;
    /** Ld8/x; */
    public static Object PRIVATE_TO_THIS;
    /** Ld8/x; */
    public static Object PROTECTED;
    /** Ld8/x; */
    public static Object PUBLIC;
    /** Lk8/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.d8.ProtoBuf$x.$allocate();
        o1 = "INTERNAL";
        i2 = 0;
        o2 = null;
        ((api.d8.ProtoBuf$x) o0).$init(o1, i2, i2, i2);
        api.d8.ProtoBuf$x.INTERNAL = o0;
        o1 = api.d8.ProtoBuf$x.$allocate();
        o2 = "PRIVATE";
        i3 = 1;
        ((api.d8.ProtoBuf$x) o1).$init(o2, i3, i3, i3);
        api.d8.ProtoBuf$x.PRIVATE = o1;
        o2 = api.d8.ProtoBuf$x.$allocate();
        o3 = "PROTECTED";
        i4 = 2;
        ((api.d8.ProtoBuf$x) o2).$init(o3, i4, i4, i4);
        api.d8.ProtoBuf$x.PROTECTED = o2;
        o3 = api.d8.ProtoBuf$x.$allocate();
        o4 = "PUBLIC";
        i5 = 3;
        ((api.d8.ProtoBuf$x) o3).$init(o4, i5, i5, i5);
        api.d8.ProtoBuf$x.PUBLIC = o3;
        o4 = api.d8.ProtoBuf$x.$allocate();
        o5 = "PRIVATE_TO_THIS";
        i6 = 4;
        ((api.d8.ProtoBuf$x) o4).$init(o5, i6, i6, i6);
        api.d8.ProtoBuf$x.PRIVATE_TO_THIS = o4;
        o5 = api.d8.ProtoBuf$x.$allocate();
        o6 = "LOCAL";
        i7 = 5;
        ((api.d8.ProtoBuf$x) o5).$init(o6, i7, i7, i7);
        api.d8.ProtoBuf$x.LOCAL = o5;
        o0 = new api.d8.ProtoBuf$x[] {(api.d8.ProtoBuf$x) o0, (api.d8.ProtoBuf$x) o1, (api.d8.ProtoBuf$x) o2, (api.d8.ProtoBuf$x) o3, (api.d8.ProtoBuf$x) o4, (api.d8.ProtoBuf$x) o5};
        api.d8.ProtoBuf$x.$VALUES = o0;
        o0 = api.d8.ProtoBuf$a$x$a.$allocate();
        ((api.d8.ProtoBuf$a$x$a) o0).$init();
        api.d8.ProtoBuf$x.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d8.ProtoBuf$x) self).value = arg4;
        return;
    }

    /** valueOf(I)Ld8/x; */
    public static Object valueOf(int arg1) throws Throwable {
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
                    oA0 = api.d8.ProtoBuf$x.LOCAL;
                    return oA0;
                case 8:
                    oA0 = api.d8.ProtoBuf$x.PRIVATE_TO_THIS;
                    return oA0;
                case 9:
                    oA0 = api.d8.ProtoBuf$x.PUBLIC;
                    return oA0;
                case 10:
                    oA0 = api.d8.ProtoBuf$x.PROTECTED;
                    return oA0;
                case 11:
                    oA0 = api.d8.ProtoBuf$x.PRIVATE;
                    return oA0;
                case 12:
                    oA0 = api.d8.ProtoBuf$x.INTERNAL;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld8/x; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$x.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$x.class);
        return arg1;
    }

    /** values()[Ld8/x; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d8.ProtoBuf$x.$VALUES;
        o0 = ((api.arrays.api_d8_x$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$x[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d8.ProtoBuf$x) self).value;
        return i0;
    }
}
