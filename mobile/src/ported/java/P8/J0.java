package P8;

/** Unconfined.kt */
public final class J0 extends P8.D {
    public static final P8.J0 e;

    static {
        P8.J0 item = new P8.J0();
        e = item;
    }

    public J0() {
        super();
    }

    public void dispatch(j7.g item, Runnable runnable) {
        P8.N0$a item2 = P8.N0.i;
        j7.g$b item3 = item.get((j7.g$c) item2);
        P8.N0 item4 = (P8.N0) item3;
        if (item4 == null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
            throw unsupportedOperationException;
        }
        item4.e = true;
    }

    public boolean isDispatchNeeded(j7.g item) {
        return false;
    }

    public P8.D limitedParallelism(int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
        throw unsupportedOperationException;
    }

    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
