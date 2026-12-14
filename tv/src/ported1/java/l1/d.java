package l1;

/** PackageReceiver.kt */
public final class d extends android.content.BroadcastReceiver {
    public static final l1.d$a c;
    public static final F2.n d;
    public final p2.e a;
    public final p2.K b;

    static {
        l1.d$a item = new l1.d$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = l1.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public d(p2.e bus, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = bus;
        p2.K item = threading.b("package-receiver");
        this.b = item;
    }

    public static final F2.n a() {
        return l1.d.d;
    }

    public static final void b(l1.d item, android.content.Intent intent) {
        item.c(intent);
    }

    public final void c(android.content.Intent intent) {
        String text = intent.getAction();
        if (text == null) {
            return;
        }
        int value = text.hashCode();
        if (value == 0x1f50b9c2) {
            boolean flag = text.equals((Object) "android.intent.action.PACKAGE_REMOVED");
            if (flag) {
                android.net.Uri uri = intent.getData();
                if (uri == null) {
                    if (0 != 0) {
                        boolean flag2 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                        l1.d$b item = new l1.d$b(text, (String) null, flag2);
                        F2.n item2 = l1.d.d;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Intent received, phase \'action is suitable, post about it\', event: ");
                        stringBuilder.append((Object) item);
                        String text2 = stringBuilder.toString();
                        item2.info(text2);
                        p2.e item3 = this.a;
                        Class type = l1.d$b.class;
                        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                        item3.b((Object) kClass, (Object) item);
                        return;
                    }
                    return;
                }
                String text3 = uri.getSchemeSpecificPart();
                if (text3 != null) {
                    boolean flag3 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                    l1.d$b item4 = new l1.d$b(text, text3, flag3);
                    F2.n item5 = l1.d.d;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Intent received, phase \'action is suitable, post about it\', event: ");
                    stringBuilder2.append((Object) item4);
                    String text4 = stringBuilder2.toString();
                    item5.info(text4);
                    p2.e item6 = this.a;
                    Class type2 = l1.d$b.class;
                    kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
                    item6.b((Object) kClass2, (Object) item4);
                    return;
                }
                return;
            }
            return;
        }
        if (value == 0x5c1076e2) {
            boolean flag4 = text.equals((Object) "android.intent.action.PACKAGE_ADDED");
            if (flag4) {
                android.net.Uri uri2 = intent.getData();
                if (uri2 == null) {
                    if (0 != 0) {
                        boolean flag5 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                        l1.d$b item7 = new l1.d$b(text, (String) null, flag5);
                        F2.n item8 = l1.d.d;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Intent received, phase \'action is suitable, post about it\', event: ");
                        stringBuilder3.append((Object) item7);
                        String text5 = stringBuilder3.toString();
                        item8.info(text5);
                        p2.e item9 = this.a;
                        Class type3 = l1.d$b.class;
                        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
                        item9.b((Object) kClass3, (Object) item7);
                        return;
                    }
                    return;
                }
                String text6 = uri2.getSchemeSpecificPart();
                if (text6 != null) {
                    boolean flag6 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                    l1.d$b item10 = new l1.d$b(text, text6, flag6);
                    F2.n item11 = l1.d.d;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Intent received, phase \'action is suitable, post about it\', event: ");
                    stringBuilder4.append((Object) item10);
                    String text7 = stringBuilder4.toString();
                    item11.info(text7);
                    p2.e item12 = this.a;
                    Class type4 = l1.d$b.class;
                    kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type4);
                    item12.b((Object) kClass4, (Object) item10);
                    return;
                }
                return;
            }
            return;
        }
        if (value == 0x5e33a4ad) {
            boolean flag7 = text.equals((Object) "android.intent.action.PACKAGE_FULLY_REMOVED");
            if (!flag7) {
                return;
            }
            android.net.Uri uri3 = intent.getData();
            if (uri3 == null) {
                if (0 != 0) {
                    boolean flag8 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                    l1.d$b item13 = new l1.d$b(text, (String) null, flag8);
                    F2.n item14 = l1.d.d;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Intent received, phase \'action is suitable, post about it\', event: ");
                    stringBuilder5.append((Object) item13);
                    String text8 = stringBuilder5.toString();
                    item14.info(text8);
                    p2.e item15 = this.a;
                    Class type5 = l1.d$b.class;
                    kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type5);
                    item15.b((Object) kClass5, (Object) item13);
                    return;
                }
                return;
            }
            String text9 = uri3.getSchemeSpecificPart();
            if (text9 != null) {
                boolean flag9 = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
                l1.d$b item16 = new l1.d$b(text, text9, flag9);
                F2.n item17 = l1.d.d;
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("Intent received, phase \'action is suitable, post about it\', event: ");
                stringBuilder6.append((Object) item16);
                String text10 = stringBuilder6.toString();
                item17.info(text10);
                p2.e item18 = this.a;
                Class type6 = l1.d$b.class;
                kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type6);
                item18.b((Object) kClass6, (Object) item16);
                return;
            }
            return;
        }
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        p2.K item = this.b;
        l1.d$c item2 = new l1.d$c(intent, this);
        ((p2.O) item).a((B6.a) item2);
    }
}
