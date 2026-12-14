package d1;

/** ApplicationStatisticsAssistant.kt */
public final class c {
    public static final d1.c$a c;
    public static final C3.n d;
    public final W2.c a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        d1.c$a item = new d1.c$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = d1.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public c(W2.c appsAndCompaniesStatisticsAssistant, kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.g((Object) appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        kotlin.jvm.internal.p.g((Object) databaseRowAccess, "databaseRowAccess");
        this.a = appsAndCompaniesStatisticsAssistant;
        this.b = databaseRowAccess;
    }

    public static final W2.c a(d1.c item) {
        return item.a;
    }

    public static final C3.n b() {
        return d1.c.d;
    }

    public final String c(L5.l item, String text) {
        d1.c$b item2 = d1.c$b.ColumnCompanyId;
        String text2 = item2.getKey();
        C1.b item3 = C1.b.ColumnBytesSent;
        String text3 = item3.getKey();
        C1.b item4 = C1.b.ColumnBytesReceived;
        String text4 = item4.getKey();
        C1.b item5 = C1.b.ColumnBytesSaved;
        String text5 = item5.getKey();
        C1.b item6 = C1.b.ColumnBlockedAds;
        String text6 = item6.getKey();
        C1.b item7 = C1.b.ColumnBlockedTrackers;
        String text7 = item7.getKey();
        C1.b item8 = C1.b.ColumnTotalRequests;
        String text8 = item8.getKey();
        C1.b item9 = C1.b.ColumnAverageTime;
        String text9 = item9.getKey();
        C1.b item10 = C1.b.ColumnNetworkType;
        String text10 = item10.getKey();
        C1.b item11 = C1.b.ColumnPackageName;
        String text11 = item11.getKey();
        C1.b item12 = C1.b.TableName;
        String text12 = item12.getKey();
        String text13 = item11.getKey();
        String text14 = item9.getKey();
        long value = item.c();
        long value2 = item.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            SELECT\n                GET_COMPANY_ID(server_address) AS ");
        stringBuilder.append(text2);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text3);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text4);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text5);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text6);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text7);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text8);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text9);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text10);
        stringBuilder.append(",\n                ");
        stringBuilder.append(text11);
        stringBuilder.append("\n            FROM ");
        stringBuilder.append(text12);
        stringBuilder.append("\n            WHERE ");
        stringBuilder.append(text13);
        stringBuilder.append(" = \'");
        stringBuilder.append(text);
        stringBuilder.append("\'\n            AND ");
        stringBuilder.append(text14);
        stringBuilder.append(" BETWEEN ");
        stringBuilder.append(value);
        stringBuilder.append(" AND ");
        stringBuilder.append(value2);
        stringBuilder.append("\n        ");
        return stringBuilder.toString();
    }

    public final c1.d d(L5.l item, String text) {
        kotlin.jvm.internal.p.g((Object) item, "timeRangeUnit");
        kotlin.jvm.internal.p.g((Object) text, "packageName");
        C3.n item2 = d1.c.d;
        long value = item.c();
        long value2 = item.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get application statistics for app ");
        stringBuilder.append(text);
        stringBuilder.append(" from ");
        stringBuilder.append(value);
        stringBuilder.append(" to ");
        stringBuilder.append(value2);
        stringBuilder.append(" for range ");
        stringBuilder.append((Object) item);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item2.debug(text2);
        kotlin.jvm.internal.F item3 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item4 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item5 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item6 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item7 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item8 = new kotlin.jvm.internal.F();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap hashMap = new java.util.HashMap();
        kotlin.jvm.internal.F item9 = new kotlin.jvm.internal.F();
        long value3 = System.currentTimeMillis();
        item9.e = value3;
        String text3 = this.c(item, text);
        kotlin.jvm.functions.Function2 function2 = this.b;
        d1.c$c item10 = new d1.c$c(item3, item4, item5, item6, item7, item8, arrayList, arrayList2, item9, this, hashMap);
        function2.invoke((Object) text3, (Object) item10);
        long value4 = item6.e;
        long value5 = item7.e;
        long value6 = item8.e;
        c1.j item11 = new c1.j(value4, value5, value6);
        long value7 = item5.e;
        long value8 = item3.e;
        long value9 = item4.e;
        c1.j item12 = new c1.j(value7, value8, value9);
        long value10 = item9.e;
        c1.d item13 = new c1.d(text, item11, (java.util.List) arrayList, item12, (java.util.List) arrayList2, (java.util.Map) hashMap, value10);
        return item13;
    }
}
