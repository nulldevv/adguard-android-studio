package d1;

/** SubdomainStatisticsAssistant.kt */
public final class j {
    public static final d1.j$a b;
    public static final C3.n c;
    public final kotlin.jvm.functions.Function2 a;

    static {
        d1.j$a item = new d1.j$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = d1.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        c = item3;
    }

    public j(kotlin.jvm.functions.Function2 databaseRowAccess) {
        kotlin.jvm.internal.p.g((Object) databaseRowAccess, "databaseRowAccess");
        this.a = databaseRowAccess;
    }

    public static final C3.n a() {
        return d1.j.c;
    }

    public final String b(L5.l item, String text) {
        C1.b item2 = C1.b.TableName;
        String text2 = item2.getKey();
        C1.b item3 = C1.b.ColumnServerAddress;
        String text3 = item3.getKey();
        C1.b item4 = C1.b.ColumnAverageTime;
        String text4 = item4.getKey();
        long value = item.c();
        long value2 = item.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            SELECT * FROM ");
        stringBuilder.append(text2);
        stringBuilder.append("\n            WHERE ");
        stringBuilder.append(text3);
        stringBuilder.append(" = \'");
        stringBuilder.append(text);
        stringBuilder.append("\'\n            AND ");
        stringBuilder.append(text4);
        stringBuilder.append(" BETWEEN ");
        stringBuilder.append(value);
        stringBuilder.append(" AND ");
        stringBuilder.append(value2);
        stringBuilder.append("\n        ");
        String text5 = stringBuilder.toString();
        return N8.o.g(text5);
    }

    public final c1.q c(L5.l item, String text) {
        kotlin.jvm.internal.p.g((Object) item, "period");
        kotlin.jvm.internal.p.g((Object) text, "subdomain");
        C3.n item2 = d1.j.c;
        long value = item.c();
        long value2 = item.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'get statistics for subdomain ");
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
        String text3 = this.b(item, text);
        kotlin.jvm.internal.F item3 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item4 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item5 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item6 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item7 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item8 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item9 = new kotlin.jvm.internal.F();
        long value3 = System.currentTimeMillis();
        item9.e = value3;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.HashMap hashMap = new java.util.HashMap();
        kotlin.jvm.functions.Function2 function2 = this.a;
        d1.j$b item10 = new d1.j$b(item3, item4, item5, item6, item7, item8, item9, arrayList, arrayList2, hashMap);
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
        c1.q item13 = new c1.q(item11, (java.util.List) arrayList, item12, (java.util.List) arrayList2, (java.util.Map) hashMap, value10);
        return item13;
    }
}
