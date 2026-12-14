package S4;

/** BaseNotificationManager.kt */
public final class b$d extends kotlin.jvm.internal.r implements t7.a {
    public final S4.b e;
    public final S4.e i;
    public final kotlin.jvm.functions.Function1 j;

    public b$d(S4.b item, S4.e item2, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        S4.b item = this.e;
        androidx.core.app.NotificationManagerCompat notificationManagerCompat = item.s();
        S4.e item2 = this.i;
        int value = item2.a();
        kotlin.jvm.functions.Function1 function1 = this.j;
        S4.b item3 = this.e;
        android.content.Context context = item3.p();
        Object object = function1.invoke((Object) context);
        androidx.core.app.NotificationCompat$Builder builder = (androidx.core.app.NotificationCompat$Builder) object;
        android.app.Notification notification = builder.build();
        notificationManagerCompat.notify(value, notification);
    }
}
