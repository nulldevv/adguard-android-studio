package G1;

/** LogLevel_N85_7efee084.kt */
public enum m {
    Default(0),
    Debug(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    m(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return G1.m.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
