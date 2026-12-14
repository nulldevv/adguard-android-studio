package X2;

/** UserRulesViewModel.kt */
public final class c$A extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final String i;

    public c$A(X2.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final Integer a() {
        X2.c item = this.e;
        String text = this.i;
        y.c item2 = X2.c.f(item);
        java.util.List list = item2.a();
        X2.c item3 = this.e;
        y.c item4 = X2.c.f(item3);
        X2.c$A$a item5 = new X2.c$A$a((Object) item4);
        int value = X2.c.p(item, text, list, (kotlin.jvm.functions.Function1) item5);
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
