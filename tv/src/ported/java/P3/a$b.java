package P3;

/** BaseNotificationCancelledReceiver.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Intent e;
    public final P3.a i;
    public final android.content.Context j;

    public a$b(android.content.Intent intent, P3.a item, android.content.Context context) {
        super(0);
        this.e = intent;
        this.i = item;
        this.j = context;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.content.Intent intent = this.e;
        P3.a item = this.i;
        P3.b item2 = P3.a.c(item);
        String text = item2.r();
        int value = intent.getIntExtra(text, -1);
        F2.n item3 = P3.a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Notification cancelled broadcast received, notification ID: ");
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        item3.debug(text2);
        P3.a item4 = this.i;
        P3.b item5 = P3.a.c(item4);
        item5.v(value);
        P3.a item6 = this.i;
        android.content.Context context = this.j;
        android.content.Intent intent2 = this.e;
        item6.a(context, intent2, value);
    }
}
