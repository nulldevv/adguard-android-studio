package P8;

/** Supervisor.kt */
public final class F0 {
    private F0() {}

    public static final P8.u a(P8.n0 item) {
        P8.E0 item2 = new P8.E0(item);
        return item2;
    }

    public static P8.u b(P8.n0 item, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return P8.F0.a(item);
        }
        return P8.F0.a((P8.n0) null);
    }
}
