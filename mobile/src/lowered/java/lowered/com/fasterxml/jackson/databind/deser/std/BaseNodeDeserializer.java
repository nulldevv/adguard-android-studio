package lowered.com.fasterxml.jackson.databind.deser.std;

/** JsonNodeDeserializer.java (com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) */
public final class BaseNodeDeserializer {
    /** Ljava/lang/Boolean; */
    public Object _supportsUpdates;

    /** <init>(Ljava/lang/Class;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._supportsUpdates = arg2;
        return;
    }

    /** _fromEmbedded(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _fromEmbedded(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).nullNode();
                    return arg1;
                case 2:
                    arg2 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = byte[].class;
                    if (arg2 != o0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).binaryNode(arg1);
                    return arg1;
                case 4:
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.databind.util.RawValue ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.util.RawValue.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).rawValueNode(arg1);
                    return arg1;
                case 6:
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.databind.JsonNode ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).pojoNode(arg1);
                    return arg1;
            }
        }
    }

    /** _fromFloat(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _fromFloat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(arg1);
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o1);
                    if (iA2 == 0) { block = 6; continue; }
                case 3:
                    iA2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isNaN();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(Double.longBitsToDouble(lA1));
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(arg1);
                    return arg1;
                case 6:
                    arg2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                    if (o0 != arg2) { block = 8; continue; }
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(Float.intBitsToFloat(iA1));
                    return arg1;
                case 8:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(Double.longBitsToDouble(lA1));
                    return arg1;
            }
        }
    }

    /** _fromInt(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _fromInt(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getDeserializationFeatures();
                    i0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    i0 = i0 & iA2;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).enabledIn(iA2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    block = 7; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).enabledIn(iA2);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    block = 7; continue;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    block = 7; continue;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(iA1);
                    return arg1;
                case 9:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    if (arg2 != o0) { block = 11; continue; }
                case 10:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode(lA1);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).numberNode$2(arg1);
                    return arg1;
            }
        }
    }

    /** _handleDuplicateField(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;Ljava/lang/String;Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/JsonNode;Lcom/fasterxml/jackson/databind/JsonNode;)V */
    public static void _handleDuplicateField(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Duplicate field \'%s\' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o1, arg1, o0);
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.StreamReadCapability.DUPLICATE_PROPERTIES;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$3(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg6).isArray();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = arg6;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1).add(arg7);
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg5).replace(arg4, arg6);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).arrayNode();
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1).add(arg6);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1).add(arg7);
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg5).replace(arg4, arg1);
                case 6:
                    return;
            }
        }
    }

    /** deserializeAny(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deserializeAny(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 2;
                    if (i0 == i1) { block = 11; continue; }
                case 1:
                    switch (i0) {
                        case 5: block = 10; continue;
                        case 6: block = 9; continue;
                        case 7: block = 8; continue;
                        case 8: block = 7; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).nullNode();
                    return arg1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(iA1);
                    return arg1;
                case 6:
                    iA1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(iA1);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromFloat(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, arg3);
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).textNode(arg1);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObjectAtName(arg1, arg2, arg3);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).objectNode();
                    return arg1;
            }
        }
    }

    /** deserializeArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object deserializeArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).arrayNode();
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o1).id();
                    switch (i1) {
                        case 1: block = 11; continue;
                        case 2: block = 2; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 2; continue;
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 2; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).nullNode();
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 6:
                    i1 = 1;
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).textNode(o1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 9:
                    return o0;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) o0).add(o1);
                    block = 1; continue;
            }
        }
    }

    /** deserializeObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object deserializeObject(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).objectNode();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    o4 = o0;
                case 1:
                    if (o4 == null) { block = 22; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 1;
                    if (i0 == i1) { block = 18; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 17; continue; }
                case 6:
                    i2 = 6;
                    if (i0 == i2) { block = 16; continue; }
                case 7:
                    i2 = 7;
                    if (i0 == i2) { block = 15; continue; }
                case 8:
                    switch (i0) {
                        case 9: block = 14; continue;
                        case 10: block = 13; continue;
                        case 11: block = 12; continue;
                        case 12: block = 11; continue;
                    }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, arg3);
                case 10:
                    o7 = o0;
                    block = 19; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, arg3);
                    block = 10; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).nullNode();
                    block = 10; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i0);
                    block = 10; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i1);
                    block = 10; continue;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, arg3);
                    block = 10; continue;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).textNode(o0);
                    block = 10; continue;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, arg3);
                    block = 10; continue;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, arg3);
                    block = 10; continue;
                case 19:
                    o6 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o8).replace(o4, o7);
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o5 = o8;
                    ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) o0)._handleDuplicateField(o1, o2, o3, o4, o5, o6, o7);
                case 21:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 1; continue;
                case 22:
                    return o8;
            }
        }
    }

    /** deserializeObjectAtName(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object deserializeObjectAtName(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).objectNode();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    o4 = o0;
                case 1:
                    if (o4 == null) { block = 22; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 1;
                    if (i0 == i1) { block = 18; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 17; continue; }
                case 6:
                    i2 = 6;
                    if (i0 == i2) { block = 16; continue; }
                case 7:
                    i2 = 7;
                    if (i0 == i2) { block = 15; continue; }
                case 8:
                    switch (i0) {
                        case 9: block = 14; continue;
                        case 10: block = 13; continue;
                        case 11: block = 12; continue;
                        case 12: block = 11; continue;
                    }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, arg3);
                case 10:
                    o7 = o0;
                    block = 19; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, arg3);
                    block = 10; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).nullNode();
                    block = 10; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i0);
                    block = 10; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).booleanNode(i1);
                    block = 10; continue;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, arg3);
                    block = 10; continue;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg3).textNode(o0);
                    block = 10; continue;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, arg3);
                    block = 10; continue;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, arg3);
                    block = 10; continue;
                case 19:
                    o6 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o8).replace(o4, o7);
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o5 = o8;
                    ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) o0)._handleDuplicateField(o1, o2, o3, o4, o5, o6, o7);
                case 21:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 1; continue;
                case 22:
                    return o8;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
        return arg1;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Untyped;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._supportsUpdates;
        return arg1;
    }

    /** updateArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/ArrayNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object updateArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o1).id();
                    switch (i1) {
                        case 1: block = 11; continue;
                        case 2: block = 2; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 2; continue;
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 2; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, o0);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, o0);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).booleanNode(i1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 6:
                    i1 = 1;
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).booleanNode(i1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, o0);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).textNode(o1);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 9:
                    return arg3;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, o0);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, o0);
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg3).add(o1);
                    block = 1; continue;
            }
        }
    }

    /** updateObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/node/ObjectNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object updateObject(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).deserialize(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                case 5:
                    if (o0 == null) { block = 34; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o7 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg3).get(o0);
                    if (o7 == null) { block = 13; continue; }
                case 7:
                    i2 = (o7 instanceof api.com.fasterxml.jackson.databind.node.ObjectNode ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o1 = o7;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).updateObject(arg1, arg2, o1);
                    if (o1 == o7) { block = 33; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg3).set(o0, o1);
                    block = 33; continue;
                case 10:
                    i2 = (o7 instanceof api.com.fasterxml.jackson.databind.node.ArrayNode ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o1 = o7;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).updateArray(arg1, arg2, o1);
                    if (o1 == o7) { block = 33; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg3).set(o0, o1);
                    block = 33; continue;
                case 13:
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                case 15:
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getNodeFactory();
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o1).id();
                    i2 = 1;
                    if (i1 == i2) { block = 29; continue; }
                case 16:
                    i3 = 3;
                    if (i1 == i3) { block = 28; continue; }
                case 17:
                    i3 = 6;
                    if (i1 == i3) { block = 27; continue; }
                case 18:
                    i3 = 7;
                    if (i1 == i3) { block = 26; continue; }
                case 19:
                    switch (i1) {
                        case 9: block = 25; continue;
                        case 10: block = 24; continue;
                        case 11: block = 23; continue;
                        case 12: block = 22; continue;
                    }
                case 20:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeAny(arg1, arg2, o4);
                case 21:
                    o9 = o1;
                    block = 30; continue;
                case 22:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromEmbedded(arg1, arg2, o4);
                    block = 21; continue;
                case 23:
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o4).nullNode();
                    block = 21; continue;
                case 24:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o4).booleanNode(i1);
                    block = 21; continue;
                case 25:
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o4).booleanNode(i2);
                    block = 21; continue;
                case 26:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self)._fromInt(arg1, arg2, o4);
                    block = 21; continue;
                case 27:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o4).textNode(o1);
                    block = 21; continue;
                case 28:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeArray(arg1, arg2, o4);
                    block = 21; continue;
                case 29:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) self).deserializeObject(arg1, arg2, o4);
                    block = 21; continue;
                case 30:
                    if (o7 == null) { block = 32; continue; }
                case 31:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o5 = o0;
                    o6 = arg3;
                    o8 = o9;
                    ((api.com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer) o1)._handleDuplicateField(o2, o3, o4, o5, o6, o7, o8);
                case 32:
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg3).set(o0, o9);
                case 33:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextFieldName();
                    block = 5; continue;
                case 34:
                    return arg3;
            }
        }
    }
}
