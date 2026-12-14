package K2;

/** DnsServersManager.kt */
public final class d$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public d$e(Object object) {
        super(1, object, K2.d.class, "createDnsDataFromStorage", "createDnsDataFromStorage(Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;)Lcom/adguard/mobile/multikit/common/management/dns_servers/DnsServersManager$DnsData;", 0);
    }

    public Object invoke(Object object) {
        K2.d$c item = (K2.d$c) object;
        K2.d$c item2 = this.t(item);
        return item2;
    }

    public final K2.d$c t(K2.d$c item) {
        Object object = this.receiver;
        K2.d item2 = (K2.d) object;
        return K2.d.a(item2, item);
    }
}
