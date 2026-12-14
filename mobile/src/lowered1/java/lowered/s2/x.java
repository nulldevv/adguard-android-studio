package lowered.s2;

/** s2.x */
public final class x {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Ls2/x; */
    public static Object[] $VALUES;
    /** Ls2/x; */
    public static Object Buy;
    /** Ls2/x; */
    public static Object Trial;
    public int titleRes;

    /** $values()[Ls2/x; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.s2.x.Trial;
        o1 = api.s2.x.Buy;
        o0 = new api.s2.x[] {(api.s2.x) o0, (api.s2.x) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.s2.x.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.e.l.kB;
        o3 = "Trial";
        ((api.s2.x) o0).$init(o3, i1, i2);
        api.s2.x.Trial = o0;
        o0 = api.s2.x.$allocate();
        i1 = 1;
        i2 = api.e.l.jB;
        o3 = "Buy";
        ((api.s2.x) o0).$init(o3, i1, i2);
        api.s2.x.Buy = o0;
        o0 = api.s2.x.$values();
        api.s2.x.$VALUES = o0;
        o0 = api.m7.b.a(o0);
        api.s2.x.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.s2.x) self).titleRes = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.s2.x.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Ls2/x; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.s2.x.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.s2.x.class);
        return arg1;
    }

    /** values()[Ls2/x; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.s2.x.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.s2.x[].class);
        return o0;
    }

    /** getTitleRes()I */
    public static int getTitleRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s2.x) self).titleRes;
        return i0;
    }
}
