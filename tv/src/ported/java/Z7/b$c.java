package Z7;

/** BufferedChannel.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.o {
    public final Z7.b e;

    public b$c(Z7.b item) {
        super(3);
        this.e = item;
    }

    public final kotlin.jvm.functions.Function1 a(f8.b item, Object object, Object object2) {
        Z7.b item2 = this.e;
        Z7.b$c$a item3 = new Z7.b$c$a(object2, item2, item);
        return item3;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        f8.b item = (f8.b) object;
        kotlin.jvm.functions.Function1 function1 = this.a(item, object2, object3);
        return function1;
    }
}
