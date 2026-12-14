package S2;

/** SecurityCertificateViewModel.kt */
public final class i$h extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final S2.i i;

    public i$h(kotlin.jvm.functions.Function1 function1, S2.i item) {
        super(0);
        this.e = function1;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        S2.i item = this.i;
        J.i item2 = S2.i.d(item);
        J.f item3 = item2.J4();
        function1.invoke((Object) item3);
    }
}
