package L1;

/** AutoUpdatePeriod_N93_3707ec4543.kt */
public enum a {
    Hour(0),
    ThreeHours(1),
    SixHours(2),
    TwelveHours(3),
    Day(4),
    TwoDays(5);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    a(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.a.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
