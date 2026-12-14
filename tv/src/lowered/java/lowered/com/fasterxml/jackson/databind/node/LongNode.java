package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.LongNode */
public final class LongNode {
    public long _value;

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NumericNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value = arg1;
        return;
    }

    /** valueOf(J)Lcom/fasterxml/jackson/databind/node/LongNode; */
    public static Object valueOf(long arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.LongNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.LongNode) o0).$init(arg1);
        return o0;
    }

    /** asBoolean(Z)Z */
    public static int asBoolean(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
                    l2 = 0L;
                    arg1 = Long.compare(l0, l2);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.$toString(l0);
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
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        o0 = api.java.math.BigInteger.valueOf(l0);
        return o0;
    }

    /** canConvertToInt()Z */
    public static int canConvertToInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
                    l2 = -2147483648L;
                    i2 = Long.compare(l0, l2);
                    if (i2 < 0) { block = 3; continue; }
                case 1:
                    l2 = 2147483647L;
                    i0 = Long.compare(l0, l2);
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
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** decimalValue()Ljava/math/BigDecimal; */
    public static Object decimalValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        return o0;
    }

    /** doubleValue()D */
    public static double doubleValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        l0 = Double.doubleToRawLongBits((double) l0);
        return Double.longBitsToDouble(l0);
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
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
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.LongNode ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.LongNode.class);
                    l2 = ((api.com.fasterxml.jackson.databind.node.LongNode) arg1)._value;
                    l4 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
                    iA1 = Long.compare(l2, l4);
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
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        i0 = Float.floatToRawIntBits((float) l0);
        return Float.intBitsToFloat(i0);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        i2 = (int) l0;
        i3 = 32;
        l0 = l0 >> i3;
        i0 = (int) l0;
        i0 = i0 ^ i2;
        return i0;
    }

    /** intValue()I */
    public static int intValue(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        i0 = (int) l0;
        return i0;
    }

    /** isIntegralNumber()Z */
    public static int isIntegralNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isLong()Z */
    public static int isLong(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** longValue()J */
    public static long longValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        return l0;
    }

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object numberType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        return o0;
    }

    /** numberValue()Ljava/lang/Number; */
    public static Object numberValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        o0 = api.java.lang.Long.valueOf(l0);
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(l0);
        return;
    }

    /** shortValue()S */
    public static int shortValue(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.LongNode) self)._value;
        i0 = (int) l0;
        i0 = (short) i0;
        return i0;
    }
}
