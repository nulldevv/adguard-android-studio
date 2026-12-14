package H1;

/** DnsBootstrapUpstreamsType_N86_4509e61d.kt */
public enum d {
    Automatic(0),
    CustomDns(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    d(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.d.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
