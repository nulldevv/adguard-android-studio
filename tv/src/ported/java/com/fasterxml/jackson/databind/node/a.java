package com.fasterxml.jackson.databind.node;

/** R8$$SyntheticClass */
public final class a {
    private a() {}

    public static java.math.BigDecimal a(java.math.BigDecimal bigDecimal) {
        int value = bigDecimal.signum();
        if (value != 0) {
            return bigDecimal.stripTrailingZeros();
        }
        java.math.BigInteger bigInteger = java.math.BigInteger.ZERO;
        return new java.math.BigDecimal(bigInteger, 0);
    }
}
