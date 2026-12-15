package lowered.com.fasterxml.jackson.databind.deser.std;

/** JsonNodeDeserializer.java (com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer) */
public final class JsonNodeDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/JsonNodeDeserializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.JsonNode.class;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$init(o0, o1);
        return;
    }

    /** getDeserializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getDeserializer(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.node.ObjectNode.class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ObjectDeserializer.getInstance();
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.node.ArrayNode.class;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer.getInstance();
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer.instance;
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, o0);
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$parent$deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getNullValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getNodeFactory();
        arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).nullNode();
        return arg1;
    }

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getNullValue$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer) self).getNullValue(arg1);
        return arg1;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$parent$isCachable();
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$parent$logicalType();
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$parent$supportsUpdate(arg1);
        return arg1;
    }
}
