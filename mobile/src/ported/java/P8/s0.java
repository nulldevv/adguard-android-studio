package P8;

/** Job.kt */
public final class s0 {
    private s0() {}

    public static final P8.u a(P8.n0 item) {
        P8.q0 item2 = new P8.q0(item);
        return item2;
    }

    public static P8.u b(P8.n0 item, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return P8.r0.a(item);
        }
        return P8.r0.a((P8.n0) null);
    }

    public static final void c(j7.g item, java.util.concurrent.CancellationException cancellationException) {
        P8.n0$b item2 = P8.n0.d;
        j7.g$b item3 = item.get((j7.g$c) item2);
        P8.n0 item4 = (P8.n0) item3;
        if (item4 == null) {
            return;
        }
        item4.i(cancellationException);
    }

    public static void d(j7.g item, java.util.concurrent.CancellationException cancellationException, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            P8.r0.c(item, cancellationException);
            return;
        }
        P8.r0.c(item, (java.util.concurrent.CancellationException) null);
    }

    public static final void e(P8.n0 item) {
        boolean flag = item.f();
        if (!flag) {
            java.util.concurrent.CancellationException cancellationException = item.D();
            throw cancellationException;
        }
    }

    public static final void f(j7.g item) {
        P8.n0$b item2 = P8.n0.d;
        j7.g$b item3 = item.get((j7.g$c) item2);
        P8.n0 item4 = (P8.n0) item3;
        if (item4 == null) {
            return;
        }
        P8.r0.e(item4);
    }
}
