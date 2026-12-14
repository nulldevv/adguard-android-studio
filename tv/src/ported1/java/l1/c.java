package l1;

/** NotificationCancelledReceiver.kt */
public final class c extends P3.a {
    public final F.x e;
    public final E0.a f;
    public final i.d g;

    public c(B0.c notificationManager, F.x firewallManager, E0.a plusManager, i.d applicationUpdateManager, p2.M threading) {
        super((P3.b) notificationManager, threading);
        kotlin.jvm.internal.p.f((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.f((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) applicationUpdateManager, "applicationUpdateManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.e = firewallManager;
        this.f = plusManager;
        this.g = applicationUpdateManager;
    }

    public void a(android.content.Context context, android.content.Intent intent, int value) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) intent, "intent");
        F.x item = this.e;
        item.I1(value);
        E0.a item2 = this.f;
        item2.H1(value);
        i.d item3 = this.g;
        item3.q2(value);
    }
}
