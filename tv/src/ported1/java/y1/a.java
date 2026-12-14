package y1;

/** DnsServerType_N91_98309020.kt */
public enum a {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final y1.a$a Companion = new y1.a$a(null);
    private final String value;

    a(String value) {
        this.value = value;
    }

    public static u6.a getEntries() {
        return y1.a.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
