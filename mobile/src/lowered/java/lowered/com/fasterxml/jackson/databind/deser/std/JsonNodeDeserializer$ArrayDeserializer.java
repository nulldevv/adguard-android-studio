package lowered.com.fasterxml.jackson.databind.deser.std;

/** JsonNodeDeserializer.java (com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer) */
public final class JsonNodeDeserializer$ArrayDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/JsonNodeDeserializer$ArrayDeserializer; */
    public static Object _instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer._instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Boolean.TRUE;
        o1 = api.com.fasterxml.jackson.databind.node.ArrayNode.class;
        ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).$init(o1, o0);
        return;
    }

    /** getInstance()Lcom/fasterxml/jackson/databind/deser/std/JsonNodeDeserializer$ArrayDeserializer; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer._instance;
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, o0);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.node.ArrayNode.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/ArrayNode;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).updateArray(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    return arg1;
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.node.ArrayNode.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer$ArrayDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }
}
