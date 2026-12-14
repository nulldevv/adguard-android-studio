package R8;

/** BufferedChannel.kt */
public final class b$c extends kotlin.jvm.internal.r implements t7.o {
    public final R8.b e;

    public b$c(R8.b item) {
        super(3);
        this.e = item;
    }

    public final kotlin.jvm.functions.Function1 a(X8.b item, Object object, Object object2) {
        R8.b item2 = this.e;
        R8.b$c$a item3 = new R8.b$c$a(object2, item2, item);
        return item3;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        X8.b item = (X8.b) object;
        kotlin.jvm.functions.Function1 function1 = this.a(item, object2, object3);
        return function1;
    }
}
