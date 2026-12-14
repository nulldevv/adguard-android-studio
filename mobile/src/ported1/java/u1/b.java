package u1;

/** FirewallNotificationReceiver.kt */
public final class b extends android.content.BroadcastReceiver {
    public static final u1.b$a c;
    public static final C3.n d;
    public final H.x a;
    public final m3.L b;

    static {
        u1.b$a item = new u1.b$a((kotlin.jvm.internal.h) null);
        c = item;
        C3.q item2 = C3.q.a;
        Class type = u1.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        d = item3;
    }

    public b(H.x firewallManager, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) firewallManager, "firewallManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = firewallManager;
        m3.L item = threading.b("firewall-notification-receiver");
        this.b = item;
    }

    public static final H.x a(u1.b item) {
        return item.a;
    }

    public static final C3.n b() {
        return u1.b.d;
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
                    m3.L item = this.b;
                    u1.b$b item2 = new u1.b$b(intent, this);
                    ((m3.P) item).d((t7.a) item2);
                    return;
                }
                return;
            }
            if (value == 0x378507ba) {
                boolean flag2 = text.equals((Object) "Mute app");
                if (flag2) {
                    m3.L item3 = this.b;
                    u1.b$c item4 = new u1.b$c(intent, this);
                    ((m3.P) item3).d((t7.a) item4);
                    return;
                }
                return;
            }
            return;
        }
    }
}
