package e8;

/** Dispatcher.kt */
public final class b extends X7.d0 implements java.util.concurrent.Executor {
    public static final e8.b i;
    public static final X7.D j;

    static {
        e8.b item = new e8.b();
        i = item;
        e8.m item2 = e8.m.e;
        int value = c8.G.a();
        int value2 = H6.l.c(64, value);
        int value3 = c8.G.g("kotlinx.coroutines.io.parallelism", value2, 0, 0, 12, (Object) null);
        X7.D item3 = item2.limitedParallelism(value3);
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

    public void dispatch(r6.g item, Runnable runnable) {
        X7.D item2 = e8.b.j;
        item2.dispatch(item, runnable);
    }

    public void dispatchYield(r6.g item, Runnable runnable) {
        X7.D item2 = e8.b.j;
        item2.dispatchYield(item, runnable);
    }

    public void execute(Runnable runnable) {
        r6.h item = r6.h.e;
        this.dispatch((r6.g) item, runnable);
    }

    public X7.D limitedParallelism(int value) {
        e8.m item = e8.m.e;
        return item.limitedParallelism(value);
    }

    public String toString() {
        return "Dispatchers.IO";
    }
}
