package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$p extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final Object j;
    public final kotlin.jvm.functions.Function1 k;

    public a$p(g4.a item, e4.c item2, Object object, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = object;
        this.k = function1;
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
        Object object = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        item2.i(item3, object, function1);
    }
}
