package b2;

/** TvDnsProtectionViewModel.kt */
public final class v$c$b implements b2.v$c {
    public final L2.b a;
    public final L2.a b;

    public v$c$b(L2.b server, L2.a dnsProvider) {
        kotlin.jvm.internal.p.f((Object) server, "server");
        kotlin.jvm.internal.p.f((Object) dnsProvider, "dnsProvider");
        this.a = server;
        this.b = dnsProvider;
    }

    public final L2.a a() {
        return this.b;
    }

    public final L2.b b() {
        return this.a;
    }
}
