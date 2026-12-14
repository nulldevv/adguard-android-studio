package com.fasterxml.jackson.databind.node;

/** FloatNode.java */
public class FloatNode extends com.fasterxml.jackson.databind.node.NumericNode {
    protected final float _value;

    public FloatNode(float value) {
        super();
        this._value = value;
    }

    public static com.fasterxml.jackson.databind.node.FloatNode valueOf(float value) {
        return new com.fasterxml.jackson.databind.node.FloatNode(value);
    }

    public String asText() {
        float value = this._value;
        return com.fasterxml.jackson.core.io.NumberOutput.toString(value);
    }

    public com.fasterxml.jackson.core.JsonToken asToken() {
        return com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
    }

    public java.math.BigInteger bigIntegerValue() {
        java.math.BigDecimal bigDecimal = this.decimalValue();
        return bigDecimal.toBigInteger();
    }

    public boolean canConvertToExactIntegral() {
        float value = this._value;
        boolean flag = Float.isNaN(value);
        if (flag) {
            return false;
        }
        float value2 = this._value;
        boolean flag2 = Float.isInfinite(value2);
        if (flag2) {
            return false;
        }
        float value3 = this._value;
        int value4 = Math.round(value3);
        float value5 = (float) value4;
        int value6 = (value3 == value5 ? 0 : value3 > value5 ? 1 : -1);
        if (value6 != 0) {
            return false;
        }
        return true;
    }

    public boolean canConvertToInt() {
        float value = this._value;
        int value2 = (value == -2147483648.0f ? 0 : value > -2147483648.0f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = (value == 2147483648.0f ? 0 : value < 2147483648.0f ? -1 : 1);
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public boolean canConvertToLong() {
        float value = this._value;
        int value2 = (value == -9.223372036854776e+18f ? 0 : value > -9.223372036854776e+18f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = (value == 9.223372036854776e+18f ? 0 : value < 9.223372036854776e+18f ? -1 : 1);
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public java.math.BigDecimal decimalValue() {
        float value = this._value;
        double value2 = (double) value;
        return java.math.BigDecimal.valueOf(value2);
    }

    public double doubleValue() {
        float value = this._value;
        return (double) value;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                boolean flag = object instanceof com.fasterxml.jackson.databind.node.FloatNode;
                if (!flag) {
                    return false;
                }
                com.fasterxml.jackson.databind.node.FloatNode floatNode = (com.fasterxml.jackson.databind.node.FloatNode) object;
                float value = floatNode._value;
                float value2 = this._value;
                int value3 = Float.compare(value2, value);
                if (value3 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public float floatValue() {
        return this._value;
    }

    public int hashCode() {
        float value = this._value;
        return Float.floatToIntBits(value);
    }

    public int intValue() {
        float value = this._value;
        return (int) value;
    }

    public boolean isFloat() {
        return true;
    }

    public boolean isFloatingPointNumber() {
        return true;
    }

    public boolean isNaN() {
        float value = this._value;
        boolean flag = Float.isNaN(value);
        if (flag) {
            return true;
        }
        float value2 = this._value;
        boolean flag2 = Float.isInfinite(value2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public long longValue() {
        float value = this._value;
        return (long) value;
    }

    public com.fasterxml.jackson.core.JsonParser$NumberType numberType() {
        return com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
    }

    public Number numberValue() {
        float value = this._value;
        Float item = Float.valueOf(value);
        return item;
    }

    public final void serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        float value = this._value;
        jsonGenerator.writeNumber(value);
    }

    public short shortValue() {
        float value = this._value;
        int value2 = (int) value;
        return (short) value2;
    }
}
