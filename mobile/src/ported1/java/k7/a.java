package k7;

/** Intrinsics.kt */
public enum a {
    COROUTINE_SUSPENDED,
    UNDECIDED,
    RESUMED;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return k7.a.$ENTRIES;
    }
}
