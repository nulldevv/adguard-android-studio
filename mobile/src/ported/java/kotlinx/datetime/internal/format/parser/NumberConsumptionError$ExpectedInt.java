package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public final class NumberConsumptionError$ExpectedInt implements kotlinx.datetime.internal.format.parser.NumberConsumptionError {
    public static final kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt INSTANCE;

    static {
        kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt expectedInt = new kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt();
        INSTANCE = expectedInt;
    }

    private NumberConsumptionError$ExpectedInt() {}

    public String errorMessage() {
        return "expected an Int value";
    }
}
