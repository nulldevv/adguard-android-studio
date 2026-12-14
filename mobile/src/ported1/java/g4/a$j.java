package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$j extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final Long j;

    public a$j(g4.a item, e4.c item2, Long item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Long a() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        Long item4 = this.j;
        return item2.g(item3, item4);
    }

    public Object invoke() {
        Long item = this.a();
        return item;
    }
}
