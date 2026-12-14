package com.adguard.android.receiver;

/** BootUpReceiver.kt */
public final class BootUpReceiver extends android.content.BroadcastReceiver {
    public static final com.adguard.android.receiver.BootUpReceiver$a f;
    public static final F2.n g;
    public final m6.g a;
    public final m6.g b;
    public final m6.g c;
    public final m6.g d;
    public final m6.g e;

    static {
        com.adguard.android.receiver.BootUpReceiver$a item = new com.adguard.android.receiver.BootUpReceiver$a((kotlin.jvm.internal.h) null);
        f = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.receiver.BootUpReceiver.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        g = item3;
    }

    public BootUpReceiver() {
        super();
        y2.d item = y2.d.a;
        com.adguard.android.receiver.BootUpReceiver$c item2 = new com.adguard.android.receiver.BootUpReceiver$c((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.a = item3;
        com.adguard.android.receiver.BootUpReceiver$d item4 = new com.adguard.android.receiver.BootUpReceiver$d((String) null);
        m6.g item5 = m6.h.a((B6.a) item4);
        this.b = item5;
        com.adguard.android.receiver.BootUpReceiver$e item6 = new com.adguard.android.receiver.BootUpReceiver$e((String) null);
        m6.g item7 = m6.h.a((B6.a) item6);
        this.c = item7;
        com.adguard.android.receiver.BootUpReceiver$f item8 = new com.adguard.android.receiver.BootUpReceiver$f((String) null);
        m6.g item9 = m6.h.a((B6.a) item8);
        this.d = item9;
        com.adguard.android.receiver.BootUpReceiver$g item10 = new com.adguard.android.receiver.BootUpReceiver$g((String) null);
        m6.g item11 = m6.h.a((B6.a) item10);
        this.e = item11;
    }

    public static final p2.e a(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.h();
    }

    public static final F2.n b() {
        return com.adguard.android.receiver.BootUpReceiver.g;
    }

    public static final N0.g c(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.i();
    }

    public static final S0.a d(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.j();
    }

    public static final U0.a e(com.adguard.android.receiver.BootUpReceiver bootUpReceiver) {
        return bootUpReceiver.k();
    }

    public static final boolean f(com.adguard.android.receiver.BootUpReceiver bootUpReceiver, android.content.Context context, p2.e item) {
        return bootUpReceiver.m(context, item);
    }

    public static final void g(com.adguard.android.receiver.BootUpReceiver bootUpReceiver, android.content.Context context, B6.a item) {
        bootUpReceiver.n(context, item);
    }

    public final p2.e h() {
        m6.g item = this.d;
        Object object = item.getValue();
        return (p2.e) object;
    }

    public final N0.g i() {
        m6.g item = this.c;
        Object object = item.getValue();
        return (N0.g) object;
    }

    public final S0.a j() {
        m6.g item = this.a;
        Object object = item.getValue();
        return (S0.a) object;
    }

    public final U0.a k() {
        m6.g item = this.b;
        Object object = item.getValue();
        return (U0.a) object;
    }

    public final p2.M l() {
        m6.g item = this.e;
        Object object = item.getValue();
        return (p2.M) object;
    }

    public final boolean m(android.content.Context context, p2.e item) {
        p2.M item2 = this.l();
        p2.O item3 = item2.getBackground();
        Class type = com.adguard.android.service.StartOnBootService$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        com.adguard.android.receiver.BootUpReceiver$h item4 = new com.adguard.android.receiver.BootUpReceiver$h(context);
        Object object = p2.g.b(item, item3, 15000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (B6.a) item4, 240, (Object) null);
        com.adguard.android.service.StartOnBootService$b item5 = com.adguard.android.service.StartOnBootService$b.Started;
        if (object != item5) {
            return false;
        }
        return true;
    }

    public final void n(android.content.Context context, B6.a item) {
        com.adguard.android.service.StartOnBootService$a item2 = com.adguard.android.service.StartOnBootService.m;
        item2.k(context);
        item.invoke();
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        p2.M item = this.l();
        p2.O item2 = item.getBackground();
        com.adguard.android.receiver.BootUpReceiver$b item3 = new com.adguard.android.receiver.BootUpReceiver$b(intent, context, this);
        item2.a((B6.a) item3);
    }
}
