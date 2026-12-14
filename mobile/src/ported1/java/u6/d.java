package u6;

/** PlayerConstants.kt */
public enum d {
    UNKNOWN,
    UNSTARTED,
    ENDED,
    PLAYING,
    PAUSED,
    BUFFERING,
    VIDEO_CUED;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return u6.d.$ENTRIES;
    }
}
