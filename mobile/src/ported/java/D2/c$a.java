package D2;

/** MobileThemeChange.kt */
public final class c$a extends kotlin.jvm.internal.r implements t7.a {
    public final m3.e e;
    public final m3.P i;
    public final android.app.Activity j;
    public final t7.a k;

    public c$a(m3.e item, m3.P item2, android.app.Activity activity, t7.a item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = activity;
        this.k = item3;
    }

    public static void a(t7.a item, android.app.Activity activity) {
        D2.c$a.b(item, activity);
    }

    public static final void b(t7.a item, android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "$this_setThemeAndRestart");
        if (item == null) {
            android.content.Intent intent = activity.getIntent();
            intent.putExtra("need_send_event", true);
            activity.recreate();
            return;
        }
        item.invoke();
        android.content.Intent intent2 = activity.getIntent();
        intent2.putExtra("need_send_event", true);
        activity.recreate();
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        m3.e item = this.e;
        m3.P item2 = this.i;
        Class type = D2.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        m3.h.b(item, item2, 5000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (t7.a) null, 496, (Object) null);
        android.app.Activity activity = this.j;
        t7.a item3 = this.k;
        D2.b item4 = new D2.b(item3, activity);
        activity.runOnUiThread((Runnable) item4);
    }
}
