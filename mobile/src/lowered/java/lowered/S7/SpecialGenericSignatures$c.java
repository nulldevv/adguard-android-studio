package lowered.S7;

/** SpecialGenericSignatures.kt (S7.I$c) */
public final class SpecialGenericSignatures$c {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LS7/I$c; */
    public static Object[] $VALUES;
    /** LS7/I$c; */
    public static Object FALSE;
    /** LS7/I$c; */
    public static Object INDEX;
    /** LS7/I$c; */
    public static Object MAP_GET_OR_DEFAULT;
    /** LS7/I$c; */
    public static Object NULL;
    /** Ljava/lang/Object; */
    public Object defaultValue;

    /** $values()[LS7/I$c; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.S7.SpecialGenericSignatures$c.NULL;
        o1 = api.S7.SpecialGenericSignatures$c.INDEX;
        o2 = api.S7.SpecialGenericSignatures$c.FALSE;
        o3 = api.S7.SpecialGenericSignatures$c.MAP_GET_OR_DEFAULT;
        o0 = new api.S7.SpecialGenericSignatures$c[] {(api.S7.SpecialGenericSignatures$c) o0, (api.S7.SpecialGenericSignatures$c) o1, (api.S7.SpecialGenericSignatures$c) o2, (api.S7.SpecialGenericSignatures$c) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.S7.SpecialGenericSignatures$c.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o3 = "NULL";
        ((api.S7.SpecialGenericSignatures$c) o0).$init(o3, i1, o2);
        api.S7.SpecialGenericSignatures$c.NULL = o0;
        o0 = api.S7.SpecialGenericSignatures$c.$allocate();
        i1 = -1;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "INDEX";
        i3 = 1;
        ((api.S7.SpecialGenericSignatures$c) o0).$init(o2, i3, o1);
        api.S7.SpecialGenericSignatures$c.INDEX = o0;
        o0 = api.S7.SpecialGenericSignatures$c.$allocate();
        o1 = api.java.lang.Boolean.FALSE;
        o2 = "FALSE";
        i3 = 2;
        ((api.S7.SpecialGenericSignatures$c) o0).$init(o2, i3, o1);
        api.S7.SpecialGenericSignatures$c.FALSE = o0;
        o0 = api.S7.SpecialGenericSignatures$c$a.$allocate();
        o1 = "MAP_GET_OR_DEFAULT";
        i2 = 3;
        ((api.S7.SpecialGenericSignatures$c$a) o0).$init(o1, i2);
        api.S7.SpecialGenericSignatures$c.MAP_GET_OR_DEFAULT = o0;
        o0 = api.S7.SpecialGenericSignatures$c.$values();
        api.S7.SpecialGenericSignatures$c.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.S7.SpecialGenericSignatures$c.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.S7.SpecialGenericSignatures$c) self).defaultValue = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/Object;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.S7.SpecialGenericSignatures$c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** valueOf(Ljava/lang/String;)LS7/I$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.S7.SpecialGenericSignatures$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.S7.SpecialGenericSignatures$c.class);
        return arg1;
    }

    /** values()[LS7/I$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.S7.SpecialGenericSignatures$c.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.S7.SpecialGenericSignatures$c[].class);
        return o0;
    }
}
