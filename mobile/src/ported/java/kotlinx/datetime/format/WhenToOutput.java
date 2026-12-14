package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public enum WhenToOutput {
    NEVER,
    IF_NONZERO,
    ALWAYS;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public static m7.a getEntries() {
        return kotlinx.datetime.format.WhenToOutput.$ENTRIES;
    }
}
