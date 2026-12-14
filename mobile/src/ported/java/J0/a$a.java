package J0;

/** PeriodicUpdateJobFactory.kt */
public final class a$a {
    public static final J0.a$a$a d;
    public final a1.a a;
    public final G0.c b;
    public final y2.j c;

    static {
        J0.a$a$a item = new J0.a$a$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public a$a(a1.a settingsManager, G0.c notificationManager, y2.j notificationIntentFactory) {
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.g((Object) notificationIntentFactory, "notificationIntentFactory");
        this.a = settingsManager;
        this.b = notificationManager;
        this.c = notificationIntentFactory;
    }

    public static final String a(J0.a$a item, android.content.Context context, String text) {
        return item.d(context, text);
    }

    public static final y2.j b(J0.a$a item) {
        return item.c;
    }

    public static final a1.a c(J0.a$a item) {
        return item.a;
    }

    public final String d(android.content.Context context, String text) {
        if (text != null) {
            int value = e.l.ng;
            Object[] array = new Object[] {text};
            String text2 = context.getString(value, array);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        int value2 = e.l.mg;
        String text3 = context.getString(value2);
        kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
        return text3;
    }

    public final kotlin.jvm.functions.Function2 e(String text) {
        J0.a$a$b item = new J0.a$a$b(this, text);
        return item;
    }

    public final void f(String version) {
        kotlin.jvm.internal.p.g((Object) version, "version");
        a1.a item = this.a;
        String text = item.I();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) version);
        if (flag) {
            a1.a item2 = this.a;
            item2.Y4(true);
            G0.c item3 = this.b;
            G0.a item4 = G0.a.ApplicationUpdate;
            G0.c$e item5 = G0.c$e.b;
            kotlin.jvm.functions.Function2 function2 = this.e(version);
            S4.f$a.c((S4.f) item3, (S4.c) item4, (S4.e) item5, function2, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
            return;
        }
        a1.a item6 = this.a;
        item6.v6(0);
        a1.a item7 = this.a;
        item7.p(version);
        a1.a item8 = this.a;
        item8.Y4(true);
        G0.c item9 = this.b;
        G0.a item10 = G0.a.ApplicationUpdate;
        G0.c$e item11 = G0.c$e.b;
        kotlin.jvm.functions.Function2 function22 = this.e(version);
        S4.f$a.c((S4.f) item9, (S4.c) item10, (S4.e) item11, function22, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
    }
}
