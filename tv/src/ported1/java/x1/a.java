package x1;

/** DnsServerType_N90_53d8b62d.kt */
public enum a {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final x1.a$a Companion = new x1.a$a(null);
    private final String value;

    a(String value) {
        this.value = value;
    }

    public static u6.a getEntries() {
        return x1.a.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
