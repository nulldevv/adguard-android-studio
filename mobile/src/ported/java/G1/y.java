package G1;

/** Theme_N85_7efee084.kt */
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
        return G1.y.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
