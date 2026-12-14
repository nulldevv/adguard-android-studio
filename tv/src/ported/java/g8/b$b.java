package g8;

/** Mutex.kt */
public final class b$b extends kotlin.jvm.internal.r implements B6.o {
    public final g8.b e;

    public b$b(g8.b item) {
        super(3);
        this.e = item;
    }

    public final kotlin.jvm.functions.Function1 a(f8.b item, Object object, Object object2) {
        g8.b item2 = this.e;
        g8.b$b$a item3 = new g8.b$b$a(item2, object);
        return item3;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        f8.b item = (f8.b) object;
        kotlin.jvm.functions.Function1 function1 = this.a(item, object2, object3);
        return function1;
    }
}
