package u1;

/** SystemLocaleChangeReceiver.kt */
public final class f extends android.content.BroadcastReceiver {
    public static final u1.f$a c;
    public static final C3.a d;
    public final D1.a a;
    public final m3.e b;

    static {
        u1.f$a item = new u1.f$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = u1.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        d = item4;
    }

    public f(D1.a configurations, m3.e bus) {
        super();
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.a = configurations;
        this.b = bus;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) "android.intent.action.LOCALE_CHANGED");
            if (flag) {
                D1.a item = this.a;
                java.util.Map map = item.q();
                boolean flag2 = map.containsKey((Object) "system");
                if (flag2) {
                    C3.a item2 = u1.f.d;
                    item2.debug("Locale has been changed");
                    m3.e item3 = this.b;
                    k3.a item4 = k3.a.a;
                    boolean flag3 = item4.i();
                    if (!flag3) {
                        u1.f$b item5 = new u1.f$b(false);
                        Class type = u1.f$b.class;
                        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                        item3.a((Object) kClass, (Object) item5);
                        return;
                    }
                    boolean flag4 = intent.hasExtra("android.intent.extra.LOCALE_LIST");
                    if (!flag4) {
                        u1.f$b item6 = new u1.f$b(false);
                        Class type2 = u1.f$b.class;
                        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
                        item3.a((Object) kClass2, (Object) item6);
                        return;
                    }
                    u1.f$b item7 = new u1.f$b(true);
                    Class type3 = u1.f$b.class;
                    kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
                    item3.a((Object) kClass3, (Object) item7);
                    return;
                }
                C3.a item8 = u1.f.d;
                item8.debug("System language is not supported");
                return;
            }
            C3.a item9 = u1.f.d;
            if (intent == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Received invalid action: \'");
                stringBuilder.append((String) null);
                stringBuilder.append("\'");
                String text = stringBuilder.toString();
                item9.debug(text);
                return;
            }
            String text2 = intent.getAction();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Received invalid action: \'");
            stringBuilder2.append(text2);
            stringBuilder2.append("\'");
            String text3 = stringBuilder2.toString();
            item9.debug(text3);
            return;
        }
        String text4 = intent.getAction();
        boolean flag5 = kotlin.jvm.internal.p.b((Object) text4, (Object) "android.intent.action.LOCALE_CHANGED");
        if (flag5) {
            D1.a item10 = this.a;
            java.util.Map map2 = item10.q();
            boolean flag6 = map2.containsKey((Object) "system");
            if (flag6) {
                C3.a item11 = u1.f.d;
                item11.debug("Locale has been changed");
                m3.e item12 = this.b;
                k3.a item13 = k3.a.a;
                boolean flag7 = item13.i();
                if (!flag7) {
                    u1.f$b item14 = new u1.f$b(false);
                    Class type4 = u1.f$b.class;
                    kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type4);
                    item12.a((Object) kClass4, (Object) item14);
                    return;
                }
                boolean flag8 = intent.hasExtra("android.intent.extra.LOCALE_LIST");
                if (!flag8) {
                    u1.f$b item15 = new u1.f$b(false);
                    Class type5 = u1.f$b.class;
                    kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type5);
                    item12.a((Object) kClass5, (Object) item15);
                    return;
                }
                u1.f$b item16 = new u1.f$b(true);
                Class type6 = u1.f$b.class;
                kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type6);
                item12.a((Object) kClass6, (Object) item16);
                return;
            }
            C3.a item17 = u1.f.d;
            item17.debug("System language is not supported");
            return;
        }
        C3.a item18 = u1.f.d;
        if (intent == null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Received invalid action: \'");
            stringBuilder3.append((String) null);
            stringBuilder3.append("\'");
            String text5 = stringBuilder3.toString();
            item18.debug(text5);
            return;
        }
        String text6 = intent.getAction();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("Received invalid action: \'");
        stringBuilder4.append(text6);
        stringBuilder4.append("\'");
        String text7 = stringBuilder4.toString();
        item18.debug(text7);
    }
}
