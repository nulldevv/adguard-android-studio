package a4;

/** StoryViewerCloseReason.kt */
public enum a {
    CloseButton,
    SwipeBeyondBoundary,
    VerticalDismiss,
    ContentExhausted,
    EmptyContent,
    HostRequest;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return a4.a.$ENTRIES;
    }
}
