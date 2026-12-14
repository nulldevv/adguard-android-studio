package L1;

/** DnsServerType_N93_3707ec4543.kt */
public enum i {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final L1.i$a Companion = new L1.i$a(null);
    private final String value;

    i(String value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return L1.i.$ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
