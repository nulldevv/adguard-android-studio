package E1;

/** FiltersStorageImpl.kt */
public final class u implements E1.t {
    public final o4.b a;
    public final X3.c b;
    public java.util.List c;
    public java.util.List d;
    public Boolean e;
    public java.util.List f;
    public java.util.List g;
    public Boolean h;
    public String i;
    public String j;
    public java.util.Set k;

    public u(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c i(E1.u item) {
        return item.b;
    }

    public java.util.Set A3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AnnoyanceFilterIdsWithConsentApproved;
        java.util.Set set = this.k;
        E1.u$c item3 = new E1.u$c(this);
        Object object = item.c((e4.c) item2, (Object) set, (kotlin.jvm.functions.Function1) item3);
        return (java.util.Set) object;
    }

    public void B3(java.util.Set set) {
        o4.b item = this.a;
        z1.p item2 = z1.p.AnnoyanceFilterIdsWithConsentApproved;
        java.util.Collection collection = x3.g.b((java.util.Collection) set);
        E1.u$d item3 = new E1.u$d(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public String C3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AllAllowListRules;
        String text = this.i;
        return item.n((e4.c) item2, text);
    }

    public void R1(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledAllowListRules;
        item.j((e4.c) item2, text);
    }

    public java.util.List a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AllUserFilterRules;
        java.util.List list = this.f;
        E1.u$a item3 = new E1.u$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List b() {
        o4.b item = this.a;
        z1.p item2 = z1.p.FiltersList;
        java.util.List list = this.c;
        E1.u$g item3 = new E1.u$g(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List c() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledUserFilterRules;
        java.util.List list = this.g;
        E1.u$e item3 = new E1.u$e(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean d() {
        o4.b item = this.a;
        z1.p item2 = z1.p.UserFilterEnabled;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public java.util.List e() {
        o4.b item = this.a;
        z1.p item2 = z1.p.FiltersMeta;
        java.util.List list = this.d;
        E1.u$h item3 = new E1.u$h(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void f(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.AllUserFilterRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.u$b item3 = new E1.u$b(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void g(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledUserFilterRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.u$f item3 = new E1.u$f(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void h(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.UserFilterEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean j() {
        o4.b item = this.a;
        z1.p item2 = z1.p.AllowListEnabled;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public String x3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledAllowListRules;
        String text = this.j;
        return item.n((e4.c) item2, text);
    }

    public void y3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.AllowListEnabled;
        item2.m((e4.c) item3, item);
    }

    public void z3(String text) {
        o4.b item = this.a;
        z1.p item2 = z1.p.AllAllowListRules;
        item.j((e4.c) item2, text);
    }
}
