package G0;
import y3.k;
import i5.c;
import e7.E;
import e.j;
import K4.b;
import K4.a;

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
        kotlin.jvm.internal.p.g((Object) item, "$this$button");
        kotlin.jvm.internal.p.g((Object) it, "it");
        c item2 = item.j();
        android.content.Context context = this.e;
        int value = j.k;
        java.util.List list = this.i;
        int value2 = list.size();
        String text = k.b(context, value, value2, 0);
        item2.h((CharSequence) text);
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
