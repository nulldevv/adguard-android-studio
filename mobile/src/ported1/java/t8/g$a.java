package t8;

/** LazyScopeAdapter.kt */
public final class g$a extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public g$a(t7.a item) {
        super(0);
        this.e = item;
    }

    public final t8.h a() {
        t7.a item = this.e;
        Object object = item.invoke();
        t8.h item2 = (t8.h) object;
        boolean flag = item2 instanceof t8.a;
        if (!flag) {
            return item2;
        }
        t8.a item3 = (t8.a) item2;
        return item3.h();
    }

    public Object invoke() {
        t8.h item = this.a();
        return item;
    }
}
