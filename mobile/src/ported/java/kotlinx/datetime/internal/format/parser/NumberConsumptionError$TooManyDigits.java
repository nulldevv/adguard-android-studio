package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public final class NumberConsumptionError$TooManyDigits implements kotlinx.datetime.internal.format.parser.NumberConsumptionError {
    private final int maxDigits;

    public NumberConsumptionError$TooManyDigits(int value) {
        this.maxDigits = value;
    }

    public String errorMessage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected at most ");
        int value = this.maxDigits;
        stringBuilder.append(value);
        stringBuilder.append(" digits");
        return stringBuilder.toString();
    }

    public final int getMaxDigits() {
        return this.maxDigits;
    }
}
