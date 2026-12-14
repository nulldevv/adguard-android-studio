package kotlinx.datetime;

/** Clock.kt */
public final class Clock$System implements kotlinx.datetime.Clock {
    public static final kotlinx.datetime.Clock$System INSTANCE;

    static {
        kotlinx.datetime.Clock$System system = new kotlinx.datetime.Clock$System();
        INSTANCE = system;
    }

    private Clock$System() {}

    public kotlinx.datetime.Instant now() {
        kotlinx.datetime.Instant$Companion companion = kotlinx.datetime.Instant.Companion;
        return companion.now();
    }
}
