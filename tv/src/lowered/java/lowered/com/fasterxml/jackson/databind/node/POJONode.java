package lowered.com.fasterxml.jackson.databind.node;

/** POJONode.java (com.fasterxml.jackson.databind.node.POJONode) */
public final class POJONode {
    public static final long serialVersionUID = 2L;
    /** Ljava/lang/Object; */
    public Object _value;

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value = arg1;
        return;
    }

    /** _pojoEquals(Lcom/fasterxml/jackson/databind/node/POJONode;)Z */
    public static int _pojoEquals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.POJONode) arg1)._value;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.POJONode) arg1)._value;
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** asBoolean(Z)Z */
    public static int asBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    arg1 = ((api.java.lang.Boolean) o0).booleanValue();
                case 3:
                    return arg1;
            }
        }
    }

    /** asDouble(D)D */
    public static double asDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    bits1 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                case 2:
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** asInt(I)I */
    public static int asInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) o0).intValue();
                case 2:
                    return arg1;
            }
        }
    }

    /** asLong(J)J */
    public static long asLong(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) o0).longValue();
                case 2:
                    return arg1;
            }
        }
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "null";
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.Object) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }

    /** asText(Ljava/lang/String;)Ljava/lang/String; */
    public static Object asText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) o0).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        return o0;
    }

    /** binaryValue()[B */
    public static Object binaryValue(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    i1 = (o0 instanceof byte[] ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self).$parent$binaryValue();
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.POJONode ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.POJONode.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._pojoEquals(arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.POJO;
        return o0;
    }

    /** getPojo()Ljava/lang/Object; */
    public static Object getPojo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) self)._value;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).defaultSerializeNull(arg1);
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.JsonSerializable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializable.class);
                    ((api.com.fasterxml.jackson.databind.JsonSerializable) o0).serialize(arg1, arg2);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).defaultSerializeValue(o0, arg1);
                case 5:
                    return;
            }
        }
    }
}
