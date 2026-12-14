package V2;

/** CompanyStatisticsViewModel.kt */
public final class f$a {
    public final V2.f$d a;
    public final java.util.HashMap b;
    public final java.util.HashMap c;
    public final java.util.HashMap d;
    public final V2.f$b e;
    public final java.util.HashMap f;
    public final java.util.HashMap g;
    public final java.util.HashMap h;
    public final java.util.HashMap i;
    public final java.util.HashMap j;
    public final V2.f k;

    public f$a(V2.f item) {
        this.k = item;
        V2.f$d item2 = new V2.f$d(0L, 0L, 0L);
        this.a = item2;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.b = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        this.c = hashMap2;
        java.util.HashMap hashMap3 = new java.util.HashMap();
        this.d = hashMap3;
        V2.f$b item3 = new V2.f$b(0L, 0L, 0L);
        this.e = item3;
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

    public final V2.f$f a(com.adguard.android.storage.DatePeriod datePeriod, t1.c item, z7.k item2, String text, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2) {
        kotlin.jvm.internal.p.g((Object) datePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) item2, "chartTimeRangeForRequests");
        kotlin.jvm.internal.p.g((Object) networkTypeForUI, "networkTypeForDataUsage");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy, "domainsSortedBy");
        kotlin.jvm.internal.p.g((Object) groupedStatisticsSortedBy2, "applicationsSortedBy");
        V2.f$d item3 = this.a;
        java.util.HashMap hashMap = this.b;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        java.util.HashMap hashMap2 = this.c;
        java.util.Collection collection2 = hashMap2.values();
        kotlin.jvm.internal.p.f((Object) collection2, "<get-values>(...)");
        java.util.HashMap hashMap3 = this.d;
        java.util.Collection collection3 = hashMap3.values();
        kotlin.jvm.internal.p.f((Object) collection3, "<get-values>(...)");
        V2.f$e item4 = new V2.f$e(collection, collection2, collection3, item2);
        V2.f$b item5 = this.e;
        java.util.HashMap hashMap4 = this.f;
        java.util.Collection collection4 = hashMap4.values();
        kotlin.jvm.internal.p.f((Object) collection4, "<get-values>(...)");
        java.util.HashMap hashMap5 = this.g;
        java.util.Collection collection5 = hashMap5.values();
        kotlin.jvm.internal.p.f((Object) collection5, "<get-values>(...)");
        java.util.HashMap hashMap6 = this.h;
        java.util.Collection collection6 = hashMap6.values();
        kotlin.jvm.internal.p.f((Object) collection6, "<get-values>(...)");
        V2.f$c item6 = new V2.f$c(collection4, collection5, collection6, item2);
        java.util.List list = this.b(groupedStatisticsSortedBy2);
        java.util.HashMap hashMap7 = this.i;
        int value = hashMap7.size();
        if (value <= 3) {
            java.util.List list2 = this.l(groupedStatisticsSortedBy);
            java.util.HashMap hashMap8 = this.j;
            int value2 = hashMap8.size();
            if (value2 <= 3) {
                V2.f$f item7 = new V2.f$f(item, text, datePeriod, item3, item4, item5, item6, list, false, list2, false, networkTypeForUI, groupedStatisticsSortedBy, groupedStatisticsSortedBy2);
                return item7;
            }
            V2.f$f item8 = new V2.f$f(item, text, datePeriod, item3, item4, item5, item6, list, false, list2, true, networkTypeForUI, groupedStatisticsSortedBy, groupedStatisticsSortedBy2);
            return item8;
        }
        java.util.List list3 = this.l(groupedStatisticsSortedBy);
        java.util.HashMap hashMap9 = this.j;
        int value3 = hashMap9.size();
        if (value3 <= 3) {
            V2.f$f item9 = new V2.f$f(item, text, datePeriod, item3, item4, item5, item6, list, true, list3, false, networkTypeForUI, groupedStatisticsSortedBy, groupedStatisticsSortedBy2);
            return item9;
        }
        V2.f$f item10 = new V2.f$f(item, text, datePeriod, item3, item4, item5, item6, list, true, list3, true, networkTypeForUI, groupedStatisticsSortedBy, groupedStatisticsSortedBy2);
        return item10;
    }

    public final java.util.List b(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        V2.f item = this.k;
        W2.c item2 = V2.f.b(item);
        java.util.HashMap hashMap = this.i;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        java.util.List list = item2.i(collection, groupedStatisticsSortedBy);
        return f7.q.U0((Iterable) list, 3);
    }

    public final java.util.HashMap c() {
        return this.i;
    }

    public final V2.f$b d() {
        return this.e;
    }

    public final V2.f$d e() {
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

    public final java.util.List l(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        java.util.HashMap hashMap = this.j;
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        V2.f$a$b item = new V2.f$a$b(groupedStatisticsSortedBy);
        java.util.List list = f7.q.S0((Iterable) collection, (java.util.Comparator) item);
        return f7.q.U0((Iterable) list, 3);
    }

    public final java.util.HashMap m() {
        return this.j;
    }
}
