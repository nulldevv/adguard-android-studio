package lowered.com.fasterxml.jackson.databind.util;

/** AccessPattern.java (com.fasterxml.jackson.databind.util.AccessPattern) */
public final class AccessPattern {
    /** [Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object ALWAYS_NULL;
    /** Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object CONSTANT;
    /** Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object DYNAMIC;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.$allocate();
        o1 = "ALWAYS_NULL";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.util.AccessPattern) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL = o0;
        o1 = api.com.fasterxml.jackson.databind.util.AccessPattern.$allocate();
        o2 = "CONSTANT";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.util.AccessPattern) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT = o1;
        o2 = api.com.fasterxml.jackson.databind.util.AccessPattern.$allocate();
        o3 = "DYNAMIC";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.util.AccessPattern) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC = o2;
        o0 = new api.com.fasterxml.jackson.databind.util.AccessPattern[] {(api.com.fasterxml.jackson.databind.util.AccessPattern) o0, (api.com.fasterxml.jackson.databind.util.AccessPattern) o1, (api.com.fasterxml.jackson.databind.util.AccessPattern) o2};
        api.com.fasterxml.jackson.databind.util.AccessPattern.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.util.AccessPattern.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_util_AccessPattern$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.util.AccessPattern[].class);
        return o0;
    }
}
