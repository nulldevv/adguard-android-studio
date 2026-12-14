package L6;

/** KPackageImpl.kt */
public final class t$a$c extends kotlin.jvm.internal.r implements B6.a {
    public final L6.t$a e;

    public t$a$c(L6.t$a item) {
        super(0);
        this.e = item;
    }

    public final m6.s a() {
        L6.t$a item = this.e;
        W6.f item2 = L6.t$a.b(item);
        if (item2 == null) {
            return null;
        }
        k7.a item3 = item2.b();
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
        m6.n item4 = p7.i.m(array, array2);
        Object object = item4.a();
        p7.f item5 = (p7.f) object;
        Object object2 = item4.b();
        l7.l item6 = (l7.l) object2;
        p7.e item7 = item3.d();
        m6.s item8 = new m6.s((Object) item5, (Object) item6, (Object) item7);
        return item8;
    }

    public Object invoke() {
        m6.s item = this.a();
        return item;
    }
}
