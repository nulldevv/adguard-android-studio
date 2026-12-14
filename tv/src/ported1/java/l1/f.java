package l1;

/** SystemLocaleChangeReceiver.kt */
public final class f extends android.content.BroadcastReceiver {
    public static final l1.f$a c;
    public static final F2.a d;
    public final s1.a a;
    public final p2.e b;

    static {
        l1.f$a item = new l1.f$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = l1.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        d = item4;
    }

    public f(s1.a configurations, p2.e bus) {
        super();
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        this.a = configurations;
        this.b = bus;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.a((Object) null, (Object) "android.intent.action.LOCALE_CHANGED");
            if (flag) {
                s1.a item = this.a;
                java.util.Map map = item.m();
                boolean flag2 = map.containsKey((Object) "system");
                if (flag2) {
                    F2.a item2 = l1.f.d;
                    item2.debug("Locale has been changed");
                    p2.e item3 = this.b;
                    n2.a item4 = n2.a.a;
                    boolean flag3 = item4.i();
                    if (!flag3) {
                        l1.f$b item5 = new l1.f$b(false);
                        Class type = l1.f$b.class;
                        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                        item3.b((Object) kClass, (Object) item5);
                        return;
                    }
                    boolean flag4 = intent.hasExtra("android.intent.extra.LOCALE_LIST");
                    if (!flag4) {
                        l1.f$b item6 = new l1.f$b(false);
                        Class type2 = l1.f$b.class;
                        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
                        item3.b((Object) kClass2, (Object) item6);
                        return;
                    }
                    l1.f$b item7 = new l1.f$b(true);
                    Class type3 = l1.f$b.class;
                    kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
                    item3.b((Object) kClass3, (Object) item7);
                    return;
                }
                F2.a item8 = l1.f.d;
                item8.debug("System language is not supported");
                return;
            }
            F2.a item9 = l1.f.d;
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
        boolean flag5 = kotlin.jvm.internal.p.a((Object) text4, (Object) "android.intent.action.LOCALE_CHANGED");
        if (flag5) {
            s1.a item10 = this.a;
            java.util.Map map2 = item10.m();
            boolean flag6 = map2.containsKey((Object) "system");
            if (flag6) {
                F2.a item11 = l1.f.d;
                item11.debug("Locale has been changed");
                p2.e item12 = this.b;
                n2.a item13 = n2.a.a;
                boolean flag7 = item13.i();
                if (!flag7) {
                    l1.f$b item14 = new l1.f$b(false);
                    Class type4 = l1.f$b.class;
                    kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
                    item12.b((Object) kClass4, (Object) item14);
                    return;
                }
                boolean flag8 = intent.hasExtra("android.intent.extra.LOCALE_LIST");
                if (!flag8) {
                    l1.f$b item15 = new l1.f$b(false);
                    Class type5 = l1.f$b.class;
                    kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
                    item12.b((Object) kClass5, (Object) item15);
                    return;
                }
                l1.f$b item16 = new l1.f$b(true);
                Class type6 = l1.f$b.class;
                kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
                item12.b((Object) kClass6, (Object) item16);
                return;
            }
            F2.a item17 = l1.f.d;
            item17.debug("System language is not supported");
            return;
        }
        F2.a item18 = l1.f.d;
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
