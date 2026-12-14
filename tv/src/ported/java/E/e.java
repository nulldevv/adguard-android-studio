package E;

/** FilterEventType.kt */
public enum e {
    DNS,
    WebRequest,
    Connection,
    Firewall,
    HttpsTunnel,
    CookieModified,
    RemovedHtmlElement;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final E.e$a Companion = new E.e$a(null);

    public static u6.a getEntries() {
        return E.e.$ENTRIES;
    }

    public final String toJsonString() {
        return this.name();
    }
}
