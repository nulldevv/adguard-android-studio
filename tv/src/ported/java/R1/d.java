package R1;

/** NotificationSupportSymbiote.kt */
public final class d extends Q3.a {
    public static final R1.d$a c;
    public static final F2.a d;
    public final B0.c a;
    public final F.x b;

    static {
        R1.d$a item = new R1.d$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = R1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        d = item4;
    }

    public d(B0.c notificationManager, F.x firewallManager) {
        super();
        kotlin.jvm.internal.p.f((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.f((Object) firewallManager, "firewallManager");
        this.a = notificationManager;
        this.b = firewallManager;
    }

    public void b(Q3.d activity, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        if (intent == null) {
            return;
        }
        int value = intent.getIntExtra("notification_cancelled_extra", -1);
        Integer integer = Integer.valueOf(value);
        int value2 = ((Number) integer).intValue();
        if (value2 == -1) {
            if (0 == 0) {
                return;
            }
            int value3 = ((Integer) 0).intValue();
            F2.a item = R1.d.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
            stringBuilder.append(value3);
            String text = stringBuilder.toString();
            item.debug(text);
            B0.c item2 = this.a;
            ((P3.b) item2).v(value3);
            F.x item3 = this.b;
            item3.I1(value3);
            return;
        }
        if (integer == null) {
            return;
        }
        int value4 = integer.intValue();
        F2.a item4 = R1.d.d;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
        stringBuilder2.append(value4);
        String text2 = stringBuilder2.toString();
        item4.debug(text2);
        B0.c item5 = this.a;
        ((P3.b) item5).v(value4);
        F.x item6 = this.b;
        item6.I1(value4);
    }

    public Q3.a$b e(Q3.d activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        android.content.Intent intent = ((android.app.Activity) activity).getIntent();
        int value = intent.getIntExtra("notification_cancelled_extra", -1);
        Integer integer = Integer.valueOf(value);
        int value2 = ((Number) integer).intValue();
        if (value2 == -1) {
            if (0 == 0) {
                Q3.a$b$b item = Q3.a$b$b.a;
                return item;
            }
            int value3 = ((Integer) 0).intValue();
            F2.a item2 = R1.d.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
            stringBuilder.append(value3);
            String text = stringBuilder.toString();
            item2.debug(text);
            B0.c item3 = this.a;
            ((P3.b) item3).v(value3);
            F.x item4 = this.b;
            item4.I1(value3);
            Q3.a$b$b item5 = Q3.a$b$b.a;
            return item5;
        }
        if (integer == null) {
            Q3.a$b$b item6 = Q3.a$b$b.a;
            return item6;
        }
        int value4 = integer.intValue();
        F2.a item7 = R1.d.d;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
        stringBuilder2.append(value4);
        String text2 = stringBuilder2.toString();
        item7.debug(text2);
        B0.c item8 = this.a;
        ((P3.b) item8).v(value4);
        F.x item9 = this.b;
        item9.I1(value4);
        Q3.a$b$b item10 = Q3.a$b$b.a;
        return item10;
    }
}
