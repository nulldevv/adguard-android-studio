package H1;

/** DnsFallbackUpstreamsType_N86_4509e61d.kt */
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
        return H1.e.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
