package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$s extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final java.util.Set j;

    public a$s(g4.a item, e4.c item2, java.util.Set set) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = set;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        java.util.Set set = this.j;
        item2.o(item3, set);
    }
}
