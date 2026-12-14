package com.adguard.android.receiver;

/** AdminReceiver.kt */
public final class AdminReceiver extends android.app.admin.DeviceAdminReceiver {
    public static final com.adguard.android.receiver.AdminReceiver$a a;
    public static final F2.a b;

    static {
        com.adguard.android.receiver.AdminReceiver$a item = new com.adguard.android.receiver.AdminReceiver$a((kotlin.jvm.internal.h) null);
        a = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.receiver.AdminReceiver.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        b = item4;
    }

    public AdminReceiver() {
        super();
    }

    public CharSequence onDisableRequested(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        F2.a item = com.adguard.android.receiver.AdminReceiver.b;
        item.info("onDisableRequested: user wants to disable app as device admin.");
        int value = e.j.a;
        String text = context.getString(value);
        return text;
    }

    public void onDisabled(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        F2.a item = com.adguard.android.receiver.AdminReceiver.b;
        item.info("onDisabled: user disabled app as device admin.");
        super.onDisabled(context, intent);
    }

    public void onEnabled(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        super.onEnabled(context, intent);
        F2.a item = com.adguard.android.receiver.AdminReceiver.b;
        item.info("onEnabled: user enabled app as device admin.");
    }
}
