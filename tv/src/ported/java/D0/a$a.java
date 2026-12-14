package D0;

/** PeriodicUpdateJobFactory.kt */
public final class a$a {
    public static final D0.a$a$a d;
    public final U0.a a;
    public final B0.c b;
    public final Q1.h c;

    static {
        D0.a$a$a item = new D0.a$a$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public a$a(U0.a settingsManager, B0.c notificationManager, Q1.h notificationIntentFactory) {
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.f((Object) notificationIntentFactory, "notificationIntentFactory");
        this.a = settingsManager;
        this.b = notificationManager;
        this.c = notificationIntentFactory;
    }

    public static final String a(D0.a$a item, android.content.Context context, String text) {
        return item.d(context, text);
    }

    public static final Q1.h b(D0.a$a item) {
        return item.c;
    }

    public static final U0.a c(D0.a$a item) {
        return item.a;
    }

    public final String d(android.content.Context context, String text) {
        if (text != null) {
            int value = e.j.m1;
            Object[] array = new Object[] {text};
            String text2 = context.getString(value, array);
            kotlin.jvm.internal.p.e((Object) text2, "getString(...)");
            return text2;
        }
        int value2 = e.j.l1;
        String text3 = context.getString(value2);
        kotlin.jvm.internal.p.e((Object) text3, "getString(...)");
        return text3;
    }

    public final kotlin.jvm.functions.Function2 e(String text) {
        D0.a$a$b item = new D0.a$a$b(this, text);
        return item;
    }

    public final void f(String version) {
        kotlin.jvm.internal.p.f((Object) version, "version");
        U0.a item = this.a;
        String text = item.k();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) version);
        if (flag) {
            U0.a item2 = this.a;
            item2.C0(true);
            B0.c item3 = this.b;
            B0.a item4 = B0.a.ApplicationUpdate;
            B0.c$e item5 = B0.c$e.b;
            kotlin.jvm.functions.Function2 function2 = this.e(version);
            P3.f$a.c((P3.f) item3, (P3.c) item4, (P3.e) item5, function2, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
            return;
        }
        U0.a item6 = this.a;
        item6.S0(0);
        U0.a item7 = this.a;
        item7.h(version);
        U0.a item8 = this.a;
        item8.C0(true);
        B0.c item9 = this.b;
        B0.a item10 = B0.a.ApplicationUpdate;
        B0.c$e item11 = B0.c$e.b;
        kotlin.jvm.functions.Function2 function22 = this.e(version);
        P3.f$a.c((P3.f) item9, (P3.c) item10, (P3.e) item11, function22, (kotlin.jvm.functions.Function2) null, 8, (Object) null);
    }
}
