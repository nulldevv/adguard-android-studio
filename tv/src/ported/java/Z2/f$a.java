package Z2;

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

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String stateName;

    f$a(String stateName) {
        this.stateName = stateName;
    }

    public static u6.a getEntries() {
        return Z2.f$a.$ENTRIES;
    }

    public final String getStateName() {
        return this.stateName;
    }

    public String toString() {
        return this.stateName;
    }
}
