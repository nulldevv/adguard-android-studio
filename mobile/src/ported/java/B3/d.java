package B3;

/** ViewLifecycleState.kt */
public enum d implements B3.c {
    Created,
    Resumed,
    Paused,
    Destroyed;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return B3.d.$ENTRIES;
    }
}
