package V2;

/** DomainStatisticsViewModel.kt */
public final class j$a {
    public final V2.j$d a;
    public final java.util.HashMap b;
    public final java.util.HashMap c;
    public final java.util.HashMap d;
    public final V2.j$b e;
    public final java.util.HashMap f;
    public final java.util.HashMap g;
    public final java.util.HashMap h;
    public final java.util.HashMap i;
    public final java.util.HashMap j;

    public j$a() {
        V2.j$d item = new V2.j$d(0L, 0L, 0L);
        this.a = item;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.b = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        this.c = hashMap2;
        java.util.HashMap hashMap3 = new java.util.HashMap();
        this.d = hashMap3;
        V2.j$b item2 = new V2.j$b(0L, 0L, 0L);
        this.e = item2;
        java.util.HashMap hashMap4 = new java.util.HashMap();
        this.f = hashMap4;
        java.util.HashMap hashMap5 = new java.util.HashMap();
        this.g = hashMap5;
        java.util.HashMap hashMap6 = new java.util.HashMap();
        this.h = hashMap6;
        java.util.HashMap hashMap7 = new java.util.HashMap();
        this.i = hashMap7;
        java.util.HashMap hashMap8 = new java.util.HashMap();
        this.j = hashMap8;
    }

    public final V2.j$f a(String text, String text2, com.adguard.android.storage.DatePeriod datePeriod, z7.k item) {
        kotlin.jvm.internal.p.g((Object) text, "companyName");
        kotlin.jvm.internal.p.g((Object) text2, "domain");
        kotlin.jvm.internal.p.g((Object) datePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) item, "chartTimeRangeForRequests");
        V2.j$d item2 = this.a;
        java.util.HashMap hashMap = this.b;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        java.util.HashMap hashMap2 = this.c;
        java.util.Collection collection2 = hashMap2.values();
        kotlin.jvm.internal.p.f((Object) collection2, "<get-values>(...)");
        java.util.HashMap hashMap3 = this.d;
        java.util.Collection collection3 = hashMap3.values();
        kotlin.jvm.internal.p.f((Object) collection3, "<get-values>(...)");
        V2.j$e item3 = new V2.j$e(collection, collection2, collection3, item);
        V2.j$b item4 = this.e;
        java.util.HashMap hashMap4 = this.f;
        java.util.Collection collection4 = hashMap4.values();
        kotlin.jvm.internal.p.f((Object) collection4, "<get-values>(...)");
        java.util.HashMap hashMap5 = this.g;
        java.util.Collection collection5 = hashMap5.values();
        kotlin.jvm.internal.p.f((Object) collection5, "<get-values>(...)");
        java.util.HashMap hashMap6 = this.h;
        java.util.Collection collection6 = hashMap6.values();
        kotlin.jvm.internal.p.f((Object) collection6, "<get-values>(...)");
        V2.j$c item5 = new V2.j$c(collection4, collection5, collection6, item);
        java.util.List list = this.l();
        java.util.HashMap hashMap7 = this.i;
        int value = hashMap7.size();
        if (value <= 3) {
            java.util.List list2 = this.b();
            java.util.HashMap hashMap8 = this.j;
            int value2 = hashMap8.size();
            if (value2 <= 3) {
                V2.j$f item6 = new V2.j$f(text, text2, datePeriod, item2, item3, item4, item5, list, false, list2, false);
                return item6;
            }
            V2.j$f item7 = new V2.j$f(text, text2, datePeriod, item2, item3, item4, item5, list, false, list2, true);
            return item7;
        }
        java.util.List list3 = this.b();
        java.util.HashMap hashMap9 = this.j;
        int value3 = hashMap9.size();
        if (value3 <= 3) {
            V2.j$f item8 = new V2.j$f(text, text2, datePeriod, item2, item3, item4, item5, list, true, list3, false);
            return item8;
        }
        V2.j$f item9 = new V2.j$f(text, text2, datePeriod, item2, item3, item4, item5, list, true, list3, true);
        return item9;
    }

    public final java.util.List b() {
        java.util.HashMap hashMap = this.j;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        V2.j$a$a item = new V2.j$a$a();
        java.util.List list = f7.q.S0((Iterable) collection, (java.util.Comparator) item);
        return f7.q.U0((Iterable) list, 3);
    }

    public final java.util.HashMap c() {
        return this.j;
    }

    public final V2.j$b d() {
        return this.e;
    }

    public final V2.j$d e() {
        return this.a;
    }

    public final java.util.HashMap f() {
        return this.h;
    }

    public final java.util.HashMap g() {
        return this.f;
    }

    public final java.util.HashMap h() {
        return this.g;
    }

    public final java.util.HashMap i() {
        return this.b;
    }

    public final java.util.HashMap j() {
        return this.c;
    }

    public final java.util.HashMap k() {
        return this.d;
    }

    public final java.util.List l() {
        java.util.HashMap hashMap = this.i;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        V2.j$a$b item = new V2.j$a$b();
        java.util.List list = f7.q.S0((Iterable) collection, (java.util.Comparator) item);
        return f7.q.U0((Iterable) list, 3);
    }

    public final java.util.HashMap m() {
        return this.i;
    }
}
