package V3;

/** ScreenStateReceiver.kt */
public final class a extends android.content.BroadcastReceiver {
    public static final V3.a$a b;
    public static final C3.a c;
    public final m3.e a;

    static {
        V3.a$a item = new V3.a$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = V3.a.class;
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

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        C3.a item = V3.a.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Intent received to the Screen State receiver: intent=[");
        stringBuilder.append((Object) intent);
        stringBuilder.append("]");
        String text = stringBuilder.toString();
        item.debug(text);
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) "android.intent.action.SCREEN_ON");
            Class type = V3.a$b.class;
            if (!flag) {
                boolean flag2 = kotlin.jvm.internal.p.b((Object) null, (Object) "android.intent.action.SCREEN_OFF");
                if (!flag2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unknown action in the Screen State receiver: [");
                    stringBuilder2.append((String) null);
                    stringBuilder2.append("]. Do nothing");
                    String text2 = stringBuilder2.toString();
                    item.n(text2);
                    return;
                }
                m3.e item2 = this.a;
                V3.a$b item3 = new V3.a$b(false);
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item2.a((Object) kClass, (Object) item3);
                return;
            }
            m3.e item4 = this.a;
            V3.a$b item5 = new V3.a$b(true);
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type);
            item4.a((Object) kClass2, (Object) item5);
            return;
        }
        String text3 = intent.getAction();
        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) "android.intent.action.SCREEN_ON");
        Class type2 = V3.a$b.class;
        if (!flag3) {
            boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) "android.intent.action.SCREEN_OFF");
            if (!flag4) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Unknown action in the Screen State receiver: [");
                stringBuilder3.append(text3);
                stringBuilder3.append("]. Do nothing");
                String text4 = stringBuilder3.toString();
                item.n(text4);
                return;
            }
            m3.e item6 = this.a;
            V3.a$b item7 = new V3.a$b(false);
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type2);
            item6.a((Object) kClass3, (Object) item7);
            return;
        }
        m3.e item8 = this.a;
        V3.a$b item9 = new V3.a$b(true);
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type2);
        item8.a((Object) kClass4, (Object) item9);
    }
}
