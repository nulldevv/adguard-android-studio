package A2;

/** DoubleExtensions.android.kt */
public final class j {
    private j() {}

    public static final double a(double value, int value2) {
        String text = String.valueOf(value);
        java.math.BigDecimal bigDecimal = new java.math.BigDecimal(text);
        java.math.RoundingMode roundingMode = java.math.RoundingMode.HALF_UP;
        java.math.BigDecimal bigDecimal2 = bigDecimal.setScale(value2, roundingMode);
        return bigDecimal2.doubleValue();
    }
}
