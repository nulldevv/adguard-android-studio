package lowered.com.fasterxml.jackson.databind.node;

/** JsonNodeType.java (com.fasterxml.jackson.databind.node.JsonNodeType) */
public final class JsonNodeType {
    /** [Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object ARRAY;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object BINARY;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object BOOLEAN;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object MISSING;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object NULL;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object NUMBER;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object OBJECT;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object POJO;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object STRING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o1 = "ARRAY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.ARRAY = o0;
        o1 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o2 = "BINARY";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.BINARY = o1;
        o2 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o3 = "BOOLEAN";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.BOOLEAN = o2;
        o3 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o4 = "MISSING";
        i5 = 3;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o3).$init(o4, i5);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.MISSING = o3;
        o4 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o5 = "NULL";
        i6 = 4;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o4).$init(o5, i6);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.NULL = o4;
        o5 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o6 = "NUMBER";
        i7 = 5;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o5).$init(o6, i7);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.NUMBER = o5;
        o6 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o7 = "OBJECT";
        i8 = 6;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o6).$init(o7, i8);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.OBJECT = o6;
        o7 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o8 = "POJO";
        i9 = 7;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o7).$init(o8, i9);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.POJO = o7;
        o8 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$allocate();
        o9 = "STRING";
        i10 = 8;
        ((api.com.fasterxml.jackson.databind.node.JsonNodeType) o8).$init(o9, i10);
        api.com.fasterxml.jackson.databind.node.JsonNodeType.STRING = o8;
        o0 = new api.com.fasterxml.jackson.databind.node.JsonNodeType[] {(api.com.fasterxml.jackson.databind.node.JsonNodeType) o0, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o1, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o2, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o3, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o4, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o5, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o6, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o7, (api.com.fasterxml.jackson.databind.node.JsonNodeType) o8};
        api.com.fasterxml.jackson.databind.node.JsonNodeType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.JsonNodeType.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_node_JsonNodeType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.JsonNodeType[].class);
        return o0;
    }
}
