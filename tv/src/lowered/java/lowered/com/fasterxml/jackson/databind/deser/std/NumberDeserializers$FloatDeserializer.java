package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) */
public final class NumberDeserializers$FloatDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$FloatDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$FloatDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.$allocate();
        o1 = api.java.lang.Float.TYPE;
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.$allocate();
        o1 = api.java.lang.Float.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Float;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Float;
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** _parseFloat(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Float; */
    public static Object _parseFloat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 12; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatSpecialValue(arg1);
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 16:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 18:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
                case 20:
                    try {
                        i0 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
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
                    o2 = "not a valid `Float` value";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Float; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseFloatPrimitive(arg1, arg2));
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) self)._parseFloat(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$FloatDeserializer) self).deserialize(arg1, arg2);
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
