package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public final class NumberConsumptionError$TooFewDigits implements kotlinx.datetime.internal.format.parser.NumberConsumptionError {
    private final int minDigits;

    public NumberConsumptionError$TooFewDigits(int value) {
        this.minDigits = value;
    }

    public String errorMessage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected at least ");
        int value = this.minDigits;
        stringBuilder.append(value);
        stringBuilder.append(" digits");
        return stringBuilder.toString();
    }

    public final int getMinDigits() {
        return this.minDigits;
    }
}
