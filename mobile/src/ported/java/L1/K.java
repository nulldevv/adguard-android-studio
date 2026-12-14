package L1;

/** Theme_N93_3707ec4543.kt */
public enum K {
    System(0),
    Light(1),
    Dark(2),
    SystemDynamic(3);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    K(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.K.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
