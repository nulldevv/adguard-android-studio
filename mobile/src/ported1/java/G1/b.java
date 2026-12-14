package G1;

/** BlockingMode_N85_7efee084.kt */
public enum b {
    REFUSED(4),
    NXDOMAIN(1),
    ADDRESS(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    b(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.b.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
