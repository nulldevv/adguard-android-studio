package u1;

/** CloseSystemDialogsReceiver.kt */
public final class a extends android.content.BroadcastReceiver {
    public static final u1.a$c b;
    public static final C3.a c;
    public final m3.e a;

    static {
        u1.a$c item = new u1.a$c((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = u1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        c = item4;
    }

    public a(m3.e bus) {
        super();
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.a = bus;
    }

    public static final C3.a a() {
        return u1.a.c;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) "android.intent.action.CLOSE_SYSTEM_DIALOGS");
            if (flag) {
                C3.a item = u1.a.c;
                item.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
                m3.e item2 = this.a;
                u1.a$b item3 = u1.a$b.a;
                Class type = u1.a$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item2.a((Object) kClass, (Object) item3);
                return;
            }
            return;
        }
        String text = intent.getAction();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) "android.intent.action.CLOSE_SYSTEM_DIALOGS");
        if (flag2) {
            C3.a item4 = u1.a.c;
            item4.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
            m3.e item5 = this.a;
            u1.a$b item6 = u1.a$b.a;
            Class type2 = u1.a$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item5.a((Object) kClass2, (Object) item6);
            return;
        }
    }
}
