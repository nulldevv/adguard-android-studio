package kotlinx.datetime;

/** Exceptions.kt */
public final class IllegalTimeZoneException extends IllegalArgumentException {
    public IllegalTimeZoneException() {
        super();
    }

    public IllegalTimeZoneException(String message) {
        super(message);
        kotlin.jvm.internal.p.g((Object) message, "message");
    }

    public IllegalTimeZoneException(String message, Throwable cause) {
        super(message, cause);
        kotlin.jvm.internal.p.g((Object) message, "message");
        kotlin.jvm.internal.p.g((Object) cause, "cause");
    }

    public IllegalTimeZoneException(Throwable cause) {
        super(cause);
        kotlin.jvm.internal.p.g((Object) cause, "cause");
    }
}
