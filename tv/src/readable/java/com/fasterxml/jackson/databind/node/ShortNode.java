package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.JsonParser$NumberType;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.math.BigDecimal;
import java.math.BigInteger;

public class ShortNode extends NumericNode {
    protected final short _value;

    public ShortNode(short number) {
        this._value = number;
    }

    public static ShortNode valueOf(short number) {
        return new ShortNode(number);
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
        } else if (value instanceof ShortNode) {
            if (((ShortNode)value)._value != this._value) {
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

    public boolean isIntegralNumber() {
        return true;
    }

    public boolean isShort() {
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
        return this._value;
    }
}
