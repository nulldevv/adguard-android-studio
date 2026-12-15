package lowered.com.fasterxml.jackson.databind.jsonFormatVisitors;

/** JsonFormatTypes.java (com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) */
public final class JsonFormatTypes {
    /** [Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object ANY;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object ARRAY;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object BOOLEAN;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object INTEGER;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object NULL;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object NUMBER;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object OBJECT;
    /** Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object STRING;
    /** Ljava/util/Map; */
    public static Object _byLCName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o1 = "STRING";
                    i8 = 0;
                    o8 = null;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o0).$init(o1, i8);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.STRING = o0;
                    o1 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o2 = "NUMBER";
                    i3 = 1;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o1).$init(o2, i3);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.NUMBER = o1;
                    o2 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o3 = "INTEGER";
                    i4 = 2;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o2).$init(o3, i4);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.INTEGER = o2;
                    o3 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o4 = "BOOLEAN";
                    i5 = 3;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o3).$init(o4, i5);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.BOOLEAN = o3;
                    o4 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o5 = "OBJECT";
                    i6 = 4;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o4).$init(o5, i6);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.OBJECT = o4;
                    o5 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o6 = "ARRAY";
                    i7 = 5;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o5).$init(o6, i7);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.ARRAY = o5;
                    o6 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o7 = "NULL";
                    i9 = 6;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o6).$init(o7, i9);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.NULL = o6;
                    o7 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$allocate();
                    o9 = "ANY";
                    i10 = 7;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o7).$init(o9, i10);
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.ANY = o7;
                    o0 = new api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes[] {(api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o0, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o1, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o2, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o3, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o4, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o5, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o6, (api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes) o7};
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$VALUES = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes._byLCName = o0;
                    o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i8 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i8];
                    o3 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes._byLCName;
                    o4 = ((api.java.lang.Enum) o2).name();
                    o4 = ((api.java.lang.String) o4).toLowerCase();
                    ((api.java.util.Map) o3).put(o4, o2);
                    i8 = i8 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** forValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object forValue(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes._byLCName;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.class);
        return arg1;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_jsonFormatVisitors_JsonFormatTypes$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes[].class);
        return o0;
    }

    /** value()Ljava/lang/String; */
    public static Object value(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Enum) self).name();
        o0 = ((api.java.lang.String) o0).toLowerCase();
        return o0;
    }
}
