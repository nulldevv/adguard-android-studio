package lowered.l9;

/** Document.java (l9.f$b) */
public final class Document$b {
    /** [Ll9/f$b; */
    public static Object[] $VALUES;
    /** Ll9/f$b; */
    public static Object limitedQuirks;
    /** Ll9/f$b; */
    public static Object noQuirks;
    /** Ll9/f$b; */
    public static Object quirks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.l9.Document$b.$allocate();
        o1 = "noQuirks";
        i2 = 0;
        o2 = null;
        ((api.l9.Document$b) o0).$init(o1, i2);
        api.l9.Document$b.noQuirks = o0;
        o1 = api.l9.Document$b.$allocate();
        o2 = "quirks";
        i3 = 1;
        ((api.l9.Document$b) o1).$init(o2, i3);
        api.l9.Document$b.quirks = o1;
        o2 = api.l9.Document$b.$allocate();
        o3 = "limitedQuirks";
        i4 = 2;
        ((api.l9.Document$b) o2).$init(o3, i4);
        api.l9.Document$b.limitedQuirks = o2;
        o0 = new api.l9.Document$b[] {(api.l9.Document$b) o0, (api.l9.Document$b) o1, (api.l9.Document$b) o2};
        api.l9.Document$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Ll9/f$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Document$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l9.Document$b.class);
        return arg1;
    }

    /** values()[Ll9/f$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l9.Document$b.$VALUES;
        o0 = ((api.arrays.api_l9_f$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l9.Document$b[].class);
        return o0;
    }
}
