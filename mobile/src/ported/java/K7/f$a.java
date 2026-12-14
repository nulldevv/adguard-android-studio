package K7;

/** annotationUtil.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G7.h e;

    public f$a(G7.h item) {
        super(1);
        this.e = item;
    }

    public final A8.G a(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        G7.h item = module.o();
        A8.x0 item2 = A8.x0.INVARIANT;
        G7.h item3 = this.e;
        A8.O item4 = item3.W();
        A8.O item5 = item.l(item2, (A8.G) item4);
        kotlin.jvm.internal.p.f((Object) item5, "getArrayType(...)");
        return item5;
    }

    public Object invoke(Object object) {
        J7.H item = (J7.H) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
