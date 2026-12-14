package G1;

/** RoutingMode_N85_7efee084.kt */
public enum x {
    LocalVpn(1),
    ManualProxy(2),
    AutoProxy(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    x(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.x.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
