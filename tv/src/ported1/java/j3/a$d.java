package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$d extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;

    public a$d(j3.a item, h3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        boolean flag = item2.b(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
