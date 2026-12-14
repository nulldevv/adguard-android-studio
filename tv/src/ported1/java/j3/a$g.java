package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$g extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final Integer j;

    public a$g(j3.a item, h3.c item2, Integer integer) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = integer;
    }

    public final Integer a() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        Integer integer = this.j;
        return item2.p(item3, integer);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
