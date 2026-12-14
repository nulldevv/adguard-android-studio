package n6;

/** AbstractIterator.kt */
public enum a0 {
    Ready,
    NotReady,
    Done,
    Failed;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return n6.a0.$ENTRIES;
    }
}
