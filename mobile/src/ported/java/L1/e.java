package L1;

/** DnsFallbackUpstreamsType_N93_3707ec4543.kt */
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
        return L1.e.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
