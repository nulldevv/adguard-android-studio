package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) */
public final class NumberDeserializers$DoubleDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$DoubleDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$DoubleDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l2 = 0L;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.$allocate();
        o1 = api.java.lang.Double.TYPE;
        l2 = 0L;
        o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.$allocate();
        o1 = api.java.lang.Double.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Double;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Float;
        l1 = 0L;
        o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** _parseDouble(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Double; */
    public static Object _parseDouble(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 7:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 12; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkDoubleSpecialValue(arg1);
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 16:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 18:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
                case 20:
                    try {
                        l0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._parseDouble(arg1));
                        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    return arg1;
                case 22:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid `Double` value";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Double; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDoublePrimitive(arg1, arg2));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) self)._parseDouble(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Double; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    iA3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(arg3);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 2:
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseDoublePrimitive(arg1, arg2));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) self)._parseDouble(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$DoubleDeserializer) self).deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getEmptyValue(arg1);
        return arg1;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$parent$getNullAccessPattern();
        return o0;
    }
}
