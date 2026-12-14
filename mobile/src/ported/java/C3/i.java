package C3;

/** LogLevel.kt */
public enum i {
    Error(0),
    Warn(1),
    Info(2),
    Debug(3),
    Trace(4);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int number;

    i(int number) {
        this.number = number;
    }

    public static m7.a getEntries() {
        return C3.i.$ENTRIES;
    }

    public final int getNumber() {
        return this.number;
    }
}
