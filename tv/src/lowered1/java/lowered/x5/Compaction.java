package lowered.x5;

/** Compaction.java (x5.c) */
public final class Compaction {
    /** [Lx5/c; */
    public static Object[] $VALUES;
    /** Lx5/c; */
    public static Object AUTO;
    /** Lx5/c; */
    public static Object BYTE;
    /** Lx5/c; */
    public static Object NUMERIC;
    /** Lx5/c; */
    public static Object TEXT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.x5.Compaction.$allocate();
        o1 = "AUTO";
        i2 = 0;
        o2 = null;
        ((api.x5.Compaction) o0).$init(o1, i2);
        api.x5.Compaction.AUTO = o0;
        o1 = api.x5.Compaction.$allocate();
        o2 = "TEXT";
        i3 = 1;
        ((api.x5.Compaction) o1).$init(o2, i3);
        api.x5.Compaction.TEXT = o1;
        o2 = api.x5.Compaction.$allocate();
        o3 = "BYTE";
        i4 = 2;
        ((api.x5.Compaction) o2).$init(o3, i4);
        api.x5.Compaction.BYTE = o2;
        o3 = api.x5.Compaction.$allocate();
        o4 = "NUMERIC";
        i5 = 3;
        ((api.x5.Compaction) o3).$init(o4, i5);
        api.x5.Compaction.NUMERIC = o3;
        o0 = new api.x5.Compaction[] {(api.x5.Compaction) o0, (api.x5.Compaction) o1, (api.x5.Compaction) o2, (api.x5.Compaction) o3};
        api.x5.Compaction.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lx5/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.x5.Compaction.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.x5.Compaction.class);
        return arg1;
    }

    /** values()[Lx5/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.x5.Compaction.$VALUES;
        o0 = ((api.arrays.api_x5_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.x5.Compaction[].class);
        return o0;
    }
}
