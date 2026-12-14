package E;

/** FilterRequestType.kt */
public enum g {
    Regular,
    Blocked,
    Failed,
    Modified,
    Whitelisted,
    Bypassed,
    MetaModified;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final E.g$a Companion = new E.g$a(null);

    public static u6.a getEntries() {
        return E.g.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
