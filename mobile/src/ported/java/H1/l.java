package H1;

/** HttpsFilteringMode_N86_4509e61d.kt */
public enum l {
    AllExceptDomainsFromList(0),
    OnlyDomainsFromList(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    l(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.l.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
