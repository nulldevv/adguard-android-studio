package Y2;

/** ScreenStateReceiver.kt */
public final class a extends android.content.BroadcastReceiver {
    public static final Y2.a$a b;
    public static final F2.a c;
    public final p2.e a;

    static {
        Y2.a$a item = new Y2.a$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = Y2.a.class;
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

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        F2.a item = Y2.a.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Intent received to the Screen State receiver: intent=[");
        stringBuilder.append((Object) intent);
        stringBuilder.append("]");
        String text = stringBuilder.toString();
        item.debug(text);
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.a((Object) null, (Object) "android.intent.action.SCREEN_ON");
            Class type = Y2.a$b.class;
            if (!flag) {
                boolean flag2 = kotlin.jvm.internal.p.a((Object) null, (Object) "android.intent.action.SCREEN_OFF");
                if (!flag2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unknown action in the Screen State receiver: [");
                    stringBuilder2.append((String) null);
                    stringBuilder2.append("]. Do nothing");
                    String text2 = stringBuilder2.toString();
                    item.l(text2);
                    return;
                }
                p2.e item2 = this.a;
                Y2.a$b item3 = new Y2.a$b(false);
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item2.b((Object) kClass, (Object) item3);
                return;
            }
            p2.e item4 = this.a;
            Y2.a$b item5 = new Y2.a$b(true);
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type);
            item4.b((Object) kClass2, (Object) item5);
            return;
        }
        String text3 = intent.getAction();
        boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) "android.intent.action.SCREEN_ON");
        Class type2 = Y2.a$b.class;
        if (!flag3) {
            boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) "android.intent.action.SCREEN_OFF");
            if (!flag4) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Unknown action in the Screen State receiver: [");
                stringBuilder3.append(text3);
                stringBuilder3.append("]. Do nothing");
                String text4 = stringBuilder3.toString();
                item.l(text4);
                return;
            }
            p2.e item6 = this.a;
            Y2.a$b item7 = new Y2.a$b(false);
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type2);
            item6.b((Object) kClass3, (Object) item7);
            return;
        }
        p2.e item8 = this.a;
        Y2.a$b item9 = new Y2.a$b(true);
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type2);
        item8.b((Object) kClass4, (Object) item9);
    }
}
