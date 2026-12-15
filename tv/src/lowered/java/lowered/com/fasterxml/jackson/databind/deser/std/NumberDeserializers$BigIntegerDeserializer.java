package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer) */
public final class NumberDeserializers$BigIntegerDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$BigIntegerDeserializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.math.BigInteger.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/math/BigInteger; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedNumberIntToken();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 14; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 6;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFloatToIntCoercion(arg1, arg2, o0);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 9:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg1 = ((api.java.math.BigDecimal) arg1).toBigInteger();
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 15; continue;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 17:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$BigIntegerDeserializer) self).getEmptyValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 19:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
                case 21:
                    try {
                        o0 = api.java.math.BigInteger.$allocate();
                        ((api.java.math.BigInteger) o0).$init(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    return o0;
                case 23:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid representation";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.math.BigInteger.class);
                    return arg1;
            }
        }
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = api.java.math.BigInteger.ZERO;
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        return o0;
    }
}
