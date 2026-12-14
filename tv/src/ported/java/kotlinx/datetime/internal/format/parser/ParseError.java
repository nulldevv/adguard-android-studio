package kotlinx.datetime.internal.format.parser;

/** ParseResult.kt */
public final class ParseError {
    private final B6.a message;
    private final int position;

    public ParseError(int value, B6.a message) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        this.position = value;
        this.message = message;
    }

    public final B6.a getMessage() {
        return this.message;
    }

    public final int getPosition() {
        return this.position;
    }
}
