package F2;

/** AsyncLoggerDecorator.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public static final F2.a$b e;

    static {
        F2.a$b item = new F2.a$b();
        e = item;
    }

    public a$b() {
        super(0);
    }

    public final kotlin.jvm.functions.Function1 a() {
        F2.s item = F2.s.a;
        B6.a item2 = item.a();
        if (item2 == null) {
            return null;
        }
        Object object = item2.invoke();
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        return function1;
    }

    public Object invoke() {
        kotlin.jvm.functions.Function1 function1 = this.a();
        return function1;
    }
}
