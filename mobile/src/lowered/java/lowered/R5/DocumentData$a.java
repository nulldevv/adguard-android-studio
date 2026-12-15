package lowered.R5;

/** DocumentData.java (R5.b$a) */
public final class DocumentData$a {
    /** [LR5/b$a; */
    public static Object[] $VALUES;
    /** LR5/b$a; */
    public static Object CENTER;
    /** LR5/b$a; */
    public static Object LEFT_ALIGN;
    /** LR5/b$a; */
    public static Object RIGHT_ALIGN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.R5.DocumentData$a.$allocate();
        o1 = "LEFT_ALIGN";
        i2 = 0;
        o2 = null;
        ((api.R5.DocumentData$a) o0).$init(o1, i2);
        api.R5.DocumentData$a.LEFT_ALIGN = o0;
        o1 = api.R5.DocumentData$a.$allocate();
        o2 = "RIGHT_ALIGN";
        i3 = 1;
        ((api.R5.DocumentData$a) o1).$init(o2, i3);
        api.R5.DocumentData$a.RIGHT_ALIGN = o1;
        o2 = api.R5.DocumentData$a.$allocate();
        o3 = "CENTER";
        i4 = 2;
        ((api.R5.DocumentData$a) o2).$init(o3, i4);
        api.R5.DocumentData$a.CENTER = o2;
        o0 = new api.R5.DocumentData$a[] {(api.R5.DocumentData$a) o0, (api.R5.DocumentData$a) o1, (api.R5.DocumentData$a) o2};
        api.R5.DocumentData$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LR5/b$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.R5.DocumentData$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.R5.DocumentData$a.class);
        return arg1;
    }

    /** values()[LR5/b$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.R5.DocumentData$a.$VALUES;
        o0 = ((api.arrays.api_R5_b$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.R5.DocumentData$a[].class);
        return o0;
    }
}
