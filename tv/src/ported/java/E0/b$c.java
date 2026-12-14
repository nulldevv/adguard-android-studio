package E0;

/** PlusManagerImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.a {
    public final E0.b e;
    public final String i;

    public b$c(E0.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final H0.d a() {
        E0.b item = this.e;
        H0.e item2 = E0.b.z0(item);
        String text = this.i;
        H0.d item3 = item2.O(text);
        E0.b item4 = this.e;
        boolean flag = item3 instanceof H0.d$e;
        if (!flag) {
            return item3;
        }
        E0.a$a$b$a item5 = E0.a$a$b$a.a;
        E0.b.Z1(item4, (E0.a$a) item5, (E0.a$e) null, 2, (Object) null);
        return item3;
    }

    public Object invoke() {
        H0.d item = this.a();
        return item;
    }
}
