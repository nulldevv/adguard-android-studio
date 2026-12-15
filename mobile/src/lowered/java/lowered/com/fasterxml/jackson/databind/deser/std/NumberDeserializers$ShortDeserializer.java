package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) */
public final class NumberDeserializers$ShortDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$ShortDeserializer; */
    public static Object primitiveInstance;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$ShortDeserializer; */
    public static Object wrapperInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.$allocate();
        o1 = api.java.lang.Short.TYPE;
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Short.valueOf(i2);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.primitiveInstance = o0;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.$allocate();
        o1 = api.java.lang.Short.class;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer.wrapperInstance = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Short;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        i1 = 0;
        o1 = null;
        o1 = api.java.lang.Short.valueOf(i1);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, o1);
        return;
    }

    /** _parseShort(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Short; */
    public static Object _parseShort(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    i1 = 11;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 9:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getShortValue();
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getShortValue();
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 17; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 19:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 21:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkTextualNull(arg2, arg1);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 23:
                    i0 = 0;
                    o0 = null;
                case 24:
                    try {
                        i1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 25:
                    i2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._shortOverflow(i1);
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o2 = "overflow, value cannot be represented as 16-bit value";
                    o0 = new api.java.lang.Object[i0];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o1, arg1, o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
                case 27:
                    iA1 = (short) i1;
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 28:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o2 = "not a valid Short value";
                    o0 = new api.java.lang.Object[i0];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o1, arg1, o2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Short; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedNumberIntToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getShortValue();
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._parseShortPrimitive(arg1, arg2);
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$ShortDeserializer) self)._parseShort(arg1, arg2);
                    return arg1;
            }
        }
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
