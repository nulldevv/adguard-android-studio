package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$l extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final java.util.Set j;

    public a$l(j3.a item, h3.c item2, java.util.Set set) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = set;
    }

    public final java.util.Set a() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        java.util.Set set = this.j;
        return item2.d(item3, set);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
