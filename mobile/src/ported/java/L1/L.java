package L1;

/** UpdateChannel_N93_3707ec4543.kt */
public enum L {
    Release(0),
    Beta(1),
    Nightly(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    L(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.L.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
