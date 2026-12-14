package S4;

/** BaseNotificationCancelledReceiver.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Intent e;
    public final S4.a i;
    public final android.content.Context j;

    public a$b(android.content.Intent intent, S4.a item, android.content.Context context) {
        super(0);
        this.e = intent;
        this.i = item;
        this.j = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.content.Intent intent = this.e;
        S4.a item = this.i;
        S4.b item2 = S4.a.c(item);
        String text = item2.r();
        int value = intent.getIntExtra(text, -1);
        C3.n item3 = S4.a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Notification cancelled broadcast received, notification ID: ");
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        item3.debug(text2);
        S4.a item4 = this.i;
        S4.b item5 = S4.a.c(item4);
        item5.v(value);
        S4.a item6 = this.i;
        android.content.Context context = this.j;
        android.content.Intent intent2 = this.e;
        item6.a(context, intent2, value);
    }
}
