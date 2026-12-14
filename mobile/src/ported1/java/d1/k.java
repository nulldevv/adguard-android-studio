package d1;

/** SubdomainsByDomainStatisticsAssistant.kt */
public final class k {
    public static final d1.k$a b;
    public static final C3.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        d1.k$a item = new d1.k$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = d1.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        c = item3;
    }

    public k(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.g((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }

    public static final C3.n a() {
        return d1.k.c;
    }

    public final String b(L5.l item, String text) {
        C1.b item2 = C1.b.ColumnServerAddress;
        String text2 = item2.getKey();
        d1.k$b item3 = d1.k$b.ColumnIsSubdomain;
        String text3 = item3.getKey();
        String text4 = item2.getKey();
        C1.b item4 = C1.b.ColumnBlockedAds;
        String text5 = item4.getKey();
        d1.k$b item5 = d1.k$b.ColumnTotalBlockedAds;
        String text6 = item5.getKey();
        C1.b item6 = C1.b.ColumnBlockedTrackers;
        String text7 = item6.getKey();
        d1.k$b item7 = d1.k$b.ColumnTotalBlockedTrackers;
        String text8 = item7.getKey();
        C1.b item8 = C1.b.ColumnTotalRequests;
        String text9 = item8.getKey();
        d1.k$b item9 = d1.k$b.ColumnTotalRequests;
        String text10 = item9.getKey();
        C1.b item10 = C1.b.TableName;
        String text11 = item10.getKey();
        String text12 = item3.getKey();
        C1.b item11 = C1.b.ColumnAverageTime;
        String text13 = item11.getKey();
        long value = item.c();
        long value2 = item.e();
        String text14 = item2.getKey();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            SELECT\n                IS_SUBDOMAIN(\'");
        stringBuilder.append(text);
        stringBuilder.append("\', ");
        stringBuilder.append(text2);
        stringBuilder.append(") AS ");
        stringBuilder.append(text3);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text4);
        stringBuilder.append(",\n                SUM(");
        stringBuilder.append(text5);
        stringBuilder.append(")        AS ");
        stringBuilder.append(text6);
        stringBuilder.append(",\n                SUM(");
        stringBuilder.append(text7);
        stringBuilder.append(")   AS ");
        stringBuilder.append(text8);
        stringBuilder.append(",\n                SUM(");
        stringBuilder.append(text9);
        stringBuilder.append(")     AS ");
        stringBuilder.append(text10);
        stringBuilder.append("\n            FROM ");
        stringBuilder.append(text11);
        stringBuilder.append("\n            WHERE ");
        stringBuilder.append(text12);
        stringBuilder.append(" = 1 AND ");
        stringBuilder.append(text13);
        stringBuilder.append(" BETWEEN ");
        stringBuilder.append(value);
        stringBuilder.append(" AND ");
        stringBuilder.append(value2);
        stringBuilder.append("\n            GROUP BY ");
        stringBuilder.append(text14);
        stringBuilder.append("\n        ");
        return stringBuilder.toString();
    }

    public final java.util.Map c(L5.l timeRangeUnit, String domain) {
        kotlin.jvm.internal.p.g((Object) timeRangeUnit, "timeRangeUnit");
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        C3.n item = d1.k.c;
        long value = timeRangeUnit.c();
        long value2 = timeRangeUnit.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get subdomains statistics for domain ");
        stringBuilder.append(domain);
        stringBuilder.append(" from ");
        stringBuilder.append(value);
        stringBuilder.append(" to ");
        stringBuilder.append(value2);
        stringBuilder.append(" for period ");
        stringBuilder.append((Object) timeRangeUnit);
        stringBuilder.append("\' received");
        String text = stringBuilder.toString();
        item.debug(text);
        java.util.HashMap hashMap = new java.util.HashMap();
        String text2 = this.b(timeRangeUnit, domain);
        kotlin.jvm.functions.Function2 function2 = this.a;
        d1.k$c item2 = new d1.k$c(hashMap, text2);
        function2.invoke((Object) text2, (Object) item2);
        return hashMap;
    }
}
