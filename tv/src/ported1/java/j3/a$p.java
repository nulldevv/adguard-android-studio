package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$p extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final Object j;
    public final kotlin.jvm.functions.Function1 k;

    public a$p(j3.a item, h3.c item2, Object object, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = object;
        this.k = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        Object object = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        item2.s(item3, object, function1);
    }
}
