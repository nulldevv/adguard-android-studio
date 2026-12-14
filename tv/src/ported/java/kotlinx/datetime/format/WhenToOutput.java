package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public enum WhenToOutput {
    NEVER,
    IF_NONZERO,
    ALWAYS;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public static u6.a getEntries() {
        return kotlinx.datetime.format.WhenToOutput.$ENTRIES;
    }
}
