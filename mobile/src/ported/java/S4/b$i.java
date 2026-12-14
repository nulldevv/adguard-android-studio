package S4;

/** BaseNotificationManager.kt */
public final class b$i extends kotlin.jvm.internal.r implements t7.a {
    public final S4.b e;

    public b$i(S4.b item) {
        super(0);
        this.e = item;
    }

    public final androidx.core.app.NotificationManagerCompat a() {
        S4.b item = this.e;
        android.content.Context context = item.o();
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = androidx.core.app.NotificationManagerCompat.from(context);
        kotlin.jvm.internal.p.f((Object) notificationManagerCompat, "from(...)");
        return notificationManagerCompat;
    }

    public Object invoke() {
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = this.a();
        return notificationManagerCompat;
    }
}
