package B0;
import m6.E;
import e.h;
import K3.b;
import K3.a;
import B2.k;

/** SlowDownNotificationManager.kt */
public final class e$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;
    public final java.util.List i;

    public e$e$a(android.content.Context context, java.util.List list) {
        super(2);
        this.e = context;
        this.i = list;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$button");
        kotlin.jvm.internal.p.f((Object) it, "it");
        e4.b item2 = item.j();
        android.content.Context context = this.e;
        int value = h.b;
        java.util.List list = this.i;
        int value2 = list.size();
        String text = k.a(context, value, value2, 0);
        item2.g((CharSequence) text);
        android.content.Intent intent = new android.content.Intent("com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP");
        android.content.Context context2 = this.e;
        String text2 = context2.getPackageName();
        android.content.Intent intent2 = intent.setPackage(text2);
        ((b) item).h(intent2);
        ((b) item).g(0x40000000);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
