package H1;

/** LogLevel_N86_4509e61d.kt */
public enum n {
    Default(0),
    Debug(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    n(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.n.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
