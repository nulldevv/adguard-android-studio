package x5;

/** MemCache.kt */
public final class n$d extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final Object i;

    public n$d(kotlin.jvm.functions.Function1 function1, Object object) {
        super(0);
        this.e = function1;
        this.i = object;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = this.i;
        function1.invoke(object);
    }
}
