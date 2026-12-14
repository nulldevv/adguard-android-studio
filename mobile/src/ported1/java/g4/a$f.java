package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final g4.a e;
    public final e4.c i;
    public final x5.e j;
    public final kotlin.jvm.functions.Function1 k;

    public a$f(g4.a item, e4.c item2, x5.e item3, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = function1;
    }

    public final x5.e a() {
        g4.a item = this.e;
        o4.b item2 = g4.a.u(item);
        e4.c item3 = this.i;
        x5.e item4 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        return item2.r(item3, item4, function1);
    }

    public Object invoke() {
        x5.e item = this.a();
        return item;
    }
}
