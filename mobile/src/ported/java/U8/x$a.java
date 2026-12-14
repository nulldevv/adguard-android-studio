package U8;

/** OnUndeliveredElement.kt */
public final class x$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final Object i;
    public final j7.g j;

    public x$a(kotlin.jvm.functions.Function1 function1, Object object, j7.g item) {
        super(1);
        this.e = function1;
        this.i = object;
        this.j = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = this.i;
        j7.g item = this.j;
        U8.x.b(function1, object, item);
    }
}
