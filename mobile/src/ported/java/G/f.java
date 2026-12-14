package G;

/** FilterRequestOrigin.kt */
public enum f {
    FirstParty,
    ThirdParty;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final G.f$a Companion = new G.f$a(null);

    public static m7.a getEntries() {
        return G.f.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
