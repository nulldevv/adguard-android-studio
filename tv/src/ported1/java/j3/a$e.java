package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$e extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final Boolean j;

    public a$e(j3.a item, h3.c item2, Boolean item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Boolean invokeTyped() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        Boolean item4 = this.j;
        return item2.a(item3, item4);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
