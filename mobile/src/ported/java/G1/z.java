package G1;

/** UpdateChannel_N85_7efee084.kt */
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
        return G1.z.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
