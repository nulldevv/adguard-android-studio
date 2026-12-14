package H1;

/** Theme_N86_4509e61d.kt */
public enum y {
    System(0),
    Light(1),
    Dark(2),
    SystemDynamic(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    y(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.y.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
