package j3;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final j3.a e;
    public final h3.c i;
    public final t4.e j;
    public final kotlin.jvm.functions.Function1 k;

    public a$f(j3.a item, h3.c item2, t4.e item3, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = function1;
    }

    public final t4.e a() {
        j3.a item = this.e;
        r3.b item2 = j3.a.u(item);
        h3.c item3 = this.i;
        t4.e item4 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        return item2.i(item3, item4, function1);
    }

    public Object invoke() {
        t4.e item = this.a();
        return item;
    }
}
