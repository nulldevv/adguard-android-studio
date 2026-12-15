package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.JsonParser$NumberType;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

public class IntNode extends NumericNode {
    private static final IntNode[] CANONICALS = new IntNode[12];
    static final int MAX_CANONICAL = 10;
    static final int MIN_CANONICAL = -1;
    protected final int _value;

    static {
        for (int index = 0; index < 12; index++) {
            CANONICALS[index] = new IntNode(index - 1);
        }
    }

    public IntNode(int number) {
        this._value = number;
    }

    public static IntNode valueOf(int number) {
        return number <= 10 && number >= -1 ? CANONICALS[number + 1] : new IntNode(number);
    }

    public boolean asBoolean(boolean flag) {
        flag = this._value != 0;

        return flag;
    }

    public String asText() {
        return NumberOutput.toString(this._value);
    }

    public JsonToken asToken() {
        return JsonToken.VALUE_NUMBER_INT;
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(this._value);
    }

    public boolean canConvertToInt() {
        return true;
    }

    public boolean canConvertToLong() {
        return true;
    }

    public BigDecimal decimalValue() {
        return BigDecimal.valueOf((long)this._value);
    }

    public double doubleValue() {
        return this._value;
    }

    public boolean equals(Object value) {
        boolean flag = true;
        if (value == this) {
            return true;
        } else if (value == null) {
            return false;
        } else if (value instanceof IntNode) {
            if (((IntNode)value)._value != this._value) {
                flag = false;
            }

            return flag;
        } else {
            return false;
        }
    }

    public float floatValue() {
        return this._value;
    }

    public int hashCode() {
        return this._value;
    }

    public int intValue() {
        return this._value;
    }

    public boolean isInt() {
        return true;
    }

    public boolean isIntegralNumber() {
        return true;
    }

    public long longValue() {
        return this._value;
    }

    public JsonParser$NumberType numberType() {
        return JsonParser$NumberType.INT;
    }

    public Number numberValue() {
        return this._value;
    }

    public final void serialize(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.writeNumber(this._value);
    }

    public short shortValue() {
        return (short)this._value;
    }
}
