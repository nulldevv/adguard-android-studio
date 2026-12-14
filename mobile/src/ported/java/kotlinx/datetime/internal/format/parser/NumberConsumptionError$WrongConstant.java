package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public final class NumberConsumptionError$WrongConstant implements kotlinx.datetime.internal.format.parser.NumberConsumptionError {
    private final String expected;

    public NumberConsumptionError$WrongConstant(String expected) {
        kotlin.jvm.internal.p.g((Object) expected, "expected");
        this.expected = expected;
    }

    public String errorMessage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected \'");
        String text = this.expected;
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }

    public final String getExpected() {
        return this.expected;
    }
}
