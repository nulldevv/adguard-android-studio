package lowered.com.fasterxml.jackson.core;

/** JsonParser.java (com.fasterxml.jackson.core.JsonParser$NumberType) */
public final class JsonParser$NumberType {
    /** [Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object BIG_DECIMAL;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object BIG_INTEGER;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object DOUBLE;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object FLOAT;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object INT;
    /** Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object LONG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o1 = "INT";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o0).$init(o1, i2);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.INT = o0;
        o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o2 = "LONG";
        i3 = 1;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o1).$init(o2, i3);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG = o1;
        o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o3 = "BIG_INTEGER";
        i4 = 2;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o2).$init(o3, i4);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER = o2;
        o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o4 = "FLOAT";
        i5 = 3;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o3).$init(o4, i5);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT = o3;
        o4 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o5 = "DOUBLE";
        i6 = 4;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o4).$init(o5, i6);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE = o4;
        o5 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$allocate();
        o6 = "BIG_DECIMAL";
        i7 = 5;
        ((api.com.fasterxml.jackson.core.JsonParser$NumberType) o5).$init(o6, i7);
        api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL = o5;
        o0 = new api.com.fasterxml.jackson.core.JsonParser$NumberType[] {(api.com.fasterxml.jackson.core.JsonParser$NumberType) o0, (api.com.fasterxml.jackson.core.JsonParser$NumberType) o1, (api.com.fasterxml.jackson.core.JsonParser$NumberType) o2, (api.com.fasterxml.jackson.core.JsonParser$NumberType) o3, (api.com.fasterxml.jackson.core.JsonParser$NumberType) o4, (api.com.fasterxml.jackson.core.JsonParser$NumberType) o5};
        api.com.fasterxml.jackson.core.JsonParser$NumberType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonParser$NumberType.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonParser$NumberType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonParser$NumberType[].class);
        return o0;
    }
}
