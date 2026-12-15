package lowered.com.fasterxml.jackson.databind;

/** ObjectMapper.java (com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) */
public final class ObjectMapper$DefaultTyping {
    /** [Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object EVERYTHING;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object JAVA_LANG_OBJECT;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object NON_CONCRETE_AND_ARRAYS;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object NON_FINAL;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object OBJECT_AND_NON_CONCRETE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$allocate();
        o1 = "JAVA_LANG_OBJECT";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.JAVA_LANG_OBJECT = o0;
        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$allocate();
        o2 = "OBJECT_AND_NON_CONCRETE";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.OBJECT_AND_NON_CONCRETE = o1;
        o2 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$allocate();
        o3 = "NON_CONCRETE_AND_ARRAYS";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.NON_CONCRETE_AND_ARRAYS = o2;
        o3 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$allocate();
        o4 = "NON_FINAL";
        i5 = 3;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o3).$init(o4, i5);
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.NON_FINAL = o3;
        o4 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$allocate();
        o5 = "EVERYTHING";
        i6 = 4;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o4).$init(o5, i6);
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.EVERYTHING = o4;
        o0 = new api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping[] {(api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o0, (api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o1, (api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o2, (api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o3, (api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping) o4};
        api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_ObjectMapper$DefaultTyping$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping[].class);
        return o0;
    }
}
