package s1;

/** PresetDnsProvidersSource.kt */
public final class j implements s1.e {
    public final K2.b a;
    public final a3.c b;

    public j(K2.b dnsServersDataResolver, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) dnsServersDataResolver, "dnsServersDataResolver");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = dnsServersDataResolver;
        this.b = jsonSerializer;
    }

    public java.util.List a() {
        t4.b item = t4.b.a;
        String text = item.d("/preset/dns_providers.json");
        if (text != null) {
            String text2 = item.d("/preset/dns_providers_i18n.json");
            if (text2 != null) {
                String text3 = item.d("/preset/dns_server_features.json");
                if (text3 != null) {
                    K2.a item2 = K2.a.a;
                    K2.b item3 = this.a;
                    a3.c item4 = this.b;
                    return item2.k(text, text2, text3, item3, item4);
                }
                K2.a item5 = K2.a.a;
                K2.b item6 = this.a;
                a3.c item7 = this.b;
                return item5.k(text, text2, "[]", item6, item7);
            }
            String text4 = item.d("/preset/dns_server_features.json");
            if (text4 != null) {
                K2.a item8 = K2.a.a;
                K2.b item9 = this.a;
                a3.c item10 = this.b;
                return item8.k(text, "{}", text4, item9, item10);
            }
            K2.a item11 = K2.a.a;
            K2.b item12 = this.a;
            a3.c item13 = this.b;
            return item11.k(text, "{}", "[]", item12, item13);
        }
        return n6.q.m();
    }
}
