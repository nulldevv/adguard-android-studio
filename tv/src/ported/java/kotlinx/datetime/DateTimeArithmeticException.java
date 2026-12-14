package kotlinx.datetime;

/** Exceptions.kt */
public final class DateTimeArithmeticException extends RuntimeException {
    public DateTimeArithmeticException() {
        super();
    }

    public DateTimeArithmeticException(String message) {
        super(message);
        kotlin.jvm.internal.p.f((Object) message, "message");
    }

    public DateTimeArithmeticException(String message, Throwable cause) {
        super(message, cause);
        kotlin.jvm.internal.p.f((Object) message, "message");
        kotlin.jvm.internal.p.f((Object) cause, "cause");
    }

    public DateTimeArithmeticException(Throwable cause) {
        super(cause);
        kotlin.jvm.internal.p.f((Object) cause, "cause");
    }
}
