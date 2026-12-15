package lowered.s2;

/** UnlockButtonVariant.kt (s2.x) */
public final class UnlockButtonVariant {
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
        o0 = api.s2.UnlockButtonVariant.Trial;
        o1 = api.s2.UnlockButtonVariant.Buy;
        o0 = new api.s2.UnlockButtonVariant[] {(api.s2.UnlockButtonVariant) o0, (api.s2.UnlockButtonVariant) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.s2.UnlockButtonVariant.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.e.l.kB;
        o3 = "Trial";
        ((api.s2.UnlockButtonVariant) o0).$init(o3, i1, i2);
        api.s2.UnlockButtonVariant.Trial = o0;
        o0 = api.s2.UnlockButtonVariant.$allocate();
        i1 = 1;
        i2 = api.e.l.jB;
        o3 = "Buy";
        ((api.s2.UnlockButtonVariant) o0).$init(o3, i1, i2);
        api.s2.UnlockButtonVariant.Buy = o0;
        o0 = api.s2.UnlockButtonVariant.$values();
        api.s2.UnlockButtonVariant.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.s2.UnlockButtonVariant.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.s2.UnlockButtonVariant) self).titleRes = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.s2.UnlockButtonVariant.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Ls2/x; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.s2.UnlockButtonVariant.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.s2.UnlockButtonVariant.class);
        return arg1;
    }

    /** values()[Ls2/x; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.s2.UnlockButtonVariant.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.s2.UnlockButtonVariant[].class);
        return o0;
    }

    /** getTitleRes()I */
    public static int getTitleRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s2.UnlockButtonVariant) self).titleRes;
        return i0;
    }
}
