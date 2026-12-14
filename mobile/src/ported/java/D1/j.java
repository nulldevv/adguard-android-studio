package D1;

/** PresetDnsProvidersSource.kt */
public final class j implements D1.e {
    public final H3.b a;
    public final X3.c b;

    public j(H3.b dnsServersDataResolver, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) dnsServersDataResolver, "dnsServersDataResolver");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = dnsServersDataResolver;
        this.b = jsonSerializer;
    }

    public java.util.List a() {
        x5.b item = x5.b.a;
        String text = item.d("/preset/dns_providers.json");
        if (text != null) {
            String text2 = item.d("/preset/dns_providers_i18n.json");
            if (text2 != null) {
                String text3 = item.d("/preset/dns_server_features.json");
                if (text3 != null) {
                    H3.a item2 = H3.a.a;
                    H3.b item3 = this.a;
                    X3.c item4 = this.b;
                    return item2.k(text, text2, text3, item3, item4);
                }
                H3.a item5 = H3.a.a;
                H3.b item6 = this.a;
                X3.c item7 = this.b;
                return item5.k(text, text2, "[]", item6, item7);
            }
            String text4 = item.d("/preset/dns_server_features.json");
            if (text4 != null) {
                H3.a item8 = H3.a.a;
                H3.b item9 = this.a;
                X3.c item10 = this.b;
                return item8.k(text, "{}", text4, item9, item10);
            }
            H3.a item11 = H3.a.a;
            H3.b item12 = this.a;
            X3.c item13 = this.b;
            return item11.k(text, "{}", "[]", item12, item13);
        }
        return f7.q.m();
    }
}
