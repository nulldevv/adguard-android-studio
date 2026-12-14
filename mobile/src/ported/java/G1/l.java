package G1;

/** HttpsFilteringMode_N85_7efee084.kt */
public enum l {
    AllExceptDomainsFromList(0),
    OnlyDomainsFromList(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    l(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.l.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
