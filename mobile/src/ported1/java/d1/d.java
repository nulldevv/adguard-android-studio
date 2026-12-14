package d1;

/** CompanyDomainsStatisticsAssistant.kt */
public final class d {
    public static final d1.d$a b;
    public static final C3.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        d1.d$a item = new d1.d$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = d1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        c = item3;
    }

    public d(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.g((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }

    public static final C3.n a() {
        return d1.d.c;
    }

    public final java.util.Map b(L5.l item, String text) {
        kotlin.jvm.internal.p.g((Object) item, "timeRangeUnit");
        kotlin.jvm.internal.p.g((Object) text, "company");
        C3.n item2 = d1.d.c;
        long value = item.c();
        long value2 = item.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get domains statistics for company ");
        stringBuilder.append(text);
        stringBuilder.append(" from ");
        stringBuilder.append(value);
        stringBuilder.append(" to ");
        stringBuilder.append(value2);
        stringBuilder.append(" for period ");
        stringBuilder.append((Object) item);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item2.debug(text2);
        java.util.HashMap hashMap = new java.util.HashMap();
        C1.b item3 = C1.b.ColumnServerAddress;
        String text3 = item3.getKey();
        d1.d$b item4 = d1.d$b.ColumnCompany;
        String text4 = item4.getKey();
        String text5 = item3.getKey();
        d1.d$b item5 = d1.d$b.ColumnDomain;
        String text6 = item5.getKey();
        C1.b item6 = C1.b.ColumnBlockedAds;
        String text7 = item6.getKey();
        d1.d$b item7 = d1.d$b.ColumnSumBlockedAds;
        String text8 = item7.getKey();
        C1.b item8 = C1.b.ColumnBlockedTrackers;
        String text9 = item8.getKey();
        d1.d$b item9 = d1.d$b.ColumnSumBlockedTrackers;
        String text10 = item9.getKey();
        C1.b item10 = C1.b.ColumnTotalRequests;
        String text11 = item10.getKey();
        d1.d$b item11 = d1.d$b.ColumnSumTotalRequests;
        String text12 = item11.getKey();
        C1.b item12 = C1.b.TableName;
        String text13 = item12.getKey();
        String text14 = item4.getKey();
        C1.b item13 = C1.b.ColumnAverageTime;
        String text15 = item13.getKey();
        long value3 = item.c();
        long value4 = item.e();
        String text16 = item5.getKey();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("\n            SELECT\n                GET_COMPANY_ID(");
        stringBuilder2.append(text3);
        stringBuilder2.append(") as ");
        stringBuilder2.append(text4);
        stringBuilder2.append(",\n                GET_COMPANY_DOMAIN(");
        stringBuilder2.append(text5);
        stringBuilder2.append(") as ");
        stringBuilder2.append(text6);
        stringBuilder2.append(",\n                SUM(");
        stringBuilder2.append(text7);
        stringBuilder2.append(") AS ");
        stringBuilder2.append(text8);
        stringBuilder2.append(",\n                SUM(");
        stringBuilder2.append(text9);
        stringBuilder2.append(") AS ");
        stringBuilder2.append(text10);
        stringBuilder2.append(",\n                SUM(");
        stringBuilder2.append(text11);
        stringBuilder2.append(") AS ");
        stringBuilder2.append(text12);
        stringBuilder2.append("\n            FROM ");
        stringBuilder2.append(text13);
        stringBuilder2.append("\n            WHERE ");
        stringBuilder2.append(text14);
        stringBuilder2.append(" = \'");
        stringBuilder2.append(text);
        stringBuilder2.append("\' AND ");
        stringBuilder2.append(text15);
        stringBuilder2.append(" BETWEEN ");
        stringBuilder2.append(value3);
        stringBuilder2.append(" and ");
        stringBuilder2.append(value4);
        stringBuilder2.append("\n            GROUP BY ");
        stringBuilder2.append(text16);
        stringBuilder2.append("\n        ");
        String text17 = stringBuilder2.toString();
        String text18 = N8.o.g(text17);
        kotlin.jvm.functions.Function2 function2 = this.a;
        d1.d$c item14 = new d1.d$c(hashMap, text18);
        function2.invoke((Object) text18, (Object) item14);
        long value5 = item.c();
        long value6 = item.e();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Request \'get domains statistics for company ");
        stringBuilder3.append(text);
        stringBuilder3.append(" from ");
        stringBuilder3.append(value5);
        stringBuilder3.append(" to ");
        stringBuilder3.append(value6);
        stringBuilder3.append(" for period ");
        stringBuilder3.append((Object) item);
        stringBuilder3.append("\' finished");
        String text19 = stringBuilder3.toString();
        item2.debug(text19);
        return hashMap;
    }
}
