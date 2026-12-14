package L1;

/** PauseDuration_N93_1cce3733dc.kt */
public enum z {
    Seconds_30(0),
    Minutes_2(1),
    Minutes_5(2);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    z(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.z.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
