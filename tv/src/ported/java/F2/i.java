package F2;

/** LogLevel.kt */
public enum i {
    Error(0),
    Warn(1),
    Info(2),
    Debug(3),
    Trace(4);

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final int number;

    i(int number) {
        this.number = number;
    }

    public static u6.a getEntries() {
        return F2.i.$ENTRIES;
    }

    public final int getNumber() {
        return this.number;
    }
}
