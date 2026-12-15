package lowered.o7;

/** JvmProtoBuf.java (o7.a$e$c$c) */
public final class JvmProtoBuf$e$c$c {
    /** [Lo7/a$e$c$c; */
    public static Object[] $VALUES;
    /** Lo7/a$e$c$c; */
    public static Object DESC_TO_CLASS_ID;
    /** Lo7/a$e$c$c; */
    public static Object INTERNAL_TO_CLASS_ID;
    /** Lo7/a$e$c$c; */
    public static Object NONE;
    /** Ls7/j$b; */
    public static Object internalValueMap;
    public int value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.o7.JvmProtoBuf$e$c$c.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.o7.JvmProtoBuf$e$c$c) o0).$init(o1, i2, i2, i2);
        api.o7.JvmProtoBuf$e$c$c.NONE = o0;
        o1 = api.o7.JvmProtoBuf$e$c$c.$allocate();
        o2 = "INTERNAL_TO_CLASS_ID";
        i3 = 1;
        ((api.o7.JvmProtoBuf$e$c$c) o1).$init(o2, i3, i3, i3);
        api.o7.JvmProtoBuf$e$c$c.INTERNAL_TO_CLASS_ID = o1;
        o2 = api.o7.JvmProtoBuf$e$c$c.$allocate();
        o3 = "DESC_TO_CLASS_ID";
        i4 = 2;
        ((api.o7.JvmProtoBuf$e$c$c) o2).$init(o3, i4, i4, i4);
        api.o7.JvmProtoBuf$e$c$c.DESC_TO_CLASS_ID = o2;
        o0 = new api.o7.JvmProtoBuf$e$c$c[] {(api.o7.JvmProtoBuf$e$c$c) o0, (api.o7.JvmProtoBuf$e$c$c) o1, (api.o7.JvmProtoBuf$e$c$c) o2};
        api.o7.JvmProtoBuf$e$c$c.$VALUES = o0;
        o0 = api.o7.JvmProtoBuf$e$c$c$a.$allocate();
        ((api.o7.JvmProtoBuf$e$c$c$a) o0).$init();
        api.o7.JvmProtoBuf$e$c$c.internalValueMap = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.o7.JvmProtoBuf$e$c$c) self).value = arg4;
        return;
    }

    /** valueOf(I)Lo7/a$e$c$c; */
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
                    oA0 = api.o7.JvmProtoBuf$e$c$c.DESC_TO_CLASS_ID;
                    return oA0;
                case 5:
                    oA0 = api.o7.JvmProtoBuf$e$c$c.INTERNAL_TO_CLASS_ID;
                    return oA0;
                case 6:
                    oA0 = api.o7.JvmProtoBuf$e$c$c.NONE;
                    return oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lo7/a$e$c$c; */
    public static Object valueOf$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$c$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.o7.JvmProtoBuf$e$c$c.class);
        return arg1;
    }

    /** values()[Lo7/a$e$c$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$e$c$c.$VALUES;
        o0 = ((api.arrays.api_o7_a$e$c$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.o7.JvmProtoBuf$e$c$c[].class);
        return o0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o7.JvmProtoBuf$e$c$c) self).value;
        return i0;
    }
}
