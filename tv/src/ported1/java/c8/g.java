package c8;

/** CoroutineExceptionHandlerImpl.kt */
public final class g {
    public static final java.util.Collection a;

    private g() {}

    static {
        Class type = X7.E.class;
        ClassLoader classLoader = type.getClassLoader();
        java.util.ServiceLoader serviceLoader = java.util.ServiceLoader.load(type, classLoader);
        java.util.Iterator iterator = serviceLoader.iterator();
        U7.h item = U7.k.c(iterator);
        java.util.List list = U7.k.E(item);
        a = list;
    }

    public static final java.util.Collection a() {
        return c8.g.a;
    }

    public static final void b(Throwable throwable) {
        Thread thread = Thread.currentThread();
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
        uncaughtExceptionHandler.uncaughtException(thread, throwable);
    }
}
