package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.BigIntegerNode */
public final class BigIntegerNode {
    /** Ljava/math/BigInteger; */
    public static Object MAX_INTEGER;
    /** Ljava/math/BigInteger; */
    public static Object MAX_LONG;
    /** Ljava/math/BigInteger; */
    public static Object MIN_INTEGER;
    /** Ljava/math/BigInteger; */
    public static Object MIN_LONG;
    /** Ljava/math/BigInteger; */
    public Object _value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = -2147483648L;
        o0 = api.java.math.BigInteger.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.BigIntegerNode.MIN_INTEGER = o0;
        l0 = 2147483647L;
        o0 = api.java.math.BigInteger.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.BigIntegerNode.MAX_INTEGER = o0;
        l0 = -9223372036854775808L;
        o0 = api.java.math.BigInteger.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.BigIntegerNode.MIN_LONG = o0;
        l0 = 9223372036854775807L;
        o0 = api.java.math.BigInteger.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.BigIntegerNode.MAX_LONG = o0;
        return;
    }

    /** <init>(Ljava/math/BigInteger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NumericNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value = arg1;
        return;
    }

    /** valueOf(Ljava/math/BigInteger;)Lcom/fasterxml/jackson/databind/node/BigIntegerNode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.BigIntegerNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) o0).$init(arg1);
        return o0;
    }

    /** asBoolean(Z)Z */
    public static int asBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.math.BigInteger.ZERO;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        arg1 = ((api.java.math.BigInteger) oA1).$equals(o0);
        arg1 = arg1 ^ 1;
        return arg1;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        o0 = ((api.java.math.BigInteger) o0).$toString();
        return o0;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        return o0;
    }

    /** bigIntegerValue()Ljava/math/BigInteger; */
    public static Object bigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        return o0;
    }

    /** canConvertToInt()Z */
    public static int canConvertToInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.BigIntegerNode.MIN_INTEGER;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.BigIntegerNode.MAX_INTEGER;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** canConvertToLong()Z */
    public static int canConvertToLong(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.BigIntegerNode.MIN_LONG;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.BigIntegerNode.MAX_LONG;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** decimalValue()Ljava/math/BigDecimal; */
    public static Object decimalValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.math.BigDecimal.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        ((api.java.math.BigDecimal) o0).$init(o1);
        return o0;
    }

    /** doubleValue()D */
    public static double doubleValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        l0 = Double.doubleToRawLongBits(((api.java.math.BigInteger) o0).doubleValue());
        return Double.longBitsToDouble(l0);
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
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.BigIntegerNode ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.BigIntegerNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) arg1)._value;
                    o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
                    iA1 = ((api.java.math.BigInteger) arg1).$equals(o0);
                    return iA1;
            }
        }
    }

    /** floatValue()F */
    public static float floatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        i0 = Float.floatToRawIntBits(((api.java.math.BigInteger) o0).floatValue());
        return Float.intBitsToFloat(i0);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        i0 = ((api.java.math.BigInteger) o0).$hashCode();
        return i0;
    }

    /** intValue()I */
    public static int intValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        i0 = ((api.java.math.BigInteger) o0).intValue();
        return i0;
    }

    /** isBigInteger()Z */
    public static int isBigInteger(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isIntegralNumber()Z */
    public static int isIntegralNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** longValue()J */
    public static long longValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        l0 = ((api.java.math.BigInteger) o0).longValue();
        return l0;
    }

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object numberType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
        return o0;
    }

    /** numberValue()Ljava/lang/Number; */
    public static Object numberValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber$2(arg2);
        return;
    }

    /** shortValue()S */
    public static int shortValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.BigIntegerNode) self)._value;
        i0 = ((api.java.lang.Number) o0).shortValue();
        return i0;
    }
}
