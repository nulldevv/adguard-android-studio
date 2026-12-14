package kotlinx.datetime.internal.format.parser;

/** NumberConsumer.kt */
public final class NumberConsumptionError$Conflicting implements kotlinx.datetime.internal.format.parser.NumberConsumptionError {
    private final Object conflicting;

    public NumberConsumptionError$Conflicting(Object conflicting) {
        kotlin.jvm.internal.p.g(conflicting, "conflicting");
        this.conflicting = conflicting;
    }

    public String errorMessage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("attempted to overwrite the existing value \'");
        Object object = this.conflicting;
        stringBuilder.append(object);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }

    public final Object getConflicting() {
        return this.conflicting;
    }
}
