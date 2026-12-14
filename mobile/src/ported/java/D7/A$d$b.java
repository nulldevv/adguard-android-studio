package D7;

/** KPropertyImpl.kt */
public final class A$d$b extends kotlin.jvm.internal.r implements t7.a {
    public final D7.A$d e;

    public A$d$b(D7.A$d item) {
        super(0);
        this.e = item;
    }

    public final J7.X a() {
        D7.A$d item = this.e;
        D7.A item2 = ((D7.A$a) item).K();
        J7.V item3 = item2.M();
        J7.X item4 = item3.getSetter();
        if (item4 != null) {
            return item4;
        }
        D7.A$d item5 = this.e;
        D7.A item6 = ((D7.A$a) item5).K();
        J7.V item7 = item6.M();
        K7.g$a item8 = K7.g.a;
        K7.g item9 = item8.b();
        K7.g item10 = item8.b();
        M7.E item11 = m8.e.e(item7, item9, item10);
        return item11;
    }

    public Object invoke() {
        J7.X item = this.a();
        return item;
    }
}
