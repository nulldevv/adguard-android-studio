package kotlinx.datetime;

/** Exceptions.kt */
public final class DateTimeFormatException extends IllegalArgumentException {
    public DateTimeFormatException() {
        super();
    }

    public DateTimeFormatException(String message) {
        super(message);
        kotlin.jvm.internal.p.g((Object) message, "message");
    }

    public DateTimeFormatException(String message, Throwable cause) {
        super(message, cause);
        kotlin.jvm.internal.p.g((Object) message, "message");
        kotlin.jvm.internal.p.g((Object) cause, "cause");
    }

    public DateTimeFormatException(Throwable cause) {
        super(cause);
        kotlin.jvm.internal.p.g((Object) cause, "cause");
    }
}
