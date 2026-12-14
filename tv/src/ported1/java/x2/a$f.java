package x2;

/** BaseDataModel.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final p2.r e;
    public final kotlin.jvm.functions.Function1 i;

    public a$f(p2.r item, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = function1;
    }

    public final Object invoke() {
        p2.r item = this.e;
        Object object = item.c();
        kotlin.jvm.functions.Function1 function1 = this.i;
        return function1.invoke(object);
    }
}
