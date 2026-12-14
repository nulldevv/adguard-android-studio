package M7;

/** AbstractTypeParameterDescriptor.java */
public class e$b implements t7.a {
    public final i8.f e;
    public final M7.e i;

    public e$b(M7.e item, i8.f item2) {
        this.i = item;
        this.e = item2;
    }

    public A8.O a() {
        A8.d0$a item = A8.d0.i;
        A8.d0 item2 = item.i();
        M7.e item3 = this.i;
        A8.h0 item4 = item3.h();
        java.util.List list = java.util.Collections.emptyList();
        M7.e$b$a item5 = new M7.e$b$a(this);
        t8.g item6 = new t8.g((t7.a) item5);
        return A8.H.k(item2, item4, list, false, (t8.h) item6);
    }

    public Object invoke() {
        A8.O item = this.a();
        return item;
    }
}
