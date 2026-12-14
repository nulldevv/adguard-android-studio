package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.lang.Thread.UncaughtExceptionHandler e;
    public final D5.c i;

    public b$e(java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler, D5.c item) {
        super(2);
        this.e = uncaughtExceptionHandler;
        this.i = item;
    }

    public final void a(Thread thread, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) thread, "thread");
        kotlin.jvm.internal.p.g((Object) throwable, "throwable");
        android.os.Looper looper = android.os.Looper.getMainLooper();
        Thread thread2 = looper.getThread();
        boolean flag = kotlin.jvm.internal.p.b((Object) thread2, (Object) thread);
        if (!flag) {
            boolean flag2 = throwable instanceof OutOfMemoryError;
            if (!flag2) {
                return;
            }
            D5.c item = this.i;
            item.a();
            return;
        }
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.e;
        if (uncaughtExceptionHandler == null) {
            boolean flag3 = throwable instanceof OutOfMemoryError;
            if (!flag3) {
                return;
            }
            D5.c item2 = this.i;
            item2.a();
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, throwable);
        boolean flag4 = throwable instanceof OutOfMemoryError;
        if (!flag4) {
            return;
        }
        D5.c item3 = this.i;
        item3.a();
    }

    public Object invoke(Object object, Object object2) {
        Thread thread = (Thread) object;
        Throwable throwable = (Throwable) object2;
        this.a(thread, throwable);
        e7.E item = e7.E.a;
        return item;
    }
}
