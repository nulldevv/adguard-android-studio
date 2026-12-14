package Q6;

/** JvmBuiltIns.kt */
public final class f$d extends kotlin.jvm.internal.r implements B6.a {
    public final Q6.f e;
    public final H7.n i;

    public f$d(Q6.f item, H7.n item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Q6.i a() {
        Q6.f item = this.e;
        U6.x item2 = ((O6.h) item).r();
        kotlin.jvm.internal.p.e((Object) item2, "getBuiltInsModule(...)");
        H7.n item3 = this.i;
        Q6.f item4 = this.e;
        Q6.f$d$a item5 = new Q6.f$d$a(item4);
        return new Q6.i((R6.H) item2, item3, (B6.a) item5);
    }

    public Object invoke() {
        Q6.i item = this.a();
        return item;
    }
}
