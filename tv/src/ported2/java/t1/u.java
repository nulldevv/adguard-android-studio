package t1;

/** FiltersStorageImpl.kt */
public final class u implements t1.t {
    public final r3.b a;
    public final a3.c b;
    public java.util.List c;
    public java.util.List d;
    public Boolean e;
    public java.util.List f;
    public java.util.List g;
    public Boolean h;
    public String i;
    public String j;
    public java.util.Set k;

    public u(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c n(t1.u item) {
        return item.b;
    }

    public void N(String text) {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledAllowListRules;
        item.r((h3.c) item2, text);
    }

    public java.util.List a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AllUserFilterRules;
        java.util.List list = this.f;
        t1.u$a item3 = new t1.u$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.FiltersList;
        java.util.List list = this.c;
        t1.u$f item3 = new t1.u$f(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledUserFilterRules;
        java.util.List list = this.g;
        t1.u$d item3 = new t1.u$d(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.UserFilterEnabled;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.FiltersMeta;
        java.util.List list = this.d;
        t1.u$g item3 = new t1.u$g(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void f(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.AllUserFilterRules;
        java.util.Collection collection = A2.g.b((java.util.Collection) list);
        t1.u$b item3 = new t1.u$b(this);
        item.s((h3.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public Boolean g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AllowListEnabled;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public void h(java.util.List list) {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledUserFilterRules;
        java.util.Collection collection = A2.g.b((java.util.Collection) list);
        t1.u$e item3 = new t1.u$e(this);
        item.s((h3.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void i(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.UserFilterEnabled;
        item2.q((h3.c) item3, item);
    }

    public void j(Boolean item) {
        r3.b item2 = this.a;
        o1.p item3 = o1.p.AllowListEnabled;
        item2.q((h3.c) item3, item);
    }

    public void k(String text) {
        r3.b item = this.a;
        o1.p item2 = o1.p.AllAllowListRules;
        item.r((h3.c) item2, text);
    }

    public java.util.Set l() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AnnoyanceFilterIdsWithConsentApproved;
        java.util.Set set = this.k;
        t1.u$c item3 = new t1.u$c(this);
        Object object = item.o((h3.c) item2, (Object) set, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Set) object;
    }

    public String m() {
        r3.b item = this.a;
        o1.p item2 = o1.p.AllAllowListRules;
        String text = this.i;
        return item.c((h3.c) item2, text);
    }

    public String r0() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledAllowListRules;
        String text = this.j;
        return item.c((h3.c) item2, text);
    }
}
