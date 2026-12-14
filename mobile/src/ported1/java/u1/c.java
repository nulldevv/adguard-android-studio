package u1;

/** NotificationCancelledReceiver.kt */
public final class c extends S4.a {
    public final H.x e;
    public final K0.a f;
    public final i.d g;

    public c(G0.c notificationManager, H.x firewallManager, K0.a plusManager, i.d applicationUpdateManager, m3.N threading) {
        super((S4.b) notificationManager, threading);
        kotlin.jvm.internal.p.g((Object) notificationManager, "notificationManager");
        kotlin.jvm.internal.p.g((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) applicationUpdateManager, "applicationUpdateManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.e = firewallManager;
        this.f = plusManager;
        this.g = applicationUpdateManager;
    }

    public void a(android.content.Context context, android.content.Intent intent, int value) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) intent, "intent");
        H.x item = this.e;
        item.Ta(value);
        K0.a item2 = this.f;
        item2.Ha(value);
        i.d item3 = this.g;
        item3.Jb(value);
    }
}
