package lowered.N4;

/** DocumentData.java (N4.b$a) */
public final class DocumentData$a {
    /** [LN4/b$a; */
    public static Object[] $VALUES;
    /** LN4/b$a; */
    public static Object CENTER;
    /** LN4/b$a; */
    public static Object LEFT_ALIGN;
    /** LN4/b$a; */
    public static Object RIGHT_ALIGN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.N4.DocumentData$a.$allocate();
        o1 = "LEFT_ALIGN";
        i2 = 0;
        o2 = null;
        ((api.N4.DocumentData$a) o0).$init(o1, i2);
        api.N4.DocumentData$a.LEFT_ALIGN = o0;
        o1 = api.N4.DocumentData$a.$allocate();
        o2 = "RIGHT_ALIGN";
        i3 = 1;
        ((api.N4.DocumentData$a) o1).$init(o2, i3);
        api.N4.DocumentData$a.RIGHT_ALIGN = o1;
        o2 = api.N4.DocumentData$a.$allocate();
        o3 = "CENTER";
        i4 = 2;
        ((api.N4.DocumentData$a) o2).$init(o3, i4);
        api.N4.DocumentData$a.CENTER = o2;
        o0 = new api.N4.DocumentData$a[] {(api.N4.DocumentData$a) o0, (api.N4.DocumentData$a) o1, (api.N4.DocumentData$a) o2};
        api.N4.DocumentData$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LN4/b$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.N4.DocumentData$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.N4.DocumentData$a.class);
        return arg1;
    }

    /** values()[LN4/b$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.N4.DocumentData$a.$VALUES;
        o0 = ((api.arrays.api_N4_b$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.N4.DocumentData$a[].class);
        return o0;
    }
}
