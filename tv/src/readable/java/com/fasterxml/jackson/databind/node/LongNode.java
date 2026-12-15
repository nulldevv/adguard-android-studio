package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.JsonParser$NumberType;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

public class LongNode extends NumericNode {
    protected final long _value;

    public LongNode(long number) {
        this._value = number;
    }

    public static LongNode valueOf(long number) {
        return new LongNode(number);
    }

    public boolean asBoolean(boolean flag) {
        flag = this._value != 0L;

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
        long number = this._value;
        boolean flag = number >= -2147483648L && number <= 2147483647L;

        return flag;
    }

    public boolean canConvertToLong() {
        return true;
    }

    public BigDecimal decimalValue() {
        return BigDecimal.valueOf(this._value);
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
        } else if (value instanceof LongNode) {
            if (((LongNode)value)._value != this._value) {
                flag = false;
            }

            return flag;
        } else {
            return false;
        }
    }

    public float floatValue() {
        return (float)this._value;
    }

    public int hashCode() {
        long number = this._value;
        int number2 = (int)number;
        return (int)(number >> 32) ^ number2;
    }

    public int intValue() {
        return (int)this._value;
    }

    public boolean isIntegralNumber() {
        return true;
    }

    public boolean isLong() {
        return true;
    }

    public long longValue() {
        return this._value;
    }

    public JsonParser$NumberType numberType() {
        return JsonParser$NumberType.LONG;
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
