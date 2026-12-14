package W8;

/** Dispatcher.kt */
public final class b extends P8.d0 implements java.util.concurrent.Executor {
    public static final W8.b i;
    public static final P8.D j;

    static {
        W8.b item = new W8.b();
        i = item;
        W8.m item2 = W8.m.e;
        int value = U8.G.a();
        int value2 = z7.l.c(64, value);
        int value3 = U8.G.g("kotlinx.coroutines.io.parallelism", value2, 0, 0, 12, (Object) null);
        P8.D item3 = item2.limitedParallelism(value3);
        j = item3;
    }

    public b() {
        super();
    }

    public void close() {
        String text = "Cannot be invoked on Dispatchers.IO".toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public void dispatch(j7.g item, Runnable runnable) {
        P8.D item2 = W8.b.j;
        item2.dispatch(item, runnable);
    }

    public void dispatchYield(j7.g item, Runnable runnable) {
        P8.D item2 = W8.b.j;
        item2.dispatchYield(item, runnable);
    }

    public void execute(Runnable runnable) {
        j7.h item = j7.h.e;
        this.dispatch((j7.g) item, runnable);
    }

    public P8.D limitedParallelism(int value) {
        W8.m item = W8.m.e;
        return item.limitedParallelism(value);
    }

    public String toString() {
        return "Dispatchers.IO";
    }
}
