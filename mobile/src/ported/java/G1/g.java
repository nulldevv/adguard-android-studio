package G1;

/** DnsServerType_N85_7efee084.kt */
public enum g {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final G1.g$a Companion = new G1.g$a(null);
    private final String value;

    g(String value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return G1.g.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
