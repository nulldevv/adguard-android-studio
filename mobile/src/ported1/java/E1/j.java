package E1;

/** DnsFiltersStorageImpl.kt */
public final class j implements E1.i {
    public final o4.b a;
    public final X3.c b;
    public java.util.List c;
    public java.util.List d;
    public Boolean e;
    public java.util.List f;
    public java.util.List g;

    public j(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c i(E1.j item) {
        return item.b;
    }

    public java.util.List a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DnsUserRules;
        java.util.List list = this.f;
        E1.j$a item3 = new E1.j$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List b() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DnsFiltersList;
        java.util.List list = this.c;
        E1.j$e item3 = new E1.j$e(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List c() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledDnsUserRules;
        java.util.List list = this.g;
        E1.j$c item3 = new E1.j$c(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean d() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DnsUserFilterEnabled;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public java.util.List e() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DnsFiltersMeta;
        java.util.List list = this.d;
        E1.j$f item3 = new E1.j$f(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void f(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DnsUserRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.j$b item3 = new E1.j$b(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void g(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledDnsUserRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.j$d item3 = new E1.j$d(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void h(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.DnsUserFilterEnabled;
        item2.m((e4.c) item3, item);
    }
}
