package W3;

/** Respawner.kt */
public enum f$a {
    Initial("Initial"),
    Spawning("Spawning"),
    Failed("Failed"),
    Active("Active"),
    Hibernating("Hibernating"),
    Hibernated("Hibernated"),
    Resuming("Resuming"),
    Terminating("Terminating"),
    Terminated("Terminated");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String stateName;

    f$a(String stateName) {
        this.stateName = stateName;
    }

    public static m7.a getEntries() {
        return W3.f$a.$ENTRIES;
    }

    public final String getStateName() {
        return this.stateName;
    }

    public String toString() {
        return this.stateName;
    }
}
