package u3;

/** BaseDataModel.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final m3.s e;
    public final kotlin.jvm.functions.Function1 i;

    public a$f(m3.s item, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = function1;
    }

    public final Object invoke() {
        m3.s item = this.e;
        Object object = item.c();
        kotlin.jvm.functions.Function1 function1 = this.i;
        return function1.invoke(object);
    }
}
