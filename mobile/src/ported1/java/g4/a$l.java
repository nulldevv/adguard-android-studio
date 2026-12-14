package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$l extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final java.util.Set j;

    public a$l(g4.a item, e4.c item2, java.util.Set set) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = set;
    }

    public final java.util.Set a() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        java.util.Set set = this.j;
        return item2.a(item3, set);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
