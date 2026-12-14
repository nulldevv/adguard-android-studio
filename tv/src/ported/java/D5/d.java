package D5;

/** PlayerConstants.kt */
public enum d {
    UNKNOWN,
    UNSTARTED,
    ENDED,
    PLAYING,
    PAUSED,
    BUFFERING,
    VIDEO_CUED;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return D5.d.$ENTRIES;
    }
}
