package L0;

/** PromotionManagerImpl.kt */
public final class c implements L0.b {
    public static final L0.c$a i;
    public static final F2.n j;
    public static final m2.b$a k;
    public final s1.h a;
    public final U0.a b;
    public final s1.a c;
    public final B4.f d;
    public final L0.a e;
    public final T2.a f;
    public final a3.c g;
    public final m2.a h;

    static {
        L0.c$a item = new L0.c$a((kotlin.jvm.internal.h) null);
        i = item;
        F2.q item2 = F2.q.a;
        Class type = L0.c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        j = item3;
        m2.b$a item4 = new m2.b$a(600000L);
        k = item4;
    }

    public c(s1.h links, U0.a settingsManager, s1.a configurations, B4.f localization, L0.a campaignFactory, T2.a httpClient, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) links, "links");
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) localization, "localization");
        kotlin.jvm.internal.p.f((Object) campaignFactory, "campaignFactory");
        kotlin.jvm.internal.p.f((Object) httpClient, "httpClient");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = links;
        this.b = settingsManager;
        this.c = configurations;
        this.d = localization;
        this.e = campaignFactory;
        this.f = httpClient;
        this.g = jsonSerializer;
        m2.b$a item = L0.c.k;
        L0.c$b item2 = new L0.c$b(this);
        m2.a item3 = new m2.a((m2.b) item, true, false, (B6.a) item2, 4, (kotlin.jvm.internal.h) null);
        this.h = item3;
    }

    public static final s1.a a(L0.c item) {
        return item.c;
    }

    public static final F2.n b() {
        return L0.c.j;
    }

    public static final s1.h c(L0.c item) {
        return item.a;
    }

    public static final U0.a d(L0.c item) {
        return item.b;
    }

    public static final M0.b e(L0.c item) {
        return item.f();
    }

    public final M0.b f() {
        B4.f item = this.d;
        B4.e item2 = item.a();
        String text = item2.c();
        F2.n item3 = L0.c.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Let\'s request the active promotion campaign for the \'");
        stringBuilder.append(text);
        stringBuilder.append("\' locale");
        String text2 = stringBuilder.toString();
        item3.info(text2);
        T2.a item4 = this.f;
        s1.h item5 = this.a;
        String text3 = item5.i();
        L0.c$c item6 = new L0.c$c(this, text);
        T2.l item7 = item4.d(text3, (kotlin.jvm.functions.Function1) item6);
        int value = item7.c();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("The promotion request is answered with the response code ");
        stringBuilder2.append(value);
        String text4 = stringBuilder2.toString();
        item3.info(text4);
        int value2 = item7.c();
        if (value2 == 200) {
            M0.b$a item8 = M0.b.a;
            a3.c item9 = this.g;
            Object object = T2.m.a(item7, (a3.a) item8, item9);
            M0.b item10 = (M0.b) object;
            boolean flag = item10 instanceof M0.b$c;
            if (!flag) {
                return item10;
            }
            M0.b$c item11 = (M0.b$c) item10;
            String text5 = item11.a();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("The promotion campaign \'");
            stringBuilder3.append(text5);
            stringBuilder3.append("\' is received");
            String text6 = stringBuilder3.toString();
            item3.info(text6);
            return item10;
        }
        if (value2 == 204) {
            M0.b$b item12 = M0.b$b.b;
            return item12;
        }
        return null;
    }
}
