package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$k extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final String j;

    public a$k(j3.a item, h3.c item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        String text = this.j;
        return item2.c(item3, text);
    }
}
