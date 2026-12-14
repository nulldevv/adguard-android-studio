package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.DecimalNode */
public final class DecimalNode {
    /** Ljava/math/BigDecimal; */
    public static Object MAX_INTEGER;
    /** Ljava/math/BigDecimal; */
    public static Object MAX_LONG;
    /** Ljava/math/BigDecimal; */
    public static Object MIN_INTEGER;
    /** Ljava/math/BigDecimal; */
    public static Object MIN_LONG;
    /** Lcom/fasterxml/jackson/databind/node/DecimalNode; */
    public static Object ZERO;
    /** Ljava/math/BigDecimal; */
    public Object _value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = api.com.fasterxml.jackson.databind.node.DecimalNode.$allocate();
        o1 = api.java.math.BigDecimal.ZERO;
        ((api.com.fasterxml.jackson.databind.node.DecimalNode) o0).$init(o1);
        api.com.fasterxml.jackson.databind.node.DecimalNode.ZERO = o0;
        l0 = -2147483648L;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.DecimalNode.MIN_INTEGER = o0;
        l0 = 2147483647L;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.DecimalNode.MAX_INTEGER = o0;
        l0 = -9223372036854775808L;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.DecimalNode.MIN_LONG = o0;
        l0 = 9223372036854775807L;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        api.com.fasterxml.jackson.databind.node.DecimalNode.MAX_LONG = o0;
        return;
    }

    /** <init>(Ljava/math/BigDecimal;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NumericNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value = arg1;
        return;
    }

    /** valueOf(Ljava/math/BigDecimal;)Lcom/fasterxml/jackson/databind/node/DecimalNode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.DecimalNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.DecimalNode) o0).$init(arg1);
        return o0;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        o0 = ((api.java.math.BigDecimal) o0).$toString();
        return o0;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        return o0;
    }

    /** bigIntegerValue()Ljava/math/BigInteger; */
    public static Object bigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        o0 = ((api.java.math.BigDecimal) o0).toBigInteger();
        return o0;
    }

    /** canConvertToExactIntegral()Z */
    public static int canConvertToExactIntegral(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    i0 = ((api.java.math.BigDecimal) o0).signum();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    i0 = ((api.java.math.BigDecimal) o0).scale();
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    o0 = api.com.fasterxml.jackson.databind.node.a.a(o0);
                    i0 = ((api.java.math.BigDecimal) o0).scale();
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** canConvertToInt()Z */
    public static int canConvertToInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.DecimalNode.MIN_INTEGER;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.DecimalNode.MAX_INTEGER;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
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
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.DecimalNode.MIN_LONG;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    o1 = api.com.fasterxml.jackson.databind.node.DecimalNode.MAX_LONG;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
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
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        return o0;
    }

    /** doubleValue()D */
    public static double doubleValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        l0 = Double.doubleToRawLongBits(((api.java.math.BigDecimal) o0).doubleValue());
        return Double.longBitsToDouble(l0);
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
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.DecimalNode ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.DecimalNode.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) arg1)._value;
                    o2 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
                    iA1 = ((api.java.math.BigDecimal) arg1).compareTo(o2);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i1;
                case 8:
                    return i0;
                case 9:
                    return i1;
            }
        }
    }

    /** floatValue()F */
    public static float floatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        i0 = Float.floatToRawIntBits(((api.java.math.BigDecimal) o0).floatValue());
        return Float.intBitsToFloat(i0);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.node.DecimalNode) self).doubleValue());
        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        i0 = ((api.java.lang.Double) o0).$hashCode();
        return i0;
    }

    /** intValue()I */
    public static int intValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        i0 = ((api.java.math.BigDecimal) o0).intValue();
        return i0;
    }

    /** isBigDecimal()Z */
    public static int isBigDecimal(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isFloatingPointNumber()Z */
    public static int isFloatingPointNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** longValue()J */
    public static long longValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        l0 = ((api.java.math.BigDecimal) o0).longValue();
        return l0;
    }

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object numberType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
        return o0;
    }

    /** numberValue()Ljava/lang/Number; */
    public static Object numberValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(arg2);
        return;
    }

    /** shortValue()S */
    public static int shortValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.DecimalNode) self)._value;
        i0 = ((api.java.lang.Number) o0).shortValue();
        return i0;
    }
}
