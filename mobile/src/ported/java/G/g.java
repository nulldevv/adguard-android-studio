package G;

/** FilterRequestType.kt */
public enum g {
    Regular,
    Blocked,
    Failed,
    Modified,
    Whitelisted,
    Bypassed,
    MetaModified;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final G.g$a Companion = new G.g$a(null);

    public static m7.a getEntries() {
        return G.g.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
