package B7;

/** LazyScopeAdapter.kt */
public final class g$a extends kotlin.jvm.internal.r implements B6.a {
    public final B6.a e;

    public g$a(B6.a item) {
        super(0);
        this.e = item;
    }

    public final B7.h a() {
        B6.a item = this.e;
        Object object = item.invoke();
        B7.h item2 = (B7.h) object;
        boolean flag = item2 instanceof B7.a;
        if (!flag) {
            return item2;
        }
        B7.a item3 = (B7.a) item2;
        return item3.h();
    }

    public Object invoke() {
        B7.h item = this.a();
        return item;
    }
}
