package H7;

/** locks.kt */
public final class k$a {
    public static final H7.k$a a;

    static {
        H7.k$a item = new H7.k$a();
        a = item;
    }

    public k$a() {}

    public final H7.d a(Runnable runnable, kotlin.jvm.functions.Function1 function1) {
        if (runnable == null) {
            return new H7.d((java.util.concurrent.locks.Lock) null, 1, (kotlin.jvm.internal.h) null);
        }
        if (function1 == null) {
            return new H7.d((java.util.concurrent.locks.Lock) null, 1, (kotlin.jvm.internal.h) null);
        }
        H7.c item = new H7.c(runnable, function1);
        return item;
    }
}
