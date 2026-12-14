package X7;

/** Supervisor.kt */
public final class F0 {
    private F0() {}

    public static final X7.u a(X7.n0 item) {
        X7.E0 item2 = new X7.E0(item);
        return item2;
    }

    public static X7.u b(X7.n0 item, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return X7.F0.a(item);
        }
        return X7.F0.a((X7.n0) null);
    }
}
