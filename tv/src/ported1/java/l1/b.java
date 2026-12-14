package l1;

/** FirewallNotificationReceiver.kt */
public final class b extends android.content.BroadcastReceiver {
    public static final l1.b$a c;
    public static final F2.n d;
    public final F.x a;
    public final p2.K b;

    static {
        l1.b$a item = new l1.b$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = l1.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public b(F.x firewallManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = firewallManager;
        p2.K item = threading.b("firewall-notification-receiver");
        this.b = item;
    }

    public static final F.x a(l1.b item) {
        return item.a;
    }

    public static final F2.n b() {
        return l1.b.d;
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (context == null) {
            return;
        }
        if (intent != null) {
            String text = intent.getAction();
            if (text == null) {
                return;
            }
            int value = text.hashCode();
            if (value == -581348773) {
                boolean flag = text.equals((Object) "Allow app temporary");
                if (flag) {
                    p2.K item = this.b;
                    l1.b$b item2 = new l1.b$b(intent, this);
                    ((p2.O) item).a((B6.a) item2);
                    return;
                }
                return;
            }
            if (value == 0x378507ba) {
                boolean flag2 = text.equals((Object) "Mute app");
                if (flag2) {
                    p2.K item3 = this.b;
                    l1.b$c item4 = new l1.b$c(intent, this);
                    ((p2.O) item3).a((B6.a) item4);
                    return;
                }
                return;
            }
            return;
        }
    }
}
