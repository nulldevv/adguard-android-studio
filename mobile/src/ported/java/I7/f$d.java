package I7;

/** JvmBuiltIns.kt */
public final class f$d extends kotlin.jvm.internal.r implements t7.a {
    public final I7.f e;
    public final z8.n i;

    public f$d(I7.f item, z8.n item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final I7.i a() {
        I7.f item = this.e;
        M7.x item2 = ((G7.h) item).r();
        kotlin.jvm.internal.p.f((Object) item2, "getBuiltInsModule(...)");
        z8.n item3 = this.i;
        I7.f item4 = this.e;
        I7.f$d$a item5 = new I7.f$d$a(item4);
        return new I7.i((J7.H) item2, item3, (t7.a) item5);
    }

    public Object invoke() {
        I7.i item = this.a();
        return item;
    }
}
