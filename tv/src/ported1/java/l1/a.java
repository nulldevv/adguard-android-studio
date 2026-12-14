package l1;

/** CloseSystemDialogsReceiver.kt */
public final class a extends android.content.BroadcastReceiver {
    public static final l1.a$c b;
    public static final F2.a c;
    public final p2.e a;

    static {
        l1.a$c item = new l1.a$c((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = l1.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        c = item4;
    }

    public a(p2.e bus) {
        super();
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        this.a = bus;
    }

    public static final F2.a a() {
        return l1.a.c;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.a((Object) null, (Object) "android.intent.action.CLOSE_SYSTEM_DIALOGS");
            if (flag) {
                F2.a item = l1.a.c;
                item.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
                p2.e item2 = this.a;
                l1.a$b item3 = l1.a$b.a;
                Class type = l1.a$b.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item2.b((Object) kClass, (Object) item3);
                return;
            }
            return;
        }
        String text = intent.getAction();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) "android.intent.action.CLOSE_SYSTEM_DIALOGS");
        if (flag2) {
            F2.a item4 = l1.a.c;
            item4.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
            p2.e item5 = this.a;
            l1.a$b item6 = l1.a$b.a;
            Class type2 = l1.a$b.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item5.b((Object) kClass2, (Object) item6);
            return;
        }
    }
}
