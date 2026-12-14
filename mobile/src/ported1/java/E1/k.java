package E1;

/** DnsServersSettingsStorageImpl.kt */
public final class k implements H3.f {
    public final o4.b a;
    public final X3.c b;
    public final D1.e c;
    public final H3.b d;
    public Integer e;
    public java.util.List f;
    public java.util.Map g;

    public k(o4.b prefsAdapter, X3.c jsonSerializer, D1.e presetDnsProvidersSource, H3.b dnsServersDataResolver) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        kotlin.jvm.internal.p.g((Object) presetDnsProvidersSource, "presetDnsProvidersSource");
        kotlin.jvm.internal.p.g((Object) dnsServersDataResolver, "dnsServersDataResolver");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
        this.c = presetDnsProvidersSource;
        this.d = dnsServersDataResolver;
    }

    public static final H3.b a(E1.k item) {
        return item.d;
    }

    public static final X3.c b(E1.k item) {
        return item.b;
    }

    public void A3(java.util.Map map) {
        o4.b item = this.a;
        z1.p item2 = z1.p.PreferredServersByUser;
        E1.k$e item3 = new E1.k$e(this);
        item.i((e4.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List N1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomDnsServers;
        java.util.List list = this.f;
        E1.k$b item3 = new E1.k$b(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List u3() {
        D1.e item = this.c;
        return item.a();
    }

    public void v3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedDnsServerId;
        item.t((e4.c) item2, integer);
    }

    public java.util.Map w3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.PreferredServersByUser;
        java.util.Map map = this.g;
        E1.k$d item3 = new E1.k$d(this);
        Object object = item.c((e4.c) item2, (Object) map, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Map) object;
    }

    public void x3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CustomDnsServers;
        E1.k$c item3 = new E1.k$c(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public Integer y3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedDnsServerId;
        Integer integer = this.e;
        return item.h((e4.c) item2, integer);
    }

    public java.util.Set z3() {
        m7.a item = E1.k$a.a;
        return f7.q.d1((Iterable) item);
    }
}
