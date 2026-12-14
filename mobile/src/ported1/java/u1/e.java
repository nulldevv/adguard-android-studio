package u1;

/** SlowDownNotificationReceiver.kt */
public final class e extends android.content.BroadcastReceiver {
    public static final u1.e$a c;
    public static final C3.a d;
    public final G0.e a;
    public final m3.e b;

    static {
        u1.e$a item = new u1.e$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = u1.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        d = item4;
    }

    public e(G0.e slowDownNotificationManager, m3.e bus) {
        super();
        kotlin.jvm.internal.p.g((Object) slowDownNotificationManager, "slowDownNotificationManager");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.a = slowDownNotificationManager;
        this.b = bus;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            return;
        }
        String text = intent.getAction();
        if (text != null) {
            C3.a item = u1.e.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SlowDownNotificationReceiver received intent ");
            stringBuilder.append((Object) intent);
            String text2 = stringBuilder.toString();
            item.debug(text2);
            G0.e item2 = this.a;
            item2.d();
            m3.e item3 = this.b;
            G0.b item4 = new G0.b();
            Class type = G0.b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item3.a((Object) kClass, (Object) item4);
            item.debug("SlowDownNotificationReceiver handled received intent");
            return;
        }
    }
}
