package L2;

/** DnsServerType.kt */
public enum c implements a3.b {
    Regular("dns"),
    Encrypted("dnscrypt"),
    DoH("doh"),
    DoT("dot"),
    DoQ("doq"),
    Multitypes("multi");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final L2.c$a Companion = new L2.c$a(null);
    private final String value;

    c(String value) {
        this.value = value;
    }

    public static final String access$getValue$p(L2.c item) {
        return item.value;
    }

    public static u6.a getEntries() {
        return L2.c.$ENTRIES;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.value;
        view.h(text);
    }
}
