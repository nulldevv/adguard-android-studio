package l1;

/** PackageReceiver.kt */
public final class d$c extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Intent e;
    public final l1.d i;

    public d$c(android.content.Intent intent, l1.d item) {
        super(0);
        this.e = intent;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = l1.d.a();
        android.content.Intent intent = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Intent received, phase \'beginning\' , intent: ");
        stringBuilder.append((Object) intent);
        String text = stringBuilder.toString();
        item.debug(text);
        l1.d item2 = this.i;
        android.content.Intent intent2 = this.e;
        l1.d.b(item2, intent2);
        F2.n item3 = l1.d.a();
        item3.debug("Intent received, phase \'intent has been handled\'");
    }
}
