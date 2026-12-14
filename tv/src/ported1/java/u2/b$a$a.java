package u2;

/** Subject.kt */
public final class b$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final kotlin.jvm.functions.Function2 e;
    public final Object i;
    public final Object j;

    public b$a$a(kotlin.jvm.functions.Function2 function2, Object object, Object object2) {
        super(0);
        this.e = function2;
        this.i = object;
        this.j = object2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function2 function2 = this.e;
        Object object = this.i;
        Object object2 = this.j;
        function2.invoke(object, object2);
    }
}
