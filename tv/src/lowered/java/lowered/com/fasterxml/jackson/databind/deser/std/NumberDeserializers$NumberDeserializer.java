package lowered.com.fasterxml.jackson.databind.deser.std;

/** NumberDeserializers.java (com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer) */
public final class NumberDeserializers$NumberDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NumberDeserializers$NumberDeserializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Number.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 15; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 14; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken(o0, arg1);
                    return arg1;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isNaN();
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 10:
                    i0 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer.F_MASK_INT_COERCIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).hasSomeOfFeatures(i0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._coerceIntegral(arg1, arg2);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    block = 16; continue;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    return arg1;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._checkFromStringCoercion(arg2, arg1);
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    return arg1;
                case 18:
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
                    if (o0 != o1) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getEmptyValue(arg2);
                    return arg1;
                case 20:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._hasTextualNull(arg1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).getNullValue(arg2);
                    return arg1;
                case 22:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isPosInf(arg1);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    lA1 = 9218868437227405312L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 24:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNegInf(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    lA1 = -4503599627370496L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 26:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isNaN(arg1);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    lA1 = 9221120237041090560L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 28:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._isIntNumber(arg1);
                        if (i0 != 0) { block = 32; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 29:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                        i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                        if (i0 == 0) { block = 31; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 30:
                    try {
                        o0 = api.java.math.BigDecimal.$allocate();
                        ((api.java.math.BigDecimal) o0).$init$2(arg1);
                        return o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 31:
                    try {
                        arg1 = api.java.lang.Double.valueOf(arg1);
                        return arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 32:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS;
                        i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                        if (i0 == 0) { block = 34; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 33:
                    try {
                        o0 = api.java.math.BigInteger.$allocate();
                        ((api.java.math.BigInteger) o0).$init(arg1);
                        return o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 34:
                    try {
                        l0 = api.java.lang.Long.parseLong(arg1);
                        o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS;
                        i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                        if (i2 != 0) { block = 38; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 35:
                    try {
                        l2 = 2147483647L;
                        i2 = Long.compare(l0, l2);
                        if (i2 > 0) { block = 38; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 36:
                    try {
                        l2 = -2147483648L;
                        i2 = Long.compare(l0, l2);
                        if (i2 < 0) { block = 38; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 37:
                    try {
                        i0 = (int) l0;
                        arg1 = api.java.lang.Integer.valueOf(i0);
                        return arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 38:
                    try {
                        arg1 = api.java.lang.Long.valueOf(l0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 39:
                    return arg1;
                case 40:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid number";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 6;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 7;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 8;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromScalar(arg1, arg2);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$NumberDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
        return o0;
    }
}
