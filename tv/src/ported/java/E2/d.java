package E2;

/** ViewLifecycleState.kt */
public enum d implements E2.c {
    Created,
    Resumed,
    Paused,
    Destroyed;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return E2.d.$ENTRIES;
    }
}
