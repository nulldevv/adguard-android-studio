package lowered.p9;

/** p9.b */
public final class b {
    /** [Lp9/b; */
    public static Object[] $VALUES;
    /** Lp9/b; */
    public static Object DEBUG;
    /** Lp9/b; */
    public static Object ERROR;
    /** Lp9/b; */
    public static Object INFO;
    /** Lp9/b; */
    public static Object TRACE;
    /** Lp9/b; */
    public static Object WARN;
    public int levelInt;
    public String levelStr;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.p9.b.$allocate();
        i1 = 40;
        o2 = "ERROR";
        i3 = 0;
        o3 = null;
        ((api.p9.b) o0).$init(o2, i3, i1, o2);
        api.p9.b.ERROR = o0;
        o1 = api.p9.b.$allocate();
        i2 = 1;
        i4 = 30;
        o5 = "WARN";
        ((api.p9.b) o1).$init(o5, i2, i4, o5);
        api.p9.b.WARN = o1;
        o2 = api.p9.b.$allocate();
        i4 = 2;
        i5 = 20;
        o6 = "INFO";
        ((api.p9.b) o2).$init(o6, i4, i5, o6);
        api.p9.b.INFO = o2;
        o4 = api.p9.b.$allocate();
        i5 = 3;
        i6 = 10;
        o7 = "DEBUG";
        ((api.p9.b) o4).$init(o7, i5, i6, o7);
        api.p9.b.DEBUG = o4;
        o5 = api.p9.b.$allocate();
        o6 = "TRACE";
        i7 = 4;
        ((api.p9.b) o5).$init(o6, i7, i3, o6);
        api.p9.b.TRACE = o5;
        o0 = new api.p9.b[] {(api.p9.b) o0, (api.p9.b) o1, (api.p9.b) o2, (api.p9.b) o4, (api.p9.b) o5};
        api.p9.b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.p9.b) self).levelInt = arg3;
        ((api.p9.b) self).levelStr = arg4;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lp9/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.p9.b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.p9.b.class);
        return arg1;
    }

    /** values()[Lp9/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.p9.b.$VALUES;
        o0 = ((api.arrays.api_p9_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.p9.b[].class);
        return o0;
    }

    /** toInt()I */
    public static int toInt(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p9.b) self).levelInt;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p9.b) self).levelStr;
        return o0;
    }
}
