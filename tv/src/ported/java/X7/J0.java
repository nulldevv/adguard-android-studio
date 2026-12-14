package X7;

/** Unconfined.kt */
public final class J0 extends X7.D {
    public static final X7.J0 e;

    static {
        X7.J0 item = new X7.J0();
        e = item;
    }

    public J0() {
        super();
    }

    public void dispatch(r6.g item, Runnable runnable) {
        X7.N0$a item2 = X7.N0.i;
        r6.g$b item3 = item.get((r6.g$c) item2);
        X7.N0 item4 = (X7.N0) item3;
        if (item4 == null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
            throw unsupportedOperationException;
        }
        item4.e = true;
    }

    public boolean isDispatchNeeded(r6.g item) {
        return false;
    }

    public X7.D limitedParallelism(int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
        throw unsupportedOperationException;
    }

    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
