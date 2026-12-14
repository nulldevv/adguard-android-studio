package H1;

/** BlockingMode_N86_9e3e0e87.kt */
public enum b {
    REFUSED(4),
    NXDOMAIN(1),
    ADDRESS(2),
    UNSPECIFIED_ADDRESS(5);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    b(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.b.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
