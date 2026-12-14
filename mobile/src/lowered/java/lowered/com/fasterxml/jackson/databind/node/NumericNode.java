package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.NumericNode */
public abstract class NumericNode {
    public static final long serialVersionUID = 1L;

    /** asText()Ljava/lang/String; */
    public abstract String asText();

    /** bigIntegerValue()Ljava/math/BigInteger; */
    public abstract Object bigIntegerValue();

    /** canConvertToInt()Z */
    public abstract boolean canConvertToInt();

    /** canConvertToLong()Z */
    public abstract boolean canConvertToLong();

    /** decimalValue()Ljava/math/BigDecimal; */
    public abstract Object decimalValue();

    /** doubleValue()D */
    public abstract double doubleValue();

    /** intValue()I */
    public abstract int intValue();

    /** longValue()J */
    public abstract long longValue();

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public abstract Object numberType();

    /** numberValue()Ljava/lang/Number; */
    public abstract Object numberValue();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        return;
    }

    /** asDouble()D */
    public static double asDouble(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.node.NumericNode) self).doubleValue());
        return Double.longBitsToDouble(l0);
    }

    /** asDouble(D)D */
    public static double asDouble$2(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.node.NumericNode) self).doubleValue());
        return Double.longBitsToDouble(bits1);
    }

    /** asInt()I */
    public static int asInt(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.node.NumericNode) self).intValue();
        return i0;
    }

    /** asInt(I)I */
    public static int asInt$2(Object self, int arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.NumericNode) self).intValue();
        return arg1;
    }

    /** asLong()J */
    public static long asLong(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.databind.node.NumericNode) self).longValue();
        return l0;
    }

    /** asLong(J)J */
    public static long asLong$2(Object self, long arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.NumericNode) self).longValue();
        return arg1;
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.NUMBER;
        return o0;
    }

    /** isNaN()Z */
    public static int isNaN(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
