package X2;

/** UserRulesViewModel.kt */
public final class c$I extends kotlin.jvm.internal.r implements t7.a {
    public final boolean e;
    public final X2.c i;
    public final String j;

    public c$I(boolean flag, X2.c item, String text) {
        super(0);
        this.e = flag;
        this.i = item;
        this.j = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        boolean flag = this.e;
        if (!flag) {
            X2.c item = this.i;
            com.adguard.android.management.filtering.a item2 = X2.c.g(item);
            String text = this.j;
            item2.j1(text);
            X2.c item3 = this.i;
            X2.c.o(item3);
            return;
        }
        X2.c item4 = this.i;
        com.adguard.android.management.filtering.a item5 = X2.c.g(item4);
        String text2 = this.j;
        item5.E1(text2);
        X2.c item6 = this.i;
        X2.c.o(item6);
    }
}
