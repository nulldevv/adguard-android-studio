package P3;

/** BaseNotificationManager.kt */
public final class b$l extends kotlin.jvm.internal.r implements B6.a {
    public final P3.b e;
    public final P3.e i;
    public final kotlin.jvm.functions.Function1 j;

    public b$l(P3.b item, P3.e item2, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        P3.b item = this.e;
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = item.s();
        P3.e item2 = this.i;
        int value = item2.a();
        kotlin.jvm.functions.Function1 function1 = this.j;
        P3.b item3 = this.e;
        android.content.Context context = item3.p();
        Object object = function1.invoke((Object) context);
        androidx.core.app.NotificationCompat$Builder builder = (androidx.core.app.NotificationCompat$Builder) object;
        android.app.Notification notification = builder.build();
        notificationManagerCompat.notify(value, notification);
    }
}
