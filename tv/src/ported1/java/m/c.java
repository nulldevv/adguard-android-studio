package m;

/** AndroidPermissionManagerImpl.kt */
public final class c implements m.a {
    public static final m.c$a b;
    public static final F2.a c;
    public final android.content.Context a;

    static {
        m.c$a item = new m.c$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = m.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        c = item4;
    }

    public c(android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.a = context;
    }

    public boolean a() {
        n2.a item = n2.a.a;
        boolean flag = item.h();
        if (flag) {
            android.content.Context context = this.a;
            Class type = android.app.AlarmManager.class;
            Object object = androidx.core.content.ContextCompat.getSystemService(context, type);
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) object;
            if (alarmManager != null) {
                return m.b.a(alarmManager);
            }
            F2.a item2 = m.c.c;
            item2.warn("Cannot get AlarmManager");
            return false;
        }
        return true;
    }
}
