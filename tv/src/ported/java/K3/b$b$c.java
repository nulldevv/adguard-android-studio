package K3;

/** PendingIntentPackager.kt */
public final class b$b$c extends kotlin.jvm.internal.n implements B6.p {
    public static final K3.b$b$c e;

    static {
        K3.b$b$c item = new K3.b$b$c();
        e = item;
    }

    public b$b$c() {
        super(4, android.app.PendingIntent.class, "getBroadcast", "getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;", 0);
    }

    public Object invoke(Object object, Object object2, Object object3, Object object4) {
        android.content.Context context = (android.content.Context) object;
        Number number = (Number) object2;
        int value = number.intValue();
        android.content.Intent intent = (android.content.Intent) object3;
        Number number2 = (Number) object4;
        int value2 = number2.intValue();
        android.app.PendingIntent pendingIntent = this.t(context, value, intent, value2);
        return pendingIntent;
    }

    public final android.app.PendingIntent t(android.content.Context context, int value, android.content.Intent p2, int value2) {
        kotlin.jvm.internal.p.f((Object) p2, "p2");
        return android.app.PendingIntent.getBroadcast(context, value, p2, value2);
    }
}
