package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public final class TimeFieldContainer$DefaultImpls {
    private TimeFieldContainer$DefaultImpls() {}

    public static kotlinx.datetime.internal.DecimalFraction getFractionOfSecond(kotlinx.datetime.format.TimeFieldContainer timeFieldContainer) {
        Integer integer = timeFieldContainer.getNanosecond();
        if (integer == null) {
            return null;
        }
        int value = ((Number) integer).intValue();
        kotlinx.datetime.internal.DecimalFraction decimalFraction = new kotlinx.datetime.internal.DecimalFraction(value, 9);
        return decimalFraction;
    }

    public static void setFractionOfSecond(kotlinx.datetime.format.TimeFieldContainer timeFieldContainer, kotlinx.datetime.internal.DecimalFraction decimalFraction) {
        if (decimalFraction == null) {
            timeFieldContainer.setNanosecond((Integer) null);
            return;
        }
        int value = decimalFraction.fractionalPartWithNDigits(9);
        Integer integer = Integer.valueOf(value);
        timeFieldContainer.setNanosecond(integer);
    }
}
