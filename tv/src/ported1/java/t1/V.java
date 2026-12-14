package t1;

/** StorageFactoryImpl.kt */
public final class V implements t1.U {
    public final a3.c a;
    public final s1.e b;
    public final K2.b c;

    public V(a3.c jsonSerializer, s1.e presetDnsProvidersSource, K2.b dnsServersDataResolver) {
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.f((Object) presetDnsProvidersSource, "presetDnsProvidersSource");
        kotlin.jvm.internal.p.f((Object) dnsServersDataResolver, "dnsServersDataResolver");
        this.a = jsonSerializer;
        this.b = presetDnsProvidersSource;
        this.c = dnsServersDataResolver;
    }
}
