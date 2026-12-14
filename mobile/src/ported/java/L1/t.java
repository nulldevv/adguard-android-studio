package L1;

/** HttpsFilteringMode_N93_3707ec4543.kt */
public enum t {
    AllExceptDomainsFromList(0),
    OnlyDomainsFromList(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    t(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.t.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
