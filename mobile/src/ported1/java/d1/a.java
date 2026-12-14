package d1;

/** AggregatedAppStatisticsAssistant.kt */
public final class a {
    public static final d1.a$a c;
    public static final C3.n d;
    public final c1.l a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        d1.a$a item = new d1.a$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = d1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public a(c1.l statisticsDataResolver, kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.g((Object) statisticsDataResolver, "statisticsDataResolver");
        kotlin.jvm.internal.p.g((Object) databaseRowAccess, "databaseRowAccess");
        this.a = statisticsDataResolver;
        this.b = databaseRowAccess;
    }

    public static final C3.n a() {
        return d1.a.d;
    }

    public static final c1.l b(d1.a item) {
        return item.a;
    }

    public final String c(L5.l item) {
        C1.b item2 = C1.b.ColumnPackageName;
        String text = item2.getKey();
        d1.a$b item3 = d1.a$b.ColumnPackageName;
        String text2 = item3.getKey();
        C1.b item4 = C1.b.ColumnNetworkType;
        String text3 = item4.getKey();
        d1.a$b item5 = d1.a$b.ColumnNetworkType;
        String text4 = item5.getKey();
        C1.b item6 = C1.b.ColumnBlockedAds;
        String text5 = item6.getKey();
        d1.a$b item7 = d1.a$b.ColumnBlockedAds;
        String text6 = item7.getKey();
        C1.b item8 = C1.b.ColumnBlockedTrackers;
        String text7 = item8.getKey();
        d1.a$b item9 = d1.a$b.ColumnBlockedTrackers;
        String text8 = item9.getKey();
        C1.b item10 = C1.b.ColumnTotalRequests;
        String text9 = item10.getKey();
        d1.a$b item11 = d1.a$b.ColumnTotalRequests;
        String text10 = item11.getKey();
        C1.b item12 = C1.b.TableName;
        String text11 = item12.getKey();
        C1.b item13 = C1.b.ColumnAverageTime;
        String text12 = item13.getKey();
        long value = item.c();
        long value2 = item.e();
        String text13 = item2.getKey();
        String text14 = item4.getKey();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            SELECT\n                ");
        stringBuilder.append(text);
        stringBuilder.append("            AS ");
        stringBuilder.append(text2);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text3);
        stringBuilder.append("            AS ");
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
        stringBuilder.append(" BETWEEN ");
        stringBuilder.append(value);
        stringBuilder.append(" AND ");
        stringBuilder.append(value2);
        stringBuilder.append("\n            GROUP BY ");
        stringBuilder.append(text13);
        stringBuilder.append(", ");
        stringBuilder.append(text14);
        stringBuilder.append("\n        ");
        String text15 = stringBuilder.toString();
        return N8.o.g(text15);
    }

    public final java.util.List d(L5.l period) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        C3.n item = d1.a.d;
        long value = period.c();
        long value2 = period.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get aggregated app statistics from ");
        stringBuilder.append(value);
        stringBuilder.append(" to ");
        stringBuilder.append(value2);
        stringBuilder.append(" for range ");
        stringBuilder.append((Object) period);
        stringBuilder.append("\' received");
        String text = stringBuilder.toString();
        item.debug(text);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        String text2 = this.c(period);
        kotlin.jvm.functions.Function2 function2 = this.b;
        d1.a$c item2 = new d1.a$c(this, arrayList);
        function2.invoke((Object) text2, (Object) item2);
        return arrayList;
    }
}
