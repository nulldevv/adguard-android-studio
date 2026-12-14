package U6;

/** AbstractTypeParameterDescriptor.java */
public class e$b implements B6.a {
    public final q7.f e;
    public final U6.e i;

    public e$b(U6.e item, q7.f item2) {
        this.i = item;
        this.e = item2;
    }

    public I7.O a() {
        I7.d0$a item = I7.d0.i;
        I7.d0 item2 = item.i();
        U6.e item3 = this.i;
        I7.h0 item4 = item3.h();
        java.util.List list = java.util.Collections.emptyList();
        U6.e$b$a item5 = new U6.e$b$a(this);
        B7.g item6 = new B7.g((B6.a) item5);
        return I7.H.k(item2, item4, list, false, (B7.h) item6);
    }

    public Object invoke() {
        I7.O item = this.a();
        return item;
    }
}
