package d5;

/** StoryViewerCloseReason.kt */
public enum b {
    CloseButton,
    SwipeBeyondBoundary,
    VerticalDismiss,
    ContentExhausted,
    EmptyContent,
    HostRequest;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return d5.b.$ENTRIES;
    }
}
