package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$d extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;

    public a$d(g4.a item, e4.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        boolean flag = item2.l(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
