package z8;

/** locks.kt */
public final class k$a {
    public static final z8.k$a a;

    static {
        z8.k$a item = new z8.k$a();
        a = item;
    }

    public k$a() {}

    public final z8.d a(Runnable runnable, kotlin.jvm.functions.Function1 function1) {
        if (runnable == null) {
            return new z8.d((java.util.concurrent.locks.Lock) null, 1, (kotlin.jvm.internal.h) null);
        }
        if (function1 == null) {
            return new z8.d((java.util.concurrent.locks.Lock) null, 1, (kotlin.jvm.internal.h) null);
        }
        z8.c item = new z8.c(runnable, function1);
        return item;
    }
}
