package P3;

/** BaseNotificationManager.kt */
public final class b$i extends kotlin.jvm.internal.r implements B6.a {
    public final P3.b e;

    public b$i(P3.b item) {
        super(0);
        this.e = item;
    }

    public final androidx.core.app.NotificationManagerCompat a() {
        P3.b item = this.e;
        android.content.Context context = item.o();
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = androidx.core.app.NotificationManagerCompat.from(context);
        kotlin.jvm.internal.p.e((Object) notificationManagerCompat, "from(...)");
        return notificationManagerCompat;
    }

    public Object invoke() {
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = this.a();
        return notificationManagerCompat;
    }
}
