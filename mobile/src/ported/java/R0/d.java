package R0;

/** PromotionManagerImpl.kt */
public final class d implements R0.c {
    public static final R0.d$a i;
    public static final C3.n j;
    public static final j3.b$a k;
    public final D1.h a;
    public final a1.a b;
    public final D1.a c;
    public final F5.f d;
    public final R0.b e;
    public final Q3.a f;
    public final X3.c g;
    public final j3.a h;

    static {
        R0.d$a item = new R0.d$a((kotlin.jvm.internal.h) null);
        i = item;
        C3.q item2 = C3.q.a;
        Class type = R0.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        j = item3;
        j3.b$a item4 = new j3.b$a(600000L);
        k = item4;
    }

    public d(D1.h links, a1.a settingsManager, D1.a configurations, F5.f localization, R0.b campaignFactory, Q3.a httpClient, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        kotlin.jvm.internal.p.g((Object) campaignFactory, "campaignFactory");
        kotlin.jvm.internal.p.g((Object) httpClient, "httpClient");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = links;
        this.b = settingsManager;
        this.c = configurations;
        this.d = localization;
        this.e = campaignFactory;
        this.f = httpClient;
        this.g = jsonSerializer;
        j3.b$a item = R0.d.k;
        R0.d$b item2 = new R0.d$b(this);
        j3.a item3 = new j3.a((j3.b) item, true, false, (t7.a) item2, 4, (kotlin.jvm.internal.h) null);
        this.h = item3;
    }

    public static final D1.a b(R0.d item) {
        return item.c;
    }

    public static final C3.n c() {
        return R0.d.j;
    }

    public static final D1.h d(R0.d item) {
        return item.a;
    }

    public static final a1.a e(R0.d item) {
        return item.b;
    }

    public static final S0.b f(R0.d item) {
        return item.g();
    }

    public R0.a a() {
        R0.b item = this.e;
        j3.a item2 = this.h;
        Object object = item2.b();
        S0.b item3 = (S0.b) object;
        java.util.Date date = new java.util.Date();
        return item.b(item3, date);
    }

    public final S0.b g() {
        F5.f item = this.d;
        F5.e item2 = item.a();
        String text = item2.c();
        C3.n item3 = R0.d.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Let\'s request the active promotion campaign for the \'");
        stringBuilder.append(text);
        stringBuilder.append("\' locale");
        String text2 = stringBuilder.toString();
        item3.info(text2);
        Q3.a item4 = this.f;
        D1.h item5 = this.a;
        String text3 = item5.o();
        R0.d$c item6 = new R0.d$c(this, text);
        Q3.l item7 = item4.d(text3, (kotlin.jvm.functions.Function1) item6);
        int value = item7.c();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("The promotion request is answered with the response code ");
        stringBuilder2.append(value);
        String text4 = stringBuilder2.toString();
        item3.info(text4);
        int value2 = item7.c();
        if (value2 == 200) {
            S0.b$a item8 = S0.b.a;
            X3.c item9 = this.g;
            Object object = Q3.m.a(item7, (X3.a) item8, item9);
            S0.b item10 = (S0.b) object;
            boolean flag = item10 instanceof S0.b$c;
            if (!flag) {
                return item10;
            }
            S0.b$c item11 = (S0.b$c) item10;
            String text5 = item11.d();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("The promotion campaign \'");
            stringBuilder3.append(text5);
            stringBuilder3.append("\' is received");
            String text6 = stringBuilder3.toString();
            item3.info(text6);
            return item10;
        }
        if (value2 == 204) {
            S0.b$b item12 = S0.b$b.b;
            return item12;
        }
        return null;
    }
}
