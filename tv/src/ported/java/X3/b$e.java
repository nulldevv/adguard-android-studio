package X3;

/** AbstractSnackBuilder.kt */
public final class b$e extends kotlin.jvm.internal.r implements B6.a {
    public final kotlin.jvm.functions.Function1 e;
    public final android.view.View i;

    public b$e(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        super(0);
        this.e = function1;
        this.i = view;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.view.View view = this.i;
        function1.invoke((Object) view);
    }
}
