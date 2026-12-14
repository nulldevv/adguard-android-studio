package L1;

/** NetworkTypeForUI_N93_3707ec4543.kt */
public enum w {
    Any(1),
    Cellular(2),
    WiFi(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    w(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.w.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
