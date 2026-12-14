package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public final class DateTimeFieldContainer$DefaultImpls {
    private DateTimeFieldContainer$DefaultImpls() {}

    public static kotlinx.datetime.internal.DecimalFraction getFractionOfSecond(kotlinx.datetime.format.DateTimeFieldContainer dateTimeFieldContainer) {
        return kotlinx.datetime.format.TimeFieldContainer$DefaultImpls.getFractionOfSecond((kotlinx.datetime.format.TimeFieldContainer) dateTimeFieldContainer);
    }

    public static void setFractionOfSecond(kotlinx.datetime.format.DateTimeFieldContainer dateTimeFieldContainer, kotlinx.datetime.internal.DecimalFraction decimalFraction) {
        kotlinx.datetime.format.TimeFieldContainer$DefaultImpls.setFractionOfSecond((kotlinx.datetime.format.TimeFieldContainer) dateTimeFieldContainer, decimalFraction);
    }
}
