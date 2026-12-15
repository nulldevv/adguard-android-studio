package lowered.W2;

/** AppsAndCompaniesStatisticsAssistant.kt (W2.c) */
public final class AppsAndCompaniesStatisticsAssistant {
    public String iconsLink;
    /** Ljava/util/Map; */
    public Object domainsWithCompanies;
    /** Ljava/util/Map; */
    public Object companies;

    /** <init>(Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize(Object self, Object iconsLink, Object domainsWithCompanies) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "iconsLink";
                    api.kotlin.jvm.internal.Intrinsics.g(iconsLink, o0);
                    o0 = "domainsWithCompanies";
                    api.kotlin.jvm.internal.Intrinsics.g(domainsWithCompanies, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) self).iconsLink = iconsLink;
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) self).domainsWithCompanies = domainsWithCompanies;
                    iconsLink = ((api.java.util.Map) domainsWithCompanies).values();
                    domainsWithCompanies = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(iconsLink, i0);
                    ((api.java.util.ArrayList) domainsWithCompanies).$init(i0);
                    iconsLink = ((api.java.lang.Iterable) iconsLink).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) iconsLink).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) iconsLink).next();
                    o0 = bridge.Runtime.cast(o0, api.t1.Company.class);
                    o1 = ((api.t1.Company) o0).e();
                    o0 = api.e7.Tuples$t.a(o1, o0);
                    ((api.java.util.Collection) domainsWithCompanies).add(o0);
                    block = 1; continue;
                case 3:
                    iconsLink = api.f7.L.s(domainsWithCompanies);
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) self).companies = iconsLink;
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Le7/n; */
    public static Object a(Object self, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).h(serverAddress);
                    if (o1 == null) { block = 12; continue; }
                case 1:
                    iA1 = 1;
                    o2 = new char[iA1];
                    iA1 = 46;
                    ((char[]) o2)[i0] = (char) iA1;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    serverAddress = api.N8.o.C0(o1, o2, i3, i4, i5, o6);
                    if (serverAddress == null) { block = 12; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) serverAddress).isEmpty();
                    if (i2 != 0) { block = 8; continue; }
                case 3:
                    i2 = ((api.java.util.List) serverAddress).size();
                    serverAddress = ((api.java.util.List) serverAddress).listIterator(i2);
                case 4:
                    i2 = ((api.java.util.ListIterator) serverAddress).hasPrevious();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.ListIterator) serverAddress).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.f7.q.n0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 4; continue;
                case 7:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 4; continue;
                case 8:
                    serverAddress = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) serverAddress).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) serverAddress).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).domainsWithCompanies;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.t1.Company.class);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    serverAddress = api.e7.Tuples$t.a(o0, o1);
                    return serverAddress;
                case 12:
                    iA1 = 0;
                    serverAddress = null;
                    return serverAddress;
            }
        }
    }

    /** b(Ljava/util/HashMap;Lc1/a;Ljava/util/List;)V */
    public static void b(Object self, Object container, Object data, Object apps) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(container, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.g(data, o0);
                    o0 = "apps";
                    api.kotlin.jvm.internal.Intrinsics.g(apps, o0);
                    apps = ((api.java.lang.Iterable) apps).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) apps).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) apps).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$d.class);
                    o1 = ((api.h.AppsProvider$d) o1).b();
                    o2 = ((api.c1.AggregatedAppStatistics) data).c();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    apps = ((api.c1.AggregatedAppStatistics) data).c();
                    o0 = ((api.java.util.Map) container).get(apps);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.W2.AppStatisticsData.$allocate();
                    l5 = 0L;
                    l7 = 0L;
                    l3 = 0L;
                    o1 = o0;
                    ((api.W2.AppStatisticsData) o1).$init(o2, l3, l5, l7);
                    ((api.java.util.Map) container).put(apps, o0);
                case 9:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.W2.AppStatisticsData.class);
                    l2 = ((api.c1.AggregatedAppStatistics) data).a();
                    l4 = ((api.c1.AggregatedAppStatistics) data).b();
                    l6 = ((api.c1.AggregatedAppStatistics) data).d();
                    ((api.W2.AppStatisticsData) o1).e(l2, l4, l6);
                    return;
            }
        }
    }

    /** c(Ljava/util/HashMap;Lc1/b;)V */
    public static void c(Object self, Object container, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        long l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(container, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.g(data, o0);
                    o0 = ((api.c1.AggregatedCompanyStatistics) data).c();
                    o1 = ((api.java.util.Map) container).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.W2.SimplifiedCompanyStatisticsData.$allocate();
                    o3 = ((api.c1.AggregatedCompanyStatistics) data).d();
                    o4 = ((api.c1.AggregatedCompanyStatistics) data).c();
                    o2 = ((api.c1.AggregatedCompanyStatistics) data).f();
                    o5 = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).g(o2);
                    l8 = 0L;
                    l10 = 0L;
                    l6 = 0L;
                    o2 = o1;
                    ((api.W2.SimplifiedCompanyStatisticsData) o2).$init(o3, o4, o5, l6, l8, l10);
                    ((api.java.util.Map) container).put(o0, o1);
                case 2:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.W2.SimplifiedCompanyStatisticsData.class);
                    l3 = ((api.c1.AggregatedCompanyStatistics) data).a();
                    l5 = ((api.c1.AggregatedCompanyStatistics) data).b();
                    l7 = ((api.c1.AggregatedCompanyStatistics) data).e();
                    ((api.W2.SimplifiedCompanyStatisticsData) o2).g(l3, l5, l7);
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (url == null) { block = 2; continue; }
                case 1:
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    o1 = "?domain=www.";
                    o2 = "?domain=";
                    i3 = 0;
                    o3 = null;
                    o0 = url;
                    url = api.N8.o.E(o0, o1, o2, i3, i4, o5);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    url = null;
                case 3:
                    return url;
            }
        }
    }

    /** e(Ljava/lang/String;)Lt1/c; */
    public static Object e(Object self, Object name) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).companies;
        name = ((api.java.util.Map) o0).get(name);
        name = bridge.Runtime.cast(name, api.t1.Company.class);
        return name;
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "//";
        i1 = 0;
        o1 = null;
        i2 = 2;
        url = api.N8.o.Q0(url, o0, o1, i2, o1);
        o0 = "/";
        url = api.N8.o.Y0(url, o0, o1, i2, o1);
        return url;
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.x5.Urlizer.a;
        o1 = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).iconsLink;
        o2 = "domain";
        url = ((api.W2.AppsAndCompaniesStatisticsAssistant) self).f(url);
        url = api.e7.Tuples$t.a(o2, url);
        url = api.f7.L.e(url);
        url = ((api.x5.Urlizer) o0).d(o1, url);
        return url;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (serverAddress == null) { block = 8; continue; }
                case 1:
                    o1 = api.G5.Networker.n;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i1 = api.G5.NetworkerCommonPart.d(o1, serverAddress, i2, i3, o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = api.N8.o.l1(serverAddress);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Character) o0).charValue();
                    i1 = 46;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    serverAddress = api.N8.o.i1(serverAddress, i0);
                case 7:
                    return serverAddress;
                case 8:
                    return o0;
            }
        }
    }

    /** i(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object i(Object self, Object collection, Object sortedBy) throws Throwable {
        Object o0 = null;
        o0 = "collection";
        api.kotlin.jvm.internal.Intrinsics.g(collection, o0);
        o0 = "sortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(sortedBy, o0);
        o0 = api.W2.Comparisons$b.$allocate();
        ((api.W2.Comparisons$b) o0).$init(sortedBy);
        sortedBy = api.W2.Comparisons$d.$allocate();
        ((api.W2.Comparisons$d) sortedBy).$init(o0);
        collection = api.f7.q.S0(collection, sortedBy);
        return collection;
    }

    /** j(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List; */
    public static Object j(Object self, Object collection, Object sortedBy) throws Throwable {
        Object o0 = null;
        o0 = "collection";
        api.kotlin.jvm.internal.Intrinsics.g(collection, o0);
        o0 = "sortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(sortedBy, o0);
        o0 = api.W2.Comparisons$c.$allocate();
        ((api.W2.Comparisons$c) o0).$init(sortedBy);
        sortedBy = api.W2.Comparisons$e.$allocate();
        ((api.W2.Comparisons$e) sortedBy).$init(o0);
        collection = api.f7.q.S0(collection, sortedBy);
        return collection;
    }
}
