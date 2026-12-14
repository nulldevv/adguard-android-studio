package E1;

/** VpnServiceSettingsStorageImpl.kt */
public final class Z implements E1.Y {
    public final o4.b a;
    public Integer b;
    public String c;
    public Boolean d;
    public Boolean e;
    public Boolean f;
    public String g;
    public Boolean h;

    public Z(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public void A2(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.IPv4Address;
        item.j((e4.c) item2, text);
    }

    public void B2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ForceIPv4DefaultRoute;
        item2.m((e4.c) item3, item);
    }

    public void C2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.WritePcap;
        item2.m((e4.c) item3, item);
    }

    public Boolean Q() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IncludeGateway;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public Boolean l() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ForceIPv4ComplexRoute;
        Boolean item3 = this.f;
        return item.s((e4.c) item2, item3);
    }

    public String l2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IPv4Address;
        String text = this.c;
        return item.n((e4.c) item2, text);
    }

    public Integer m0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.Mtu;
        Integer integer = this.b;
        return item.h((e4.c) item2, integer);
    }

    public Boolean u2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.WritePcap;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public Boolean v2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ForceIPv4DefaultRoute;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public void w2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.IncludeGateway;
        item2.m((e4.c) item3, item);
    }

    public void x2(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.ForceIPv4ComplexRoute;
        item2.m((e4.c) item3, item);
    }

    public void y2(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.Mtu;
        item.t((e4.c) item2, integer);
    }

    public String z0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.IPv6Address;
        String text = this.g;
        return item.n((e4.c) item2, text);
    }

    public void z2(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.IPv6Address;
        item.j((e4.c) item2, text);
    }
}
