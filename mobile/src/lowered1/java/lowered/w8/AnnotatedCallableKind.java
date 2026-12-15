package lowered.w8;

/** AnnotatedCallableKind.java (w8.b) */
public final class AnnotatedCallableKind {
    /** [Lw8/b; */
    public static Object[] $VALUES;
    /** Lw8/b; */
    public static Object FUNCTION;
    /** Lw8/b; */
    public static Object PROPERTY;
    /** Lw8/b; */
    public static Object PROPERTY_GETTER;
    /** Lw8/b; */
    public static Object PROPERTY_SETTER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.w8.AnnotatedCallableKind.$allocate();
        o1 = "FUNCTION";
        i2 = 0;
        o2 = null;
        ((api.w8.AnnotatedCallableKind) o0).$init(o1, i2);
        api.w8.AnnotatedCallableKind.FUNCTION = o0;
        o1 = api.w8.AnnotatedCallableKind.$allocate();
        o2 = "PROPERTY";
        i3 = 1;
        ((api.w8.AnnotatedCallableKind) o1).$init(o2, i3);
        api.w8.AnnotatedCallableKind.PROPERTY = o1;
        o2 = api.w8.AnnotatedCallableKind.$allocate();
        o3 = "PROPERTY_GETTER";
        i4 = 2;
        ((api.w8.AnnotatedCallableKind) o2).$init(o3, i4);
        api.w8.AnnotatedCallableKind.PROPERTY_GETTER = o2;
        o3 = api.w8.AnnotatedCallableKind.$allocate();
        o4 = "PROPERTY_SETTER";
        i5 = 3;
        ((api.w8.AnnotatedCallableKind) o3).$init(o4, i5);
        api.w8.AnnotatedCallableKind.PROPERTY_SETTER = o3;
        o0 = new api.w8.AnnotatedCallableKind[] {(api.w8.AnnotatedCallableKind) o0, (api.w8.AnnotatedCallableKind) o1, (api.w8.AnnotatedCallableKind) o2, (api.w8.AnnotatedCallableKind) o3};
        api.w8.AnnotatedCallableKind.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lw8/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.w8.AnnotatedCallableKind.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.w8.AnnotatedCallableKind.class);
        return arg1;
    }

    /** values()[Lw8/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.w8.AnnotatedCallableKind.$VALUES;
        o0 = ((api.arrays.api_w8_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.w8.AnnotatedCallableKind[].class);
        return o0;
    }
}
