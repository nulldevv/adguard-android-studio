package X2;

/** UserRulesViewModel.kt */
public final class c$j extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final String i;

    public c$j(X2.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final X2.c$c a() {
        X2.c item = this.e;
        String text = this.i;
        y.c item2 = X2.c.f(item);
        java.util.List list = item2.a();
        X2.c item3 = this.e;
        X2.c$j$a item4 = new X2.c$j$a(item3);
        return X2.c.c(item, text, list, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke() {
        X2.c$c item = this.a();
        return item;
    }
}
