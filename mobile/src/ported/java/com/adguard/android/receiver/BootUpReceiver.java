package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver extends android.content.BroadcastReceiver {
    public static final com.adguard.android.receiver.BootUpReceiver$a f;
    public static final C3.n g;
    public final e7.g a;
    public final e7.g b;
    public final e7.g c;
    public final e7.g d;
    public final e7.g e;

    static {
        com.adguard.android.receiver.BootUpReceiver$a item = new com.adguard.android.receiver.BootUpReceiver$a((kotlin.jvm.internal.h) null);
        f = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.receiver.BootUpReceiver.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        g = item3;
    }

    public BootUpReceiver() {
        super();
        v3.d item = v3.d.a;
        com.adguard.android.receiver.BootUpReceiver$c item2 = new com.adguard.android.receiver.BootUpReceiver$c((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.a = item3;
        com.adguard.android.receiver.BootUpReceiver$d item4 = new com.adguard.android.receiver.BootUpReceiver$d((String) null);
        e7.g item5 = e7.h.b((t7.a) item4);
        this.b = item5;
        com.adguard.android.receiver.BootUpReceiver$e item6 = new com.adguard.android.receiver.BootUpReceiver$e((String) null);
        e7.g item7 = e7.h.b((t7.a) item6);
        this.c = item7;
        com.adguard.android.receiver.BootUpReceiver$f item8 = new com.adguard.android.receiver.BootUpReceiver$f((String) null);
        e7.g item9 = e7.h.b((t7.a) item8);
        this.d = item9;
        com.adguard.android.receiver.BootUpReceiver$g item10 = new com.adguard.android.receiver.BootUpReceiver$g((String) null);
        e7.g item11 = e7.h.b((t7.a) item10);
        this.e = item11;
    }

    public static final m3.e a(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.h();
    }

    public static final C3.n b() {
        return com.adguard.android.receiver.BootUpReceiver.g;
    }

    public static final T0.g c(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.i();
    }

    public static final Y0.c d(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.j();
    }

    public static final a1.a e(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.k();
    }

    public static final boolean f(com.adguard.android.receiver.BootUpReceiver bootUpReceiver, android.content.Context context, m3.e item) {
        return bootUpReceiver.m(context, item);
    }

    public static final void g(com.adguard.android.receiver.BootUpReceiver bootUpReceiver, android.content.Context context, t7.a item) {
        bootUpReceiver.n(context, item);
    }

    public final m3.e h() {
        e7.g item = this.d;
        Object object = item.getValue();
        return (m3.e) object;
    }

    public final T0.g i() {
        e7.g item = this.c;
        Object object = item.getValue();
        return (T0.g) object;
    }

    public final Y0.c j() {
        e7.g item = this.a;
        Object object = item.getValue();
        return (Y0.c) object;
    }

    public final a1.a k() {
        e7.g item = this.b;
        Object object = item.getValue();
        return (a1.a) object;
    }

    public final m3.N l() {
        e7.g item = this.e;
        Object object = item.getValue();
        return (m3.N) object;
    }

    public final boolean m(android.content.Context context, m3.e item) {
        m3.N item2 = this.l();
        m3.P item3 = item2.getBackground();
        Class type = com.adguard.android.service.StartOnBootService$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        com.adguard.android.receiver.BootUpReceiver$h item4 = new com.adguard.android.receiver.BootUpReceiver$h(context);
        Object object = m3.h.b(item, item3, 15000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (t7.a) item4, 240, (Object) null);
        com.adguard.android.service.StartOnBootService$b item5 = com.adguard.android.service.StartOnBootService$b.Started;
        if (object != item5) {
            return false;
        }
        return true;
    }

    public final void n(android.content.Context context, t7.a item) {
        com.adguard.android.service.StartOnBootService$a item2 = com.adguard.android.service.StartOnBootService.m;
        item2.k(context);
        item.invoke();
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) intent, "intent");
        m3.N item = this.l();
        m3.P item2 = item.getBackground();
        com.adguard.android.receiver.BootUpReceiver$b item3 = new com.adguard.android.receiver.BootUpReceiver$b(intent, context, this);
        item2.d((t7.a) item3);
    }
}
