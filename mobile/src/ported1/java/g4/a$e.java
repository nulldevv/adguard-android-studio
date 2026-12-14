package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final Boolean j;

    public a$e(g4.a item, e4.c item2, Boolean item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Boolean invokeTyped() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        Boolean item4 = this.j;
        return item2.s(item3, item4);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
