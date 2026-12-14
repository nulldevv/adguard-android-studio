package I3;

/** DnsServerType.kt */
public enum c implements X3.b {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final I3.c$a Companion = new I3.c$a(null);
    private final String value;

    c(String value) {
        this.value = value;
    }

    public static final String access$getValue$p(I3.c item) {
        return item.value;
    }

    public static m7.a getEntries() {
        return I3.c.$ENTRIES;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.value;
        view.k(text);
    }
}
