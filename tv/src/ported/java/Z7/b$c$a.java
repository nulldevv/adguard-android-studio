package Z7;

/** BufferedChannel.kt */
public final class b$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Object e;
    public final Z7.b i;
    public final f8.b j;

    public b$c$a(Object object, Z7.b item, f8.b item2) {
        super(1);
        this.e = object;
        this.i = item;
        this.j = item2;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        Object object = this.e;
        c8.F item = Z7.c.z();
        if (object == item) {
            return;
        }
        Z7.b item2 = this.i;
        kotlin.jvm.functions.Function1 function1 = item2.i;
        Object object2 = this.e;
        f8.b item3 = this.j;
        r6.g item4 = item3.getContext();
        c8.x.b(function1, object2, item4);
    }
}
