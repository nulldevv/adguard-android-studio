package l1;

/** SlowDownNotificationReceiver.kt */
public final class e extends android.content.BroadcastReceiver {
    public static final l1.e$a c;
    public static final F2.a d;
    public final B0.e a;
    public final p2.e b;

    static {
        l1.e$a item = new l1.e$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = l1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        d = item4;
    }

    public e(B0.e slowDownNotificationManager, p2.e bus) {
        super();
        kotlin.jvm.internal.p.f((Object) slowDownNotificationManager, "slowDownNotificationManager");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        this.a = slowDownNotificationManager;
        this.b = bus;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        String text = intent.getAction();
        if (text != null) {
            F2.a item = l1.e.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SlowDownNotificationReceiver received intent ");
            stringBuilder.append((Object) intent);
            String text2 = stringBuilder.toString();
            item.debug(text2);
            B0.e item2 = this.a;
            item2.d();
            p2.e item3 = this.b;
            B0.b item4 = new B0.b();
            Class type = B0.b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
            item3.b((Object) kClass, (Object) item4);
            item.debug("SlowDownNotificationReceiver handled received intent");
            return;
        }
    }
}
