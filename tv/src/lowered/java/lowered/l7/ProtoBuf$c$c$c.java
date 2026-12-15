package lowered.l7;

/** ProtoBuf.java (l7.c$c) */
public final class ProtoBuf$c$c$c {
    /** [Ll7/c$c; */
    public static Object[] $VALUES;
    /** Ll7/c$c; */
    public static Object ANNOTATION_CLASS;
    /** Ll7/c$c; */
    public static Object CLASS;
    /** Ll7/c$c; */
    public static Object COMPANION_OBJECT;
    /** Ll7/c$c; */
    public static Object ENUM_CLASS;
    /** Ll7/c$c; */
    public static Object ENUM_ENTRY;
    /** Ll7/c$c; */
    public static Object INTERFACE;
    /** Ll7/c$c; */
    public static Object OBJECT;
    /** Ls7/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.l7.ProtoBuf$c$c$c.$allocate();
        o1 = "CLASS";
        i2 = 0;
        o2 = null;
        ((api.l7.ProtoBuf$c$c$c) o0).$init(o1, i2, i2, i2);
        api.l7.ProtoBuf$c$c$c.CLASS = o0;
        o1 = api.l7.ProtoBuf$c$c$c.$allocate();
        o2 = "INTERFACE";
        i3 = 1;
        ((api.l7.ProtoBuf$c$c$c) o1).$init(o2, i3, i3, i3);
        api.l7.ProtoBuf$c$c$c.INTERFACE = o1;
        o2 = api.l7.ProtoBuf$c$c$c.$allocate();
        o3 = "ENUM_CLASS";
        i4 = 2;
        ((api.l7.ProtoBuf$c$c$c) o2).$init(o3, i4, i4, i4);
        api.l7.ProtoBuf$c$c$c.ENUM_CLASS = o2;
        o3 = api.l7.ProtoBuf$c$c$c.$allocate();
        o4 = "ENUM_ENTRY";
        i5 = 3;
        ((api.l7.ProtoBuf$c$c$c) o3).$init(o4, i5, i5, i5);
        api.l7.ProtoBuf$c$c$c.ENUM_ENTRY = o3;
        o4 = api.l7.ProtoBuf$c$c$c.$allocate();
        o5 = "ANNOTATION_CLASS";
        i6 = 4;
        ((api.l7.ProtoBuf$c$c$c) o4).$init(o5, i6, i6, i6);
        api.l7.ProtoBuf$c$c$c.ANNOTATION_CLASS = o4;
        o5 = api.l7.ProtoBuf$c$c$c.$allocate();
        o6 = "OBJECT";
        i7 = 5;
        ((api.l7.ProtoBuf$c$c$c) o5).$init(o6, i7, i7, i7);
        api.l7.ProtoBuf$c$c$c.OBJECT = o5;
        o6 = api.l7.ProtoBuf$c$c$c.$allocate();
        o7 = "COMPANION_OBJECT";
        i8 = 6;
        ((api.l7.ProtoBuf$c$c$c) o6).$init(o7, i8, i8, i8);
        api.l7.ProtoBuf$c$c$c.COMPANION_OBJECT = o6;
        o0 = new api.l7.ProtoBuf$c$c$c[] {(api.l7.ProtoBuf$c$c$c) o0, (api.l7.ProtoBuf$c$c$c) o1, (api.l7.ProtoBuf$c$c$c) o2, (api.l7.ProtoBuf$c$c$c) o3, (api.l7.ProtoBuf$c$c$c) o4, (api.l7.ProtoBuf$c$c$c) o5, (api.l7.ProtoBuf$c$c$c) o6};
        api.l7.ProtoBuf$c$c$c.$VALUES = o0;
        o0 = api.l7.ProtoBuf$c$a$c$c$a.$allocate();
        ((api.l7.ProtoBuf$c$a$c$c$a) o0).$init();
        api.l7.ProtoBuf$c$c$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.l7.ProtoBuf$c$c$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Ll7/c$c; */
    public static Object valueOf(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 0: block = 8; continue;
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 2:
                    oA0 = api.l7.ProtoBuf$c$c$c.COMPANION_OBJECT;
                    return oA0;
                case 3:
                    oA0 = api.l7.ProtoBuf$c$c$c.OBJECT;
                    return oA0;
                case 4:
                    oA0 = api.l7.ProtoBuf$c$c$c.ANNOTATION_CLASS;
                    return oA0;
                case 5:
                    oA0 = api.l7.ProtoBuf$c$c$c.ENUM_ENTRY;
                    return oA0;
                case 6:
                    oA0 = api.l7.ProtoBuf$c$c$c.ENUM_CLASS;
                    return oA0;
                case 7:
                    oA0 = api.l7.ProtoBuf$c$c$c.INTERFACE;
                    return oA0;
                case 8:
                    oA0 = api.l7.ProtoBuf$c$c$c.CLASS;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ll7/c$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$c$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$c$c$c.class);
        return arg1;
    }

    /** values()[Ll7/c$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l7.ProtoBuf$c$c$c.$VALUES;
        o0 = ((api.arrays.api_l7_c$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$c$c$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l7.ProtoBuf$c$c$c) self).value;
        return i0;
    }
}
