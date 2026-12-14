package P3;

/** NotificationSupportEmbryo.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P3.g$b e;

    static {
        P3.g$b item = new P3.g$b();
        e = item;
    }

    public g$b() {
        super(1);
    }

    public final CharSequence a(android.app.NotificationChannel notificationChannel) {
        String text = notificationChannel.getId();
        kotlin.jvm.internal.p.e((Object) text, "getId(...)");
        return text;
    }

    public Object invoke(Object object) {
        android.app.NotificationChannel notificationChannel = (android.app.NotificationChannel) object;
        CharSequence charSequence = this.a(notificationChannel);
        return charSequence;
    }
}
