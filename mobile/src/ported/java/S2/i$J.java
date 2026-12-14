package S2;

/** SecurityCertificateViewModel.kt */
public final class i$J extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final S2.i i;
    public final J.q j;

    public i$J(kotlin.jvm.functions.Function1 function1, S2.i item, J.q item2) {
        super(0);
        this.e = function1;
        this.i = item;
        this.j = item2;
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
        J.q item3 = this.j;
        J.g item4 = item2.k9(item3);
        function1.invoke((Object) item4);
    }
}
