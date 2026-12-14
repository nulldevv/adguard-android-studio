package o1;

/** CompaniesDataProvider.kt */
public final class d {
    public final o1.e a;
    public final a3.c b;
    public final m6.g c;
    public final m2.a d;
    public final m2.a e;
    public final m2.a f;

    public d(o1.e descriptionsSource, W0.b statisticsDataResolver, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) descriptionsSource, "descriptionsSource");
        kotlin.jvm.internal.p.f((Object) statisticsDataResolver, "statisticsDataResolver");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = descriptionsSource;
        this.b = jsonSerializer;
        o1.d$b item = new o1.d$b(statisticsDataResolver);
        m6.g item2 = m6.h.a((B6.a) item);
        this.c = item2;
        m2.b$b item3 = m2.b$b.b;
        o1.d$d item4 = o1.d$d.e;
        m2.a item5 = new m2.a((m2.b) item3, false, false, (B6.a) item4, 6, (kotlin.jvm.internal.h) null);
        this.d = item5;
        o1.d$a item6 = new o1.d$a(this);
        m2.a item7 = new m2.a((m2.b) item3, false, false, (B6.a) item6, 6, (kotlin.jvm.internal.h) null);
        this.e = item7;
        o1.d$c item8 = new o1.d$c(this);
        m2.a item9 = new m2.a((m2.b) item3, false, false, (B6.a) item8, 6, (kotlin.jvm.internal.h) null);
        this.f = item9;
    }

    public static final o1.c a(o1.d item) {
        return item.d();
    }

    public static final a3.c b(o1.d item) {
        return item.b;
    }

    public final java.util.List c() {
        m2.a item = this.e;
        Object object = item.b();
        java.util.List list = (java.util.List) object;
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }

    public final o1.c d() {
        m6.g item = this.c;
        Object object = item.getValue();
        return (o1.c) object;
    }

    public final java.util.Map e() {
        m2.a item = this.f;
        Object object = item.b();
        java.util.HashMap hashMap = (java.util.HashMap) object;
        if (hashMap == null) {
            return n6.L.h();
        }
        return hashMap;
    }

    public final java.util.Set f() {
        m2.a item = this.d;
        Object object = item.b();
        java.util.HashSet hashSet = (java.util.HashSet) object;
        if (hashSet == null) {
            return n6.V.d();
        }
        return hashSet;
    }
}
