package X2;

/** UserRulesViewModel.kt */
public final class c$C extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final int i;
    public final String j;
    public final boolean k;

    public c$C(X2.c item, int value, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        X2.c item = this.e;
        int value = this.i;
        String text = this.j;
        boolean flag = this.k;
        y.c item2 = X2.c.f(item);
        java.util.List list = item2.a();
        X2.c item3 = this.e;
        y.c item4 = X2.c.f(item3);
        java.util.List list2 = item4.c();
        X2.c item5 = this.e;
        y.c item6 = X2.c.f(item5);
        X2.c$C$a item7 = new X2.c$C$a((Object) item6);
        X2.c.q(item, value, text, flag, list, list2, (kotlin.jvm.functions.Function2) item7);
        X2.c item8 = this.e;
        X2.c.S(item8, (w3.c) null, 1, (Object) null);
    }
}
