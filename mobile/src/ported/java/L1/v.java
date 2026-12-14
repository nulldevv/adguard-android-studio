package L1;

/** LogLevel_N93_3707ec4543.kt */
public enum v {
    Default(0),
    Debug(1);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    v(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.v.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
