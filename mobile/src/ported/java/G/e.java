package G;

/** FilterEventType.kt */
public enum e {
    DNS,
    WebRequest,
    Connection,
    Firewall,
    HttpsTunnel,
    CookieModified,
    RemovedHtmlElement;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final G.e$a Companion = new G.e$a(null);

    public static m7.a getEntries() {
        return G.e.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
