package H3;

/** DnsServersManager.kt */
public final class d$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$f(Object object) {
        super(1, object, H3.d.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
    }

    public final H3.d$c b(H3.d$c item) {
        Object object = this.receiver;
        H3.d item2 = (H3.d) object;
        return H3.d.a(item2, item);
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.b(item);
        return item2;
    }
}
