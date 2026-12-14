package L6;

/** KPropertyImpl.kt */
public final class A$c$b extends kotlin.jvm.internal.r implements B6.a {
    public final L6.A$c e;

    public A$c$b(L6.A$c item) {
        super(0);
        this.e = item;
    }

    public final R6.W a() {
        L6.A$c item = this.e;
        L6.A item2 = ((L6.A$a) item).K();
        R6.V item3 = item2.M();
        R6.W item4 = item3.getGetter();
        if (item4 != null) {
            return item4;
        }
        L6.A$c item5 = this.e;
        L6.A item6 = ((L6.A$a) item5).K();
        R6.V item7 = item6.M();
        S6.g$a item8 = S6.g.b;
        S6.g item9 = item8.b();
        U6.D item10 = u7.e.d(item7, item9);
        return item10;
    }

    public Object invoke() {
        R6.W item = this.a();
        return item;
    }
}
