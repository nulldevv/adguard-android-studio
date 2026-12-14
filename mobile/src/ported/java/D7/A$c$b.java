package D7;

/** KPropertyImpl.kt */
public final class A$c$b extends kotlin.jvm.internal.r implements t7.a {
    public final D7.A$c e;

    public A$c$b(D7.A$c item) {
        super(0);
        this.e = item;
    }

    public final J7.W a() {
        D7.A$c item = this.e;
        D7.A item2 = ((D7.A$a) item).K();
        J7.V item3 = item2.M();
        J7.W item4 = item3.getGetter();
        if (item4 != null) {
            return item4;
        }
        D7.A$c item5 = this.e;
        D7.A item6 = ((D7.A$a) item5).K();
        J7.V item7 = item6.M();
        K7.g$a item8 = K7.g.a;
        K7.g item9 = item8.b();
        M7.D item10 = m8.e.d(item7, item9);
        return item10;
    }

    public Object invoke() {
        J7.W item = this.a();
        return item;
    }
}
