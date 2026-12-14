package D7;

/** KPackageImpl.kt */
public final class t$a$c extends kotlin.jvm.internal.r implements t7.a {
    public final D7.t$a e;

    public t$a$c(D7.t$a item) {
        super(0);
        this.e = item;
    }

    public final e7.s a() {
        D7.t$a item = this.e;
        O7.f item2 = D7.t$a.b(item);
        if (item2 == null) {
            return null;
        }
        c8.a item3 = item2.b();
        if (item3 == null) {
            return null;
        }
        String[] array = item3.a();
        String[] array2 = item3.g();
        if (array == null) {
            return null;
        }
        if (array2 == null) {
            return null;
        }
        e7.n item4 = h8.i.m(array, array2);
        Object object = item4.a();
        h8.f item5 = (h8.f) object;
        Object object2 = item4.b();
        d8.l item6 = (d8.l) object2;
        h8.e item7 = item3.d();
        e7.s item8 = new e7.s((Object) item5, (Object) item6, (Object) item7);
        return item8;
    }

    public Object invoke() {
        e7.s item = this.a();
        return item;
    }
}
