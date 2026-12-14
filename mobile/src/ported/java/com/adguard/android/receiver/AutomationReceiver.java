package com.adguard.android.receiver;

/** AutomationReceiver.kt */
public final class AutomationReceiver extends android.content.BroadcastReceiver {
    public static final com.adguard.android.receiver.AutomationReceiver$a c;
    public static final C3.n d;
    public final e7.g a;
    public final e7.g b;

    static {
        com.adguard.android.receiver.AutomationReceiver$a item = new com.adguard.android.receiver.AutomationReceiver$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.receiver.AutomationReceiver.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public AutomationReceiver() {
        super();
        v3.d item = v3.d.a;
        com.adguard.android.receiver.AutomationReceiver$c item2 = new com.adguard.android.receiver.AutomationReceiver$c((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.a = item3;
        com.adguard.android.receiver.AutomationReceiver$d item4 = new com.adguard.android.receiver.AutomationReceiver$d((String) null);
        e7.g item5 = e7.h.b((t7.a) item4);
        this.b = item5;
    }

    public static final m.b a(com.adguard.android.receiver.AutomationReceiver automationReceiver) {
        return automationReceiver.c();
    }

    public static final C3.n b() {
        return com.adguard.android.receiver.AutomationReceiver.d;
    }

    public final m.b c() {
        e7.g item = this.a;
        Object object = item.getValue();
        return (m.b) object;
    }

    public final m3.N d() {
        e7.g item = this.b;
        Object object = item.getValue();
        return (m3.N) object;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        m3.N item = this.d();
        m3.P item2 = item.getBackground();
        com.adguard.android.receiver.AutomationReceiver$b item3 = new com.adguard.android.receiver.AutomationReceiver$b(intent, context, this);
        item2.d((t7.a) item3);
    }
}
