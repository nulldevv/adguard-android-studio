package L1;

/** FilterSecureDnsType_N93_3707ec4543.kt */
public enum o {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    o(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.o.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
