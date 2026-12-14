package S4;

/** BaseNotificationManager.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S4.b$e e;

    static {
        S4.b$e item = new S4.b$e();
        e = item;
    }

    public b$e() {
        super(2);
    }

    public final void a(androidx.core.app.NotificationCompat$Builder builder, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) builder, "$this$generateBlockToCreateNotificationBuilder");
        kotlin.jvm.internal.p.g((Object) context, "<anonymous parameter 0>");
        builder.setGroupSummary(true);
    }

    public Object invoke(Object object, Object object2) {
        androidx.core.app.NotificationCompat$Builder builder = (androidx.core.app.NotificationCompat$Builder) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(builder, context);
        e7.E item = e7.E.a;
        return item;
    }
}
