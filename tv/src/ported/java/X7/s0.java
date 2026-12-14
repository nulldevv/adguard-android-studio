package X7;

/** Job.kt */
public final class s0 {
    private s0() {}

    public static final X7.u a(X7.n0 item) {
        X7.q0 item2 = new X7.q0(item);
        return item2;
    }

    public static X7.u b(X7.n0 item, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return X7.r0.a(item);
        }
        return X7.r0.a((X7.n0) null);
    }

    public static final void c(r6.g item, java.util.concurrent.CancellationException cancellationException) {
        X7.n0$b item2 = X7.n0.d;
        r6.g$b item3 = item.get((r6.g$c) item2);
        X7.n0 item4 = (X7.n0) item3;
        if (item4 == null) {
            return;
        }
        item4.i(cancellationException);
    }

    public static void d(r6.g item, java.util.concurrent.CancellationException cancellationException, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            X7.r0.c(item, cancellationException);
            return;
        }
        X7.r0.c(item, (java.util.concurrent.CancellationException) null);
    }

    public static final void e(X7.n0 item) {
        boolean flag = item.f();
        if (!flag) {
            java.util.concurrent.CancellationException cancellationException = item.B();
            throw cancellationException;
        }
    }

    public static final void f(r6.g item) {
        X7.n0$b item2 = X7.n0.d;
        r6.g$b item3 = item.get((r6.g$c) item2);
        X7.n0 item4 = (X7.n0) item3;
        if (item4 == null) {
            return;
        }
        X7.r0.e(item4);
    }
}
