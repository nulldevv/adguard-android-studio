package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonParser$NumberType;
import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class NumericNode extends ValueNode {
    private static final long serialVersionUID = 1L;

    public final double asDouble() {
        return this.doubleValue();
    }

    public final double asDouble(double amount) {
        return this.doubleValue();
    }

    public final int asInt() {
        return this.intValue();
    }

    public final int asInt(int number) {
        return this.intValue();
    }

    public final long asLong() {
        return this.longValue();
    }

    public final long asLong(long number) {
        return this.longValue();
    }

    public abstract String asText();

    public abstract BigInteger bigIntegerValue();

    public abstract boolean canConvertToInt();

    public abstract boolean canConvertToLong();

    public abstract BigDecimal decimalValue();

    public abstract double doubleValue();

    public final JsonNodeType getNodeType() {
        return JsonNodeType.NUMBER;
    }

    public abstract int intValue();

    public boolean isNaN() {
        return false;
    }

    public abstract long longValue();

    public abstract JsonParser$NumberType numberType();

    public abstract Number numberValue();
}
