package L6;

/** KPropertyImpl.kt */
public final class A$d$b extends kotlin.jvm.internal.r implements B6.a {
    public final L6.A$d e;

    public A$d$b(L6.A$d item) {
        super(0);
        this.e = item;
    }

    public final R6.X a() {
        L6.A$d item = this.e;
        L6.A item2 = ((L6.A$a) item).K();
        R6.V item3 = item2.M();
        R6.X item4 = item3.getSetter();
        if (item4 != null) {
            return item4;
        }
        L6.A$d item5 = this.e;
        L6.A item6 = ((L6.A$a) item5).K();
        R6.V item7 = item6.M();
        S6.g$a item8 = S6.g.b;
        S6.g item9 = item8.b();
        S6.g item10 = item8.b();
        U6.E item11 = u7.e.e(item7, item9, item10);
        return item11;
    }

    public Object invoke() {
        R6.X item = this.a();
        return item;
    }
}
