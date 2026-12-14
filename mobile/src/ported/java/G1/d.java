package G1;

/** DnsBootstrapUpstreamsType_N85_7efee084.kt */
public enum d {
    Automatic(0),
    CustomDns(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    d(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.d.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
