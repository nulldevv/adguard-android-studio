package t1;

/** VpnServiceSettingsStorageImpl.kt */
public final class Z implements t1.Y {
    public final r3.b a;
    public Integer b;
    public String c;
    public Boolean d;
    public Boolean e;
    public Boolean f;
    public String g;
    public Boolean h;

    public Z(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean X() {
        r3.b item = this.a;
        o1.p item2 = o1.p.WritePcap;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ForceIPv4ComplexRoute;
        Boolean item3 = this.f;
        return item.a((h3.c) item2, item3);
    }

    public void b(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.IncludeGateway;
        item2.q((h3.c) item3, item);
    }

    public Integer c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.Mtu;
        Integer integer = this.b;
        return item.p((h3.c) item2, integer);
    }

    public String d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IPv6Address;
        String text = this.g;
        return item.c((h3.c) item2, text);
    }

    public String e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IPv4Address;
        String text = this.c;
        return item.c((h3.c) item2, text);
    }

    public Boolean f() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ForceIPv4DefaultRoute;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public void g(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.WritePcap;
        item2.q((h3.c) item3, item);
    }

    public Boolean n() {
        r3.b item = this.a;
        o1.p item2 = o1.p.IncludeGateway;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }
}
