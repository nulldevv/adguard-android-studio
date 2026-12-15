package lowered.c5;

/** TinkFipsUtil.java (c5.b$b) */
public abstract class TinkFipsUtil$b {
    /** [Lc5/b$b; */
    public static Object[] $VALUES;
    /** Lc5/b$b; */
    public static Object ALGORITHM_NOT_FIPS;
    /** Lc5/b$b; */
    public static Object ALGORITHM_REQUIRES_BORINGCRYPTO;

    /** isCompatible()Z */
    public abstract boolean isCompatible();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.c5.TinkFipsUtil$b$a.$allocate();
        o1 = "ALGORITHM_NOT_FIPS";
        i2 = 0;
        o2 = null;
        ((api.c5.TinkFipsUtil$b$a) o0).$init(o1, i2);
        api.c5.TinkFipsUtil$b.ALGORITHM_NOT_FIPS = o0;
        o1 = api.c5.TinkFipsUtil$b$b.$allocate();
        o3 = "ALGORITHM_REQUIRES_BORINGCRYPTO";
        i4 = 1;
        ((api.c5.TinkFipsUtil$b$b) o1).$init(o3, i4);
        api.c5.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO = o1;
        i3 = 2;
        o3 = new api.c5.TinkFipsUtil$b[i3];
        ((Object[]) o3)[i2] = o0;
        ((Object[]) o3)[i4] = o1;
        api.c5.TinkFipsUtil$b.$VALUES = o3;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILc5/b$a;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.c5.TinkFipsUtil$b) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lc5/b$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c5.TinkFipsUtil$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.c5.TinkFipsUtil$b.class);
        return arg1;
    }

    /** values()[Lc5/b$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.c5.TinkFipsUtil$b.$VALUES;
        o0 = ((api.arrays.api_c5_b$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.c5.TinkFipsUtil$b[].class);
        return o0;
    }
}
