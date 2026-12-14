package t1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C implements t1.B {
    public static final t1.C$a v;
    public final r3.b a;
    public final r3.b b;
    public final a3.c c;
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
        t1.C$a item = new t1.C$a((kotlin.jvm.internal.h) null);
        v = item;
    }

    public C(r3.b prefsAdapter, r3.b secretsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) secretsAdapter, "secretsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = secretsAdapter;
        this.c = jsonSerializer;
    }

    public static final a3.c v(t1.C item) {
        return item.c;
    }

    public String a() {
        r3.b item = this.b;
        o1.p item2 = o1.p.SecondaryCertKeyPairInPem;
        String text = this.f;
        return item.c((h3.c) item2, text);
    }

    public java.util.List b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsAllowlistCustomRules;
        java.util.List list = this.n;
        t1.C$c item3 = new t1.C$c(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.FilterWithEvCertificate;
        Boolean item3 = this.g;
        return item.a((h3.c) item2, item3);
    }

    public void d(String text) {
        r3.b item = this.b;
        o1.p item2 = o1.p.CertKeyPairInPem;
        item.r((h3.c) item2, text);
    }

    public java.util.List e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExcludedSubdomainsHttpsAllowlistRules;
        java.util.List list = this.q;
        t1.C$i item3 = new t1.C$i(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public String f() {
        r3.b item = this.b;
        o1.p item2 = o1.p.CertKeyPairInPem;
        String text = this.e;
        return item.c((h3.c) item2, text);
    }

    public java.util.List g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledHttpsAllowlistCustomRules;
        java.util.List list = this.o;
        t1.C$f item3 = new t1.C$f(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List h() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledHttpsAllowlistDefaultRules;
        java.util.List list = this.m;
        t1.C$g item3 = new t1.C$g(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void i(String text) {
        r3.b item = this.b;
        o1.p item2 = o1.p.SecondaryCertKeyPairInPem;
        item.r((h3.c) item2, text);
    }

    public com.adguard.android.management.https.HttpsFilteringMode j() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsFilteringMode;
        com.adguard.android.management.https.HttpsFilteringMode.Companion companion = com.adguard.android.management.https.HttpsFilteringMode.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.management.https.HttpsFilteringMode) item3;
    }

    public Boolean k() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsAllowlistEnabled;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public Boolean l() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsBlocklistEnabled;
        Boolean item3 = this.i;
        return item.a((h3.c) item2, item3);
    }

    public Boolean m() {
        r3.b item = this.a;
        o1.p item2 = o1.p.EnableECH;
        Boolean item3 = this.t;
        return item.a((h3.c) item2, item3);
    }

    public Boolean n() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsFilteringEnabled;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List o() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DisabledHttpsBlocklistRules;
        java.util.List list = this.p;
        t1.C$h item3 = new t1.C$h(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List p() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsAllowList;
        java.util.List list = this.j;
        t1.C$b item3 = new t1.C$b(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean q() {
        r3.b item = this.a;
        o1.p item2 = o1.p.Http3FilteringEnabled;
        Boolean item3 = this.u;
        return item.a((h3.c) item2, item3);
    }

    public java.util.List r() {
        r3.b item = this.a;
        o1.p item2 = o1.p.HttpsBlockList;
        java.util.List list = this.k;
        t1.C$d item3 = new t1.C$d(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List s() {
        r3.b item = this.a;
        o1.p item2 = o1.p.DeletedHttpsAllowlistDefaultRules;
        java.util.List list = this.l;
        t1.C$e item3 = new t1.C$e(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public java.util.List t() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ExcludedSubdomainsHttpsBlocklistRules;
        java.util.List list = this.r;
        t1.C$j item3 = new t1.C$j(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean u() {
        r3.b item = this.a;
        o1.p item2 = o1.p.EnableOSCP;
        Boolean item3 = this.s;
        return item.a((h3.c) item2, item3);
    }
}
