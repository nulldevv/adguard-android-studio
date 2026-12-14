package H1;

/** UpdateChannel_N86_4509e61d.kt */
public enum z {
    Release(0),
    Beta(1),
    Nightly(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    z(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.z.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
