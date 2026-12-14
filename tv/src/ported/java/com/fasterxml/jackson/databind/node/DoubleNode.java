package com.fasterxml.jackson.databind.node;

/** DoubleNode.java */
public class DoubleNode extends com.fasterxml.jackson.databind.node.NumericNode {
    protected final double _value;

    public DoubleNode(double value) {
        super();
        this._value = value;
    }

    public static com.fasterxml.jackson.databind.node.DoubleNode valueOf(double value) {
        return new com.fasterxml.jackson.databind.node.DoubleNode(value);
    }

    public String asText() {
        double value = this._value;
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
        double value = this._value;
        boolean flag = Double.isNaN(value);
        if (flag) {
            return false;
        }
        double value2 = this._value;
        boolean flag2 = Double.isInfinite(value2);
        if (flag2) {
            return false;
        }
        double value3 = this._value;
        double value4 = Math.rint(value3);
        int value5 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
        if (value5 != 0) {
            return false;
        }
        return true;
    }

    public boolean canConvertToInt() {
        double value = this._value;
        int value2 = (value == -2147483648.0d ? 0 : value > -2147483648.0d ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = (value == 2147483647.0d ? 0 : value < 2147483647.0d ? -1 : 1);
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public boolean canConvertToLong() {
        double value = this._value;
        int value2 = (value == -9.223372036854776e+18d ? 0 : value > -9.223372036854776e+18d ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = (value == 9.223372036854776e+18d ? 0 : value < 9.223372036854776e+18d ? -1 : 1);
        if (value3 > 0) {
            return false;
        }
        return true;
    }

    public java.math.BigDecimal decimalValue() {
        double value = this._value;
        return java.math.BigDecimal.valueOf(value);
    }

    public double doubleValue() {
        return this._value;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                boolean flag = object instanceof com.fasterxml.jackson.databind.node.DoubleNode;
                if (!flag) {
                    return false;
                }
                com.fasterxml.jackson.databind.node.DoubleNode doubleNode = (com.fasterxml.jackson.databind.node.DoubleNode) object;
                double value = doubleNode._value;
                double value2 = this._value;
                int value3 = Double.compare(value2, value);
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
        double value = this._value;
        return (float) value;
    }

    public int hashCode() {
        double value = this._value;
        long value2 = Double.doubleToLongBits(value);
        int value3 = (int) value2;
        long value4 = (value2 >> 32);
        int value5 = (int) value4;
        return (value5 ^ value3);
    }

    public int intValue() {
        double value = this._value;
        return (int) value;
    }

    public boolean isDouble() {
        return true;
    }

    public boolean isFloatingPointNumber() {
        return true;
    }

    public boolean isNaN() {
        double value = this._value;
        boolean flag = Double.isNaN(value);
        if (flag) {
            return true;
        }
        double value2 = this._value;
        boolean flag2 = Double.isInfinite(value2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public long longValue() {
        double value = this._value;
        return (long) value;
    }

    public com.fasterxml.jackson.core.JsonParser$NumberType numberType() {
        return com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
    }

    public Number numberValue() {
        double value = this._value;
        Double item = Double.valueOf(value);
        return item;
    }

    public final void serialize(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        double value = this._value;
        jsonGenerator.writeNumber(value);
    }

    public short shortValue() {
        double value = this._value;
        int value2 = (int) value;
        return (short) value2;
    }
}
