package U8;

/** CoroutineExceptionHandlerImpl.kt */
public final class g {
    public static final java.util.Collection a;

    private g() {}

    static {
        Class type = P8.E.class;
        ClassLoader classLoader = type.getClassLoader();
        java.util.ServiceLoader serviceLoader = java.util.ServiceLoader.load(type, classLoader);
        java.util.Iterator iterator = serviceLoader.iterator();
        M8.h item = M8.k.c(iterator);
        java.util.List list = M8.k.F(item);
        a = list;
    }

    public static final java.util.Collection a() {
        return U8.g.a;
    }

    public static final void b(Throwable throwable) {
        Thread thread = Thread.currentThread();
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
        uncaughtExceptionHandler.uncaughtException(thread, throwable);
    }
}
