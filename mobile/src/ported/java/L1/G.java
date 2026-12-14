package L1;

/** RoutingMode_N93_3707ec4543.kt */
public enum G {
    LocalVpn(1),
    ManualProxy(2),
    AutoProxy(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    G(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.G.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
