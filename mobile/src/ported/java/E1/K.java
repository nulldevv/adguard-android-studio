package E1;

/** OutboundProxySettingsStorageImpl.kt */
public final class K implements E1.J {
    public final o4.b a;
    public final X3.c b;
    public Boolean c;
    public java.util.List d;
    public Integer e;
    public Boolean f;
    public java.util.List g;

    public K(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c a(E1.K item) {
        return item.b;
    }

    public Boolean f0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.OutboundProxyEnabled;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean k() {
        o4.b item = this.a;
        z1.p item2 = z1.p.OutboundProxyAllowToFilterDnsRequests;
        Boolean item3 = this.f;
        return item.s((e4.c) item2, item3);
    }

    public java.util.List p2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.Proxies;
        java.util.List list = this.d;
        E1.K$c item3 = new E1.K$c(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List q2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.OutboundProxyPermissionsList;
        java.util.List list = this.g;
        E1.K$a item3 = new E1.K$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void r2(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.Proxies;
        E1.K$d item3 = new E1.K$d(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void s2(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.OutboundProxyPermissionsList;
        E1.K$b item3 = new E1.K$b(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void t2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.OutboundProxyAllowToFilterDnsRequests;
        item2.m((e4.c) item3, item);
    }

    public void u2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.OutboundProxyEnabled;
        item2.m((e4.c) item3, item);
    }

    public Integer v2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedProxyId;
        Integer integer = this.e;
        return item.h((e4.c) item2, integer);
    }

    public void w1(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SelectedProxyId;
        item.t((e4.c) item2, integer);
    }
}
