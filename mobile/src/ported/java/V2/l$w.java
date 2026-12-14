package V2;

/** RecentActivityViewModel.kt */
public final class l$w extends kotlin.jvm.internal.r implements t7.a {
    public final V2.l e;
    public final String i;

    public l$w(V2.l item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.l item = this.e;
        String text = this.i;
        V2.l.K(item, text);
        V2.l item2 = this.e;
        f5.a item3 = V2.l.v(item2);
        V2.l item4 = this.e;
        V2.l$w$a item5 = new V2.l$w$a(item4);
        V2.l item6 = this.e;
        String text2 = this.i;
        kotlin.jvm.functions.Function1 function1 = V2.l.o(item6, text2);
        item3.c((kotlin.jvm.functions.Function1) item5, function1);
    }
}
