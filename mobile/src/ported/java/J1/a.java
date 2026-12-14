package J1;

/** DnsServerType_N91_98309020.kt */
public enum a {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final J1.a$a Companion = new J1.a$a(null);
    private final String value;

    a(String value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return J1.a.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
