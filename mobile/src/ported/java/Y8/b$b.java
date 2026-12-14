package Y8;

/** Mutex.kt */
public final class b$b extends kotlin.jvm.internal.r implements t7.o {
    public final Y8.b e;

    public b$b(Y8.b item) {
        super(3);
        this.e = item;
    }

    public final kotlin.jvm.functions.Function1 a(X8.b item, Object object, Object object2) {
        Y8.b item2 = this.e;
        Y8.b$b$a item3 = new Y8.b$b$a(item2, object);
        return item3;
    }

    public Object invoke(Object object, Object object2, Object object3) {
        X8.b item = (X8.b) object;
        kotlin.jvm.functions.Function1 function1 = this.a(item, object2, object3);
        return function1;
    }
}
