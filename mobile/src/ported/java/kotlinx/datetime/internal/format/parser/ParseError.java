package kotlinx.datetime.internal.format.parser;

/** ParseResult.kt */
public final class ParseError {
    private final t7.a message;
    private final int position;

    public ParseError(int value, t7.a message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        this.position = value;
        this.message = message;
    }

    public final t7.a getMessage() {
        return this.message;
    }

    public final int getPosition() {
        return this.position;
    }
}
