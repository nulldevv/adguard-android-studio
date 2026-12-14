package P3;

/** BaseNotificationManager.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final P3.b$e e;

    static {
        P3.b$e item = new P3.b$e();
        e = item;
    }

    public b$e() {
        super(2);
    }

    public final void a(androidx.core.app.NotificationCompat$Builder builder, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) builder, "$this$generateBlockToCreateNotificationBuilder");
        kotlin.jvm.internal.p.f((Object) context, "<anonymous parameter 0>");
        builder.setGroupSummary(true);
    }

    public Object invoke(Object object, Object object2) {
        androidx.core.app.NotificationCompat$Builder builder = (androidx.core.app.NotificationCompat$Builder) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(builder, context);
        m6.E item = m6.E.a;
        return item;
    }
}
