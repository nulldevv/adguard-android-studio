package e8;

/** Dispatcher.kt */
public final class m extends X7.D {
    public static final e8.m e;

    static {
        e8.m item = new e8.m();
        e = item;
    }

    public m() {
        super();
    }

    public void dispatch(r6.g item, Runnable runnable) {
        e8.c item2 = e8.c.n;
        e8.i item3 = e8.l.h;
        ((e8.f) item2).A0(runnable, item3, false);
    }

    public void dispatchYield(r6.g item, Runnable runnable) {
        e8.c item2 = e8.c.n;
        e8.i item3 = e8.l.h;
        ((e8.f) item2).A0(runnable, item3, true);
    }

    public X7.D limitedParallelism(int value) {
        c8.n.a(value);
        int value2 = e8.l.d;
        if (value < value2) {
            return super.limitedParallelism(value);
        }
        return this;
    }
}
