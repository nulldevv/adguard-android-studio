package E;

/** FilterRequestOrigin.kt */
public enum f {
    FirstParty,
    ThirdParty;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final E.f$a Companion = new E.f$a(null);

    public static u6.a getEntries() {
        return E.f.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
