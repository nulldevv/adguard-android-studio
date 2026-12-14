package N4;

/** SwipeHandlers.kt */
public enum Z {
    Both(12),
    Left(4),
    Right(8);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int value;

    Z(int value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return N4.Z.$ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
