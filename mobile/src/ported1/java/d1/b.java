package d1;

/** AggregatedCompaniesStatisticsAssistant.kt */
public final class b {
    public static final d1.b$a c;
    public static final C3.n d;
    public final W2.c a;
    public final kotlin.jvm.functions.Function2 b;

    static {
        d1.b$a item = new d1.b$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = d1.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public b(W2.c appsAndCompaniesStatisticsAssistant, kotlin.jvm.functions.Function2 databaseCursorAccess) {
        kotlin.jvm.internal.p.g((Object) appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        kotlin.jvm.internal.p.g((Object) databaseCursorAccess, "databaseCursorAccess");
        this.a = appsAndCompaniesStatisticsAssistant;
        this.b = databaseCursorAccess;
    }

    public static final e7.n a(d1.b item, h4.e item2) {
        return item.d(item2);
    }

    public static final C3.n b() {
        return d1.b.d;
    }

    public final String c(L5.l item, String text) {
        C1.b item2 = C1.b.ColumnAverageTime;
        String text2 = item2.getKey();
        long value = item.c();
        long value2 = item.e();
        d1.b$b item3 = d1.b$b.ColumnCompany;
        String text3 = item3.getKey();
        String text4 = item3.getKey();
        if (text == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("WHERE ");
            stringBuilder.append(text2);
            stringBuilder.append(" BETWEEN ");
            stringBuilder.append(value);
            stringBuilder.append(" AND ");
            stringBuilder.append(value2);
            stringBuilder.append(" AND ");
            stringBuilder.append(text3);
            stringBuilder.append(" IS NOT NULL AND ");
            stringBuilder.append(text4);
            stringBuilder.append(" != \'\'");
            stringBuilder.append("");
            String text5 = stringBuilder.toString();
            C1.b item4 = C1.b.ColumnServerAddress;
            String text6 = item4.getKey();
            String text7 = item3.getKey();
            C1.b item5 = C1.b.ColumnBlockedAds;
            String text8 = item5.getKey();
            d1.b$b item6 = d1.b$b.ColumnBlockedAds;
            String text9 = item6.getKey();
            C1.b item7 = C1.b.ColumnBlockedTrackers;
            String text10 = item7.getKey();
            d1.b$b item8 = d1.b$b.ColumnBlockedTrackers;
            String text11 = item8.getKey();
            C1.b item9 = C1.b.ColumnTotalRequests;
            String text12 = item9.getKey();
            d1.b$b item10 = d1.b$b.ColumnTotalRequests;
            String text13 = item10.getKey();
            C1.b item11 = C1.b.TableName;
            String text14 = item11.getKey();
            String text15 = item3.getKey();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("\n            SELECT\n                GET_COMPANY_ID(");
            stringBuilder2.append(text6);
            stringBuilder2.append(") as ");
            stringBuilder2.append(text7);
            stringBuilder2.append(",\n                SUM(");
            stringBuilder2.append(text8);
            stringBuilder2.append(") as ");
            stringBuilder2.append(text9);
            stringBuilder2.append(",\n                SUM(");
            stringBuilder2.append(text10);
            stringBuilder2.append(") as ");
            stringBuilder2.append(text11);
            stringBuilder2.append(",\n                SUM(");
            stringBuilder2.append(text12);
            stringBuilder2.append(") as ");
            stringBuilder2.append(text13);
            stringBuilder2.append("\n              FROM ");
            stringBuilder2.append(text14);
            stringBuilder2.append("\n              ");
            stringBuilder2.append(text5);
            stringBuilder2.append("\n              GROUP BY ");
            stringBuilder2.append(text15);
            stringBuilder2.append("\n        ");
            String text16 = stringBuilder2.toString();
            return N8.o.g(text16);
        }
        C1.b item12 = C1.b.ColumnPackageName;
        String text17 = item12.getKey();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("\nAND ");
        stringBuilder3.append(text17);
        stringBuilder3.append(" = \'");
        stringBuilder3.append(text);
        stringBuilder3.append("\'");
        String text18 = stringBuilder3.toString();
        if (text18 != null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("WHERE ");
            stringBuilder4.append(text2);
            stringBuilder4.append(" BETWEEN ");
            stringBuilder4.append(value);
            stringBuilder4.append(" AND ");
            stringBuilder4.append(value2);
            stringBuilder4.append(" AND ");
            stringBuilder4.append(text3);
            stringBuilder4.append(" IS NOT NULL AND ");
            stringBuilder4.append(text4);
            stringBuilder4.append(" != \'\'");
            stringBuilder4.append(text18);
            String text19 = stringBuilder4.toString();
            C1.b item13 = C1.b.ColumnServerAddress;
            String text20 = item13.getKey();
            String text21 = item3.getKey();
            C1.b item14 = C1.b.ColumnBlockedAds;
            String text22 = item14.getKey();
            d1.b$b item15 = d1.b$b.ColumnBlockedAds;
            String text23 = item15.getKey();
            C1.b item16 = C1.b.ColumnBlockedTrackers;
            String text24 = item16.getKey();
            d1.b$b item17 = d1.b$b.ColumnBlockedTrackers;
            String text25 = item17.getKey();
            C1.b item18 = C1.b.ColumnTotalRequests;
            String text26 = item18.getKey();
            d1.b$b item19 = d1.b$b.ColumnTotalRequests;
            String text27 = item19.getKey();
            C1.b item20 = C1.b.TableName;
            String text28 = item20.getKey();
            String text29 = item3.getKey();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("\n            SELECT\n                GET_COMPANY_ID(");
            stringBuilder5.append(text20);
            stringBuilder5.append(") as ");
            stringBuilder5.append(text21);
            stringBuilder5.append(",\n                SUM(");
            stringBuilder5.append(text22);
            stringBuilder5.append(") as ");
            stringBuilder5.append(text23);
            stringBuilder5.append(",\n                SUM(");
            stringBuilder5.append(text24);
            stringBuilder5.append(") as ");
            stringBuilder5.append(text25);
            stringBuilder5.append(",\n                SUM(");
            stringBuilder5.append(text26);
            stringBuilder5.append(") as ");
            stringBuilder5.append(text27);
            stringBuilder5.append("\n              FROM ");
            stringBuilder5.append(text28);
            stringBuilder5.append("\n              ");
            stringBuilder5.append(text19);
            stringBuilder5.append("\n              GROUP BY ");
            stringBuilder5.append(text29);
            stringBuilder5.append("\n        ");
            String text30 = stringBuilder5.toString();
            return N8.o.g(text30);
        }
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("WHERE ");
        stringBuilder6.append(text2);
        stringBuilder6.append(" BETWEEN ");
        stringBuilder6.append(value);
        stringBuilder6.append(" AND ");
        stringBuilder6.append(value2);
        stringBuilder6.append(" AND ");
        stringBuilder6.append(text3);
        stringBuilder6.append(" IS NOT NULL AND ");
        stringBuilder6.append(text4);
        stringBuilder6.append(" != \'\'");
        stringBuilder6.append("");
        String text31 = stringBuilder6.toString();
        C1.b item21 = C1.b.ColumnServerAddress;
        String text32 = item21.getKey();
        String text33 = item3.getKey();
        C1.b item22 = C1.b.ColumnBlockedAds;
        String text34 = item22.getKey();
        d1.b$b item23 = d1.b$b.ColumnBlockedAds;
        String text35 = item23.getKey();
        C1.b item24 = C1.b.ColumnBlockedTrackers;
        String text36 = item24.getKey();
        d1.b$b item25 = d1.b$b.ColumnBlockedTrackers;
        String text37 = item25.getKey();
        C1.b item26 = C1.b.ColumnTotalRequests;
        String text38 = item26.getKey();
        d1.b$b item27 = d1.b$b.ColumnTotalRequests;
        String text39 = item27.getKey();
        C1.b item28 = C1.b.TableName;
        String text40 = item28.getKey();
        String text41 = item3.getKey();
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("\n            SELECT\n                GET_COMPANY_ID(");
        stringBuilder7.append(text32);
        stringBuilder7.append(") as ");
        stringBuilder7.append(text33);
        stringBuilder7.append(",\n                SUM(");
        stringBuilder7.append(text34);
        stringBuilder7.append(") as ");
        stringBuilder7.append(text35);
        stringBuilder7.append(",\n                SUM(");
        stringBuilder7.append(text36);
        stringBuilder7.append(") as ");
        stringBuilder7.append(text37);
        stringBuilder7.append(",\n                SUM(");
        stringBuilder7.append(text38);
        stringBuilder7.append(") as ");
        stringBuilder7.append(text39);
        stringBuilder7.append("\n              FROM ");
        stringBuilder7.append(text40);
        stringBuilder7.append("\n              ");
        stringBuilder7.append(text31);
        stringBuilder7.append("\n              GROUP BY ");
        stringBuilder7.append(text41);
        stringBuilder7.append("\n        ");
        String text42 = stringBuilder7.toString();
        return N8.o.g(text42);
    }

    public final e7.n d(h4.e item) {
        d1.b$b item2 = d1.b$b.ColumnCompany;
        String text = item2.getKey();
        String text2 = item.d(text);
        if (text2 != null) {
            W2.c item3 = this.a;
            t1.c item4 = item3.e(text2);
            d1.b$b item5 = d1.b$b.ColumnBlockedAds;
            String text3 = item5.getKey();
            Long item6 = item.a(text3);
            if (item6 == null) {
                d1.b$b item7 = d1.b$b.ColumnBlockedTrackers;
                String text4 = item7.getKey();
                Long item8 = item.a(text4);
                if (item8 == null) {
                    d1.b$b item9 = d1.b$b.ColumnTotalRequests;
                    String text5 = item9.getKey();
                    Long item10 = item.a(text5);
                    if (item10 == null) {
                        if (item4 != null) {
                            String text6 = item4.e();
                            String text7 = item4.e();
                            String text8 = item4.c();
                            String text9 = item4.f();
                            c1.b item11 = new c1.b(text7, text8, text9, 0L, 0L, 0L);
                            item11.g(0L, 0L, 0L);
                            return e7.t.a((Object) text6, (Object) item11);
                        }
                        c1.b item12 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                        item12.g(0L, 0L, 0L);
                        e7.n item13 = e7.t.a((Object) text2, (Object) item12);
                        return item13;
                    }
                    long value = item10.longValue();
                    if (item4 != null) {
                        String text10 = item4.e();
                        String text11 = item4.e();
                        String text12 = item4.c();
                        String text13 = item4.f();
                        c1.b item14 = new c1.b(text11, text12, text13, 0L, 0L, 0L);
                        item14.g(0L, 0L, value);
                        return e7.t.a((Object) text10, (Object) item14);
                    }
                    c1.b item15 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                    item15.g(0L, 0L, value);
                    e7.n item16 = e7.t.a((Object) text2, (Object) item15);
                    return item16;
                }
                long value2 = item8.longValue();
                d1.b$b item17 = d1.b$b.ColumnTotalRequests;
                String text14 = item17.getKey();
                Long item18 = item.a(text14);
                if (item18 == null) {
                    if (item4 != null) {
                        String text15 = item4.e();
                        String text16 = item4.e();
                        String text17 = item4.c();
                        String text18 = item4.f();
                        c1.b item19 = new c1.b(text16, text17, text18, 0L, 0L, 0L);
                        item19.g(0L, value2, 0L);
                        return e7.t.a((Object) text15, (Object) item19);
                    }
                    c1.b item20 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                    item20.g(0L, value2, 0L);
                    e7.n item21 = e7.t.a((Object) text2, (Object) item20);
                    return item21;
                }
                long value3 = item18.longValue();
                if (item4 != null) {
                    String text19 = item4.e();
                    String text20 = item4.e();
                    String text21 = item4.c();
                    String text22 = item4.f();
                    c1.b item22 = new c1.b(text20, text21, text22, 0L, 0L, 0L);
                    item22.g(0L, value2, value3);
                    return e7.t.a((Object) text19, (Object) item22);
                }
                c1.b item23 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                item23.g(0L, value2, value3);
                e7.n item24 = e7.t.a((Object) text2, (Object) item23);
                return item24;
            }
            long value4 = item6.longValue();
            d1.b$b item25 = d1.b$b.ColumnBlockedTrackers;
            String text23 = item25.getKey();
            Long item26 = item.a(text23);
            if (item26 == null) {
                d1.b$b item27 = d1.b$b.ColumnTotalRequests;
                String text24 = item27.getKey();
                Long item28 = item.a(text24);
                if (item28 == null) {
                    if (item4 != null) {
                        String text25 = item4.e();
                        String text26 = item4.e();
                        String text27 = item4.c();
                        String text28 = item4.f();
                        c1.b item29 = new c1.b(text26, text27, text28, 0L, 0L, 0L);
                        item29.g(value4, 0L, 0L);
                        return e7.t.a((Object) text25, (Object) item29);
                    }
                    c1.b item30 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                    item30.g(value4, 0L, 0L);
                    e7.n item31 = e7.t.a((Object) text2, (Object) item30);
                    return item31;
                }
                long value5 = item28.longValue();
                if (item4 != null) {
                    String text29 = item4.e();
                    String text30 = item4.e();
                    String text31 = item4.c();
                    String text32 = item4.f();
                    c1.b item32 = new c1.b(text30, text31, text32, 0L, 0L, 0L);
                    item32.g(value4, 0L, value5);
                    return e7.t.a((Object) text29, (Object) item32);
                }
                c1.b item33 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                item33.g(value4, 0L, value5);
                e7.n item34 = e7.t.a((Object) text2, (Object) item33);
                return item34;
            }
            long value6 = item26.longValue();
            d1.b$b item35 = d1.b$b.ColumnTotalRequests;
            String text33 = item35.getKey();
            Long item36 = item.a(text33);
            if (item36 == null) {
                if (item4 != null) {
                    String text34 = item4.e();
                    String text35 = item4.e();
                    String text36 = item4.c();
                    String text37 = item4.f();
                    c1.b item37 = new c1.b(text35, text36, text37, 0L, 0L, 0L);
                    item37.g(value4, value6, 0L);
                    return e7.t.a((Object) text34, (Object) item37);
                }
                c1.b item38 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
                item38.g(value4, value6, 0L);
                e7.n item39 = e7.t.a((Object) text2, (Object) item38);
                return item39;
            }
            long value7 = item36.longValue();
            if (item4 != null) {
                String text38 = item4.e();
                String text39 = item4.e();
                String text40 = item4.c();
                String text41 = item4.f();
                c1.b item40 = new c1.b(text39, text40, text41, 0L, 0L, 0L);
                item40.g(value4, value6, value7);
                return e7.t.a((Object) text38, (Object) item40);
            }
            c1.b item41 = new c1.b(text2, text2, text2, 0L, 0L, 0L);
            item41.g(value4, value6, value7);
            e7.n item42 = e7.t.a((Object) text2, (Object) item41);
            return item42;
        }
        return null;
    }

    public final java.util.List e(L5.l period, String text) {
        kotlin.jvm.internal.p.g((Object) period, "period");
        C3.n item = d1.b.d;
        long value = period.c();
        long value2 = period.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get aggregated companies statistics for app ");
        stringBuilder.append(text);
        stringBuilder.append(" from ");
        stringBuilder.append(value);
        stringBuilder.append(" to ");
        stringBuilder.append(value2);
        stringBuilder.append(" for range ");
        stringBuilder.append((Object) period);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        java.util.HashMap hashMap = new java.util.HashMap();
        String text3 = this.c(period, text);
        kotlin.jvm.functions.Function2 function2 = this.b;
        d1.b$c item2 = new d1.b$c(this, hashMap);
        function2.invoke((Object) text3, (Object) item2);
        java.util.Collection collection = hashMap.values();
        kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
        return f7.q.Z0((Iterable) collection);
    }
}
