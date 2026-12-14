package t1;

/** OutboundProxySettingsStorageImpl.kt */
public final class K implements t1.J {
    public final r3.b a;
    public final a3.c b;
    public Boolean c;
    public java.util.List d;
    public Integer e;
    public Boolean f;
    public java.util.List g;

    public K(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c i(t1.K item) {
        return item.b;
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.OutboundProxyAllowToFilterDnsRequests;
        Boolean item3 = this.f;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.OutboundProxyPermissionsList;
        java.util.List list = this.g;
        t1.K$a item3 = new t1.K$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void c(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.Proxies;
        t1.K$d item3 = new t1.K$d(this);
        item.s((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void d(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.OutboundProxyPermissionsList;
        t1.K$b item3 = new t1.K$b(this);
        item.s((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void e(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.OutboundProxyEnabled;
        item2.q((h3.c) item3, item);
    }

    public void f(Integer integer) {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedProxyId;
        item.n((h3.c) item2, integer);
    }

    public java.util.List g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.Proxies;
        java.util.List list = this.d;
        t1.K$c item3 = new t1.K$c(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Integer h() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SelectedProxyId;
        Integer integer = this.e;
        return item.p((h3.c) item2, integer);
    }

    public Boolean s() {
        r3.b item = this.a;
        o1.p item2 = o1.p.OutboundProxyEnabled;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }
}
