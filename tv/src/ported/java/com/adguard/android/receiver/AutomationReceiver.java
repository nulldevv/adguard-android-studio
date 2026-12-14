package com.adguard.android.receiver;

/** AutomationReceiver.kt */
public final class AutomationReceiver extends android.content.BroadcastReceiver {
    public static final com.adguard.android.receiver.AutomationReceiver$a c;
    public static final F2.n d;
    public final m6.g a;
    public final m6.g b;

    static {
        com.adguard.android.receiver.AutomationReceiver$a item = new com.adguard.android.receiver.AutomationReceiver$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.receiver.AutomationReceiver.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public AutomationReceiver() {
        super();
        y2.d item = y2.d.a;
        com.adguard.android.receiver.AutomationReceiver$c item2 = new com.adguard.android.receiver.AutomationReceiver$c((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.a = item3;
        com.adguard.android.receiver.AutomationReceiver$d item4 = new com.adguard.android.receiver.AutomationReceiver$d((String) null);
        m6.g item5 = m6.h.a((B6.a) item4);
        this.b = item5;
    }

    public static final k.b a(com.adguard.android.receiver.AutomationReceiver automationReceiver) {
        return automationReceiver.c();
    }

    public static final F2.n b() {
        return com.adguard.android.receiver.AutomationReceiver.d;
    }

    public final k.b c() {
        m6.g item = this.a;
        Object object = item.getValue();
        return (k.b) object;
    }

    public final p2.M d() {
        m6.g item = this.b;
        Object object = item.getValue();
        return (p2.M) object;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        p2.M item = this.d();
        p2.O item2 = item.getBackground();
        com.adguard.android.receiver.AutomationReceiver$b item3 = new com.adguard.android.receiver.AutomationReceiver$b(intent, context, this);
        item2.a((B6.a) item3);
    }
}
