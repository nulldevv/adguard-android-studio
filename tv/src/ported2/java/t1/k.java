package t1;

/** DnsServersSettingsStorageImpl.kt */
public final class k implements K2.f {
    public final r3.b a;
    public final a3.c b;
    public final s1.e c;
    public final K2.b d;
    public Integer e;
    public java.util.List f;
    public java.util.Map g;

    public k(r3.b prefsAdapter, a3.c jsonSerializer, s1.e presetDnsProvidersSource, K2.b dnsServersDataResolver) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.f((Object) presetDnsProvidersSource, "presetDnsProvidersSource");
        kotlin.jvm.internal.p.f((Object) dnsServersDataResolver, "dnsServersDataResolver");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
        this.c = presetDnsProvidersSource;
        this.d = dnsServersDataResolver;
    }

    public static final K2.b a(t1.k item) {
        return item.d;
    }

    public static final a3.c b(t1.k item) {
        return item.b;
    }

    public java.util.List L() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomDnsServers;
        java.util.List list = this.f;
        t1.k$b item3 = new t1.k$b(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List p0() {
        s1.e item = this.c;
        return item.a();
    }

    public void q0(Integer integer) {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedDnsServerId;
        item.n((h3.c) item2, integer);
    }

    public java.util.Map r0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.PreferredServersByUser;
        java.util.Map map = this.g;
        t1.k$d item3 = new t1.k$d(this);
        Object object = item.o((h3.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Map) object;
    }

    public void s0(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.CustomDnsServers;
        t1.k$c item3 = new t1.k$c(this);
        item.s((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public Integer t0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedDnsServerId;
        Integer integer = this.e;
        return item.p((h3.c) item2, integer);
    }

    public java.util.Set u0() {
        u6.a item = t1.k$a.a;
        return n6.q.d1((Iterable) item);
    }
}
