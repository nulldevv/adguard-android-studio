package androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt */
final class FrameworkSQLiteOpenHelper$OpenHelper$CallbackException extends RuntimeException {
    private final androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName callbackName;
    private final Throwable cause;

    public FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName callbackName, Throwable cause) {
        super(cause);
        kotlin.jvm.internal.p.f((Object) callbackName, "callbackName");
        kotlin.jvm.internal.p.f((Object) cause, "cause");
        this.callbackName = callbackName;
        this.cause = cause;
    }

    public final androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName getCallbackName() {
        return this.callbackName;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
