package L1;

/** FilterGroup_N93_3707ec4543.kt */
public enum k {
    Ads(1),
    Privacy(2),
    Social(3),
    Annoyances(4),
    Security(5),
    Language(7),
    Other(6),
    Custom(-1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L1.k$a Companion = new L1.k$a(null);
    private final int code;

    k(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.k.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String toJsonString() {
        return this.name();
    }
}
