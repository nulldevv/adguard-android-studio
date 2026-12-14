package L1;

/** DatePeriod_N93_3707ec4543.kt */
public enum c {
    Today(1),
    LastWeek(2),
    LastMonth(3),
    AllTime(4);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    c(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.c.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
