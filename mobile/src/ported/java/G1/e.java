package G1;

/** DnsFallbackUpstreamsType_N85_7efee084.kt */
public enum e {
    Automatic(0),
    None(1),
    CustomDns(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    e(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.e.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
