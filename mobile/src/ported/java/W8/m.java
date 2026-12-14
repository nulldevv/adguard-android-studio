package W8;

/** Dispatcher.kt */
public final class m extends P8.D {
    public static final W8.m e;

    static {
        W8.m item = new W8.m();
        e = item;
    }

    public m() {
        super();
    }

    public void dispatch(j7.g item, Runnable runnable) {
        W8.c item2 = W8.c.n;
        W8.i item3 = W8.l.h;
        ((W8.f) item2).E0(runnable, item3, false);
    }

    public void dispatchYield(j7.g item, Runnable runnable) {
        W8.c item2 = W8.c.n;
        W8.i item3 = W8.l.h;
        ((W8.f) item2).E0(runnable, item3, true);
    }

    public P8.D limitedParallelism(int value) {
        U8.n.a(value);
        int value2 = W8.l.d;
        if (value < value2) {
            return super.limitedParallelism(value);
        }
        return this;
    }
}
