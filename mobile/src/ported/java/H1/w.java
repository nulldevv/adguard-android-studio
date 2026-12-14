package H1;

/** RoutingMode_N86_4509e61d.kt */
public enum w {
    LocalVpn(1),
    ManualProxy(2),
    AutoProxy(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    w(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.w.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
