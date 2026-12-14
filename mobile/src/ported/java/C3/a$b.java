package C3;

/** AsyncLoggerDecorator.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public static final C3.a$b e;

    static {
        C3.a$b item = new C3.a$b();
        e = item;
    }

    public a$b() {
        super(0);
    }

    public final kotlin.jvm.functions.Function1 a() {
        C3.s item = C3.s.a;
        t7.a item2 = item.a();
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
