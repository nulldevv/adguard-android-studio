package lowered.l8;

/** DescriptorRenderer.kt (l8.m) */
public abstract class DescriptorRenderer$m {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Ll8/m; */
    public static Object[] $VALUES;
    /** Ll8/m; */
    public static Object HTML;
    /** Ll8/m; */
    public static Object PLAIN;

    /** escape(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String escape(String arg1);

    /** $values()[Ll8/m; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l8.DescriptorRenderer$m.PLAIN;
        o1 = api.l8.DescriptorRenderer$m.HTML;
        o0 = new api.l8.DescriptorRenderer$m[] {(api.l8.DescriptorRenderer$m) o0, (api.l8.DescriptorRenderer$m) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.l8.DescriptorRenderer$b$m$b.$allocate();
        o1 = "PLAIN";
        i2 = 0;
        o2 = null;
        ((api.l8.DescriptorRenderer$b$m$b) o0).$init(o1, i2);
        api.l8.DescriptorRenderer$m.PLAIN = o0;
        o0 = api.l8.DescriptorRenderer$a$m$a.$allocate();
        o1 = "HTML";
        i2 = 1;
        ((api.l8.DescriptorRenderer$a$m$a) o0).$init(o1, i2);
        api.l8.DescriptorRenderer$m.HTML = o0;
        o0 = api.l8.DescriptorRenderer$m.$values();
        api.l8.DescriptorRenderer$m.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.l8.DescriptorRenderer$m.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRenderer$m) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Ll8/m; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l8.DescriptorRenderer$m.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l8.DescriptorRenderer$m.class);
        return arg1;
    }

    /** values()[Ll8/m; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l8.DescriptorRenderer$m.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l8.DescriptorRenderer$m[].class);
        return o0;
    }
}
