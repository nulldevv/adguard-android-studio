package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$k extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final String j;

    public a$k(g4.a item, e4.c item2, String text) {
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
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        String text = this.j;
        return item2.n(item3, text);
    }
}
