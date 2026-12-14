package L2;

/** DnsModuleViewModel.kt */
public final class d$c$b implements L2.d$c {
    public final I3.b a;
    public final I3.a b;

    public d$c$b(I3.b server, I3.a dnsProvider) {
        kotlin.jvm.internal.p.g((Object) server, "server");
        kotlin.jvm.internal.p.g((Object) dnsProvider, "dnsProvider");
        this.a = server;
        this.b = dnsProvider;
    }

    public final I3.a a() {
        return this.b;
    }

    public final I3.b b() {
        return this.a;
    }
}
