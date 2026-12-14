package R8;

/** BufferedChannel.kt */
public final class b$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Object e;
    public final R8.b i;
    public final X8.b j;

    public b$c$a(Object object, R8.b item, X8.b item2) {
        super(1);
        this.e = object;
        this.i = item;
        this.j = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        Object object = this.e;
        U8.F item = R8.c.z();
        if (object == item) {
            return;
        }
        R8.b item2 = this.i;
        kotlin.jvm.functions.Function1 function1 = item2.i;
        Object object2 = this.e;
        X8.b item3 = this.j;
        j7.g item4 = item3.getContext();
        U8.x.b(function1, object2, item4);
    }
}
