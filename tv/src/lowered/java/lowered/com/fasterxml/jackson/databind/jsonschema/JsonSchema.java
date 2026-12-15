package lowered.com.fasterxml.jackson.databind.jsonschema;

/** JsonSchema.java (com.fasterxml.jackson.databind.jsonschema.JsonSchema) */
public final class JsonSchema {
    /** Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public Object schema;

    /** <init>(Lcom/fasterxml/jackson/databind/node/ObjectNode;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) self).schema = arg1;
        return;
    }

    /** getDefaultSchemaNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getDefaultSchemaNode() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeFactory.instance;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).objectNode();
        o1 = "type";
        o2 = "any";
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).put(o1, o2);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.databind.jsonschema.JsonSchema ? 1 : 0);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.class);
                    o2 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) self).schema;
                    if (o2 != null) { block = 11; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) arg1).schema;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) arg1).schema;
                    iA1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o2).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getSchemaNode()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object getSchemaNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) self).schema;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) self).schema;
        i0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) self).schema;
        o0 = ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) o0).$toString();
        return o0;
    }
}
