package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.ShortNode */
public final class ShortNode {
    public short _value;

    /** <init>(S)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NumericNode) self).$init();
        ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value = arg1;
        return;
    }

    /** valueOf(S)Lcom/fasterxml/jackson/databind/node/ShortNode; */
    public static Object valueOf(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.ShortNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.ShortNode) o0).$init(arg1);
        return o0;
    }

    /** asBoolean(Z)Z */
    public static int asBoolean(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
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
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        o0 = api.com.fasterxml.jackson.core.io.NumberOutput.$toString(i0);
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
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        l0 = (long) i0;
        o0 = api.java.math.BigInteger.valueOf(l0);
        return o0;
    }

    /** canConvertToInt()Z */
    public static int canConvertToInt(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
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
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        l0 = (long) i0;
        o0 = api.java.math.BigDecimal.valueOf(l0);
        return o0;
    }

    /** doubleValue()D */
    public static double doubleValue(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        l0 = Double.doubleToRawLongBits((double) i0);
        return Double.longBitsToDouble(l0);
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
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
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.ShortNode ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ShortNode.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.node.ShortNode) arg1)._value;
                    i2 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
                    if (iA1 != i2) { block = 7; continue; }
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
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        i0 = Float.floatToRawIntBits((float) i0);
        return Float.intBitsToFloat(i0);
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        return i0;
    }

    /** intValue()I */
    public static int intValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        return i0;
    }

    /** isIntegralNumber()Z */
    public static int isIntegralNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isShort()Z */
    public static int isShort(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** longValue()J */
    public static long longValue(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        l0 = (long) i0;
        return l0;
    }

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object numberType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        return o0;
    }

    /** numberValue()Ljava/lang/Number; */
    public static Object numberValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        o0 = api.java.lang.Short.valueOf(i0);
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber$2(iA2);
        return;
    }

    /** shortValue()S */
    public static int shortValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.ShortNode) self)._value;
        return i0;
    }
}
