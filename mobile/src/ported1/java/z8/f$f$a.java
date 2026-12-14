package z8;

/** LockBasedStorageManager.java */
public final class f$f$a implements z8.f$f {
    public f$f$a() {}

    public static void b(int value) {
        Object[] array = new Object[] {"throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public RuntimeException a(Throwable throwable) {
        if (throwable != null) {
            RuntimeException runtimeException = K8.d.b(throwable);
            throw runtimeException;
        }
        z8.f$f$a.b(0);
        RuntimeException runtimeException2 = K8.d.b(throwable);
        throw runtimeException2;
    }
}
