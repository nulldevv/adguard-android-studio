package lowered.Q4;

/** Q4.e$a */
public final class e$a {
    /** [LQ4/e$a; */
    public static Object[] $VALUES;
    /** LQ4/e$a; */
    public static Object IMAGE;
    /** LQ4/e$a; */
    public static Object NULL;
    /** LQ4/e$a; */
    public static Object PRE_COMP;
    /** LQ4/e$a; */
    public static Object SHAPE;
    /** LQ4/e$a; */
    public static Object SOLID;
    /** LQ4/e$a; */
    public static Object TEXT;
    /** LQ4/e$a; */
    public static Object UNKNOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.Q4.e$a.$allocate();
        o1 = "PRE_COMP";
        i2 = 0;
        o2 = null;
        ((api.Q4.e$a) o0).$init(o1, i2);
        api.Q4.e$a.PRE_COMP = o0;
        o1 = api.Q4.e$a.$allocate();
        o2 = "SOLID";
        i3 = 1;
        ((api.Q4.e$a) o1).$init(o2, i3);
        api.Q4.e$a.SOLID = o1;
        o2 = api.Q4.e$a.$allocate();
        o3 = "IMAGE";
        i4 = 2;
        ((api.Q4.e$a) o2).$init(o3, i4);
        api.Q4.e$a.IMAGE = o2;
        o3 = api.Q4.e$a.$allocate();
        o4 = "NULL";
        i5 = 3;
        ((api.Q4.e$a) o3).$init(o4, i5);
        api.Q4.e$a.NULL = o3;
        o4 = api.Q4.e$a.$allocate();
        o5 = "SHAPE";
        i6 = 4;
        ((api.Q4.e$a) o4).$init(o5, i6);
        api.Q4.e$a.SHAPE = o4;
        o5 = api.Q4.e$a.$allocate();
        o6 = "TEXT";
        i7 = 5;
        ((api.Q4.e$a) o5).$init(o6, i7);
        api.Q4.e$a.TEXT = o5;
        o6 = api.Q4.e$a.$allocate();
        o7 = "UNKNOWN";
        i8 = 6;
        ((api.Q4.e$a) o6).$init(o7, i8);
        api.Q4.e$a.UNKNOWN = o6;
        o0 = new api.Q4.e$a[] {(api.Q4.e$a) o0, (api.Q4.e$a) o1, (api.Q4.e$a) o2, (api.Q4.e$a) o3, (api.Q4.e$a) o4, (api.Q4.e$a) o5, (api.Q4.e$a) o6};
        api.Q4.e$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LQ4/e$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Q4.e$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.Q4.e$a.class);
        return arg1;
    }

    /** values()[LQ4/e$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.Q4.e$a.$VALUES;
        o0 = ((api.arrays.api_Q4_e$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.Q4.e$a[].class);
        return o0;
    }
}
