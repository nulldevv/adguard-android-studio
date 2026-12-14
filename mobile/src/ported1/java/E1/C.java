package E1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C implements E1.B {
    public static final E1.C$a v;
    public final o4.b a;
    public final o4.b b;
    public final X3.c c;
    public Boolean d;
    public String e;
    public String f;
    public Boolean g;
    public Boolean h;
    public Boolean i;
    public java.util.List j;
    public java.util.List k;
    public java.util.List l;
    public java.util.List m;
    public java.util.List n;
    public java.util.List o;
    public java.util.List p;
    public java.util.List q;
    public java.util.List r;
    public Boolean s;
    public Boolean t;
    public Boolean u;

    static {
        E1.C$a item = new E1.C$a((kotlin.jvm.internal.h) null);
        v = item;
    }

    public C(o4.b prefsAdapter, o4.b secretsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) secretsAdapter, "secretsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = secretsAdapter;
        this.c = jsonSerializer;
    }

    public static final X3.c a(E1.C item) {
        return item.c;
    }

    public void A1(com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsFilteringMode;
        item.d((e4.c) item2, (x5.e) httpsFilteringMode);
    }

    public Boolean D3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.EnableOSCP;
        Boolean item3 = this.s;
        return item.s((e4.c) item2, item3);
    }

    public java.util.List E() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsAllowlistCustomRules;
        java.util.List list = this.n;
        E1.C$d item3 = new E1.C$d(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public String E3() {
        o4.b item = this.b;
        z1.p item2 = z1.p.SecondaryCertKeyPairInPem;
        String text = this.f;
        return item.n((e4.c) item2, text);
    }

    public Boolean F() {
        o4.b item = this.a;
        z1.p item2 = z1.p.FilterWithEvCertificate;
        Boolean item3 = this.g;
        return item.s((e4.c) item2, item3);
    }

    public void F3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.EnableECH;
        item2.m((e4.c) item3, item);
    }

    public void G3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.FilterWithEvCertificate;
        item2.m((e4.c) item3, item);
    }

    public void H3(String text) {
        o4.b item = this.b;
        z1.p item2 = z1.p.CertKeyPairInPem;
        item.j((e4.c) item2, text);
    }

    public void I3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DeletedHttpsAllowlistDefaultRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$i item3 = new E1.C$i(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void J3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedSubdomainsHttpsAllowlistRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$q item3 = new E1.C$q(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void K3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HttpsAllowlistEnabled;
        item2.m((e4.c) item3, item);
    }

    public java.util.List L3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedSubdomainsHttpsAllowlistRules;
        java.util.List list = this.q;
        E1.C$p item3 = new E1.C$p(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean M1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.EnableECH;
        Boolean item3 = this.t;
        return item.s((e4.c) item2, item3);
    }

    public String M3() {
        o4.b item = this.b;
        z1.p item2 = z1.p.CertKeyPairInPem;
        String text = this.e;
        return item.n((e4.c) item2, text);
    }

    public java.util.List N3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsAllowlistCustomRules;
        java.util.List list = this.o;
        E1.C$j item3 = new E1.C$j(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void O3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedSubdomainsHttpsBlocklistRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$s item3 = new E1.C$s(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void P3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsBlocklistRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$o item3 = new E1.C$o(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List Q3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsAllowlistDefaultRules;
        java.util.List list = this.m;
        E1.C$l item3 = new E1.C$l(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void R3(String text) {
        o4.b item = this.b;
        z1.p item2 = z1.p.SecondaryCertKeyPairInPem;
        item.j((e4.c) item2, text);
    }

    public void S3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HttpsBlocklistEnabled;
        item2.m((e4.c) item3, item);
    }

    public Boolean T3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsAllowlistEnabled;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public void U3(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsBlockList;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$g item3 = new E1.C$g(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public Boolean V3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsBlocklistEnabled;
        Boolean item3 = this.i;
        return item.s((e4.c) item2, item3);
    }

    public Boolean W3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsFilteringEnabled;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public java.util.List X3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsBlocklistRules;
        java.util.List list = this.p;
        E1.C$n item3 = new E1.C$n(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List Y3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsAllowList;
        java.util.List list = this.j;
        E1.C$b item3 = new E1.C$b(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void Z3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.HttpsFilteringEnabled;
        item2.m((e4.c) item3, item);
    }

    public void a4(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsAllowlistCustomRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$e item3 = new E1.C$e(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List b4() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsBlockList;
        java.util.List list = this.k;
        E1.C$f item3 = new E1.C$f(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void c4(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsAllowList;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$c item3 = new E1.C$c(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public void d4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.EnableOSCP;
        item2.m((e4.c) item3, item);
    }

    public void e4(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsAllowlistDefaultRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$m item3 = new E1.C$m(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List f4() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ExcludedSubdomainsHttpsBlocklistRules;
        java.util.List list = this.r;
        E1.C$r item3 = new E1.C$r(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void g4(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.Http3FilteringEnabled;
        item2.m((e4.c) item3, item);
    }

    public void h4(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.DisabledHttpsAllowlistCustomRules;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.C$k item3 = new E1.C$k(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }

    public Boolean o2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.Http3FilteringEnabled;
        Boolean item3 = this.u;
        return item.s((e4.c) item2, item3);
    }

    public com.adguard.android.management.https.HttpsFilteringMode v1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.HttpsFilteringMode;
        com.adguard.android.management.https.HttpsFilteringMode.Companion companion = com.adguard.android.management.https.HttpsFilteringMode.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.management.https.HttpsFilteringMode) item3;
    }

    public java.util.List w2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.DeletedHttpsAllowlistDefaultRules;
        java.util.List list = this.l;
        E1.C$h item3 = new E1.C$h(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }
}
