package u1;

/** PackageReceiver.kt */
public final class d$c extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Intent e;
    public final u1.d i;

    public d$c(android.content.Intent intent, u1.d item) {
        super(0);
        this.e = intent;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = u1.d.a();
        android.content.Intent intent = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Intent received, phase \'beginning\' , intent: ");
        stringBuilder.append((Object) intent);
        String text = stringBuilder.toString();
        item.debug(text);
        u1.d item2 = this.i;
        android.content.Intent intent2 = this.e;
        u1.d.b(item2, intent2);
        C3.n item3 = u1.d.a();
        item3.debug("Intent received, phase \'intent has been handled\'");
    }
}
