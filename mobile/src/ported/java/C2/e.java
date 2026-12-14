package C2;

/** NotificationSupportSymbiote.kt */
public final class e extends T4.a {
    public static final C2.e$a c;
    public static final C3.a d;
    public final G0.c a;
    public final H.x b;

    static {
        C2.e$a item = new C2.e$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = C2.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        d = item4;
    }

    public e(G0.c notificationManager, H.x firewallManager) {
        super();
        kotlin.jvm.internal.p.g((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.g((Object) firewallManager, "firewallManager");
        this.a = notificationManager;
        this.b = firewallManager;
    }

    public void b(T4.d activity, android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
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
            C3.a item = C2.e.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
            stringBuilder.append(value3);
            String text = stringBuilder.toString();
            item.debug(text);
            G0.c item2 = this.a;
            ((S4.b) item2).v(value3);
            H.x item3 = this.b;
            item3.Ta(value3);
            return;
        }
        if (integer == null) {
            return;
        }
        int value4 = integer.intValue();
        C3.a item4 = C2.e.d;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
        stringBuilder2.append(value4);
        String text2 = stringBuilder2.toString();
        item4.debug(text2);
        G0.c item5 = this.a;
        ((S4.b) item5).v(value4);
        H.x item6 = this.b;
        item6.Ta(value4);
    }

    public T4.a$b e(T4.d activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        android.content.Intent intent = ((android.app.Activity) activity).getIntent();
        int value = intent.getIntExtra("notification_cancelled_extra", -1);
        Integer integer = Integer.valueOf(value);
        int value2 = ((Number) integer).intValue();
        if (value2 == -1) {
            if (0 == 0) {
                T4.a$b$b item = T4.a$b$b.a;
                return item;
            }
            int value3 = ((Integer) 0).intValue();
            C3.a item2 = C2.e.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
            stringBuilder.append(value3);
            String text = stringBuilder.toString();
            item2.debug(text);
            G0.c item3 = this.a;
            ((S4.b) item3).v(value3);
            H.x item4 = this.b;
            item4.Ta(value3);
            T4.a$b$b item5 = T4.a$b$b.a;
            return item5;
        }
        if (integer == null) {
            T4.a$b$b item6 = T4.a$b$b.a;
            return item6;
        }
        int value4 = integer.intValue();
        C3.a item7 = C2.e.d;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'on receive the notification canceled\' received, the nofication ID: ");
        stringBuilder2.append(value4);
        String text2 = stringBuilder2.toString();
        item7.debug(text2);
        G0.c item8 = this.a;
        ((S4.b) item8).v(value4);
        H.x item9 = this.b;
        item9.Ta(value4);
        T4.a$b$b item10 = T4.a$b$b.a;
        return item10;
    }
}
