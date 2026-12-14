package K0;

/** PlusManagerImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements t7.a {
    public final K0.b e;
    public final String i;

    public b$c(K0.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final N0.f a() {
        K0.b item = this.e;
        N0.g item2 = K0.b.D(item);
        String text = this.i;
        N0.f item3 = item2.Y1(text);
        K0.b item4 = this.e;
        boolean flag = item3 instanceof N0.f$e;
        if (!flag) {
            return item3;
        }
        K0.a$a$b$a item5 = K0.a$a$b$a.a;
        K0.b.C7(item4, (K0.a$a) item5, (K0.a$e) null, 2, (Object) null);
        return item3;
    }

    public Object invoke() {
        N0.f item = this.a();
        return item;
    }
}
