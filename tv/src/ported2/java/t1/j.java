package t1;

/** DnsFiltersStorageImpl.kt */
public final class j implements t1.i {
    public final r3.b a;
    public final a3.c b;
    public java.util.List c;
    public java.util.List d;
    public Boolean e;
    public java.util.List f;
    public java.util.List g;

    public j(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c g(t1.j item) {
        return item.b;
    }

    public java.util.List a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DnsUserRules;
        java.util.List list = this.f;
        t1.j$a item3 = new t1.j$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DnsFiltersList;
        java.util.List list = this.c;
        t1.j$e item3 = new t1.j$e(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledDnsUserRules;
        java.util.List list = this.g;
        t1.j$c item3 = new t1.j$c(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DnsUserFilterEnabled;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DnsFiltersMeta;
        java.util.List list = this.d;
        t1.j$f item3 = new t1.j$f(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void f(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.DnsUserRules;
        java.util.Collection collection = A2.g.b((java.util.Collection) list);
        t1.j$b item3 = new t1.j$b(this);
        item.s((h3.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void h(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledDnsUserRules;
        java.util.Collection collection = A2.g.b((java.util.Collection) list);
        t1.j$d item3 = new t1.j$d(this);
        item.s((h3.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void i(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.DnsUserFilterEnabled;
        item2.q((h3.c) item3, item);
    }
}
